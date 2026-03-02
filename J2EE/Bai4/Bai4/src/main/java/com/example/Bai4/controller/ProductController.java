package com.example.Bai4.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.Valid;

import com.example.Bai4.model.Product;
import com.example.Bai4.model.Category;
import com.example.Bai4.service.ProductService;
import com.example.Bai4.service.CategoryService;

@Controller
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @Autowired
    private CategoryService categoryService;

    @GetMapping({"", "/"}) // Bắt cả /products và /products/
    public String Index(Model model) {
        model.addAttribute("listproduct", productService.getAll());
        return "product/products";
    }

    @GetMapping("/create")
    public String Create(Model model) {
        model.addAttribute("product", new Product());
        model.addAttribute("categories", categoryService.getAll());
        return "product/create";
    }

    @PostMapping("/create")
    public String Create(@Valid @ModelAttribute("product") Product newProduct,
                         BindingResult result,
                         @RequestParam("imageProduct") MultipartFile imageProduct,
                         Model model) {

        // 1. Kiểm tra lỗi Validation từ Form
        if (result.hasErrors()) {
            model.addAttribute("categories", categoryService.getAll());
            return "product/create";
        }

        // 2. Xử lý ảnh an toàn (Chỉ cập nhật nếu người dùng có chọn file)
        if (imageProduct != null && !imageProduct.isEmpty()) {
            productService.updateImage(newProduct, imageProduct);
        }

        // 3. Lấy đối tượng Category hoàn chỉnh từ Service dựa trên ID người dùng chọn
        // (Spring đã tự động map category.id từ Form vào newProduct.getCategory().getId())
        if (newProduct.getCategory() != null) {
            Category selectedCategory = categoryService.get(newProduct.getCategory().getId());
            newProduct.setCategory(selectedCategory);
        }

        // 4. Lưu sản phẩm
        productService.add(newProduct);

        return "redirect:/products";
    }

    @GetMapping("/edit/{id}")
    public String Edit(@PathVariable int id, Model model) {
        Product find = productService.get(id);
        if (find == null) {
            return "error/404"; // Sẽ báo lỗi nếu không tìm thấy sản phẩm
        }

        model.addAttribute("product", find);
        model.addAttribute("categories", categoryService.getAll());

        return "product/edit";
    }

    @PostMapping("/edit")
    public String Edit(@Valid @ModelAttribute("product") Product editProduct,
                       BindingResult result,
                       @RequestParam("imageProduct") MultipartFile imageProduct,
                       Model model) {

        // 1. Kiểm tra lỗi Validation
        if (result.hasErrors()) {
            model.addAttribute("categories", categoryService.getAll());
            return "product/edit";
        }

        // 2. Xử lý ảnh (Chỉ cập nhật ảnh mới nếu có upload, không thì giữ nguyên tên ảnh cũ ở HTML)
        if (imageProduct != null && !imageProduct.isEmpty()) {
            productService.updateImage(editProduct, imageProduct);
        }

        // 3. Lấy lại Category chuẩn từ DB/List
        if (editProduct.getCategory() != null) {
            Category selectedCategory = categoryService.get(editProduct.getCategory().getId());
            editProduct.setCategory(selectedCategory);
        }

        // 4. Cập nhật sản phẩm
        productService.update(editProduct);

        return "redirect:/products";
    }
}