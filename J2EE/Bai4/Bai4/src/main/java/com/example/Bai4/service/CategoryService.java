package com.example.Bai4.service;

import com.example.Bai4.model.Category;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CategoryService {

    List<Category> listCategory = new ArrayList<>();

    // Khởi tạo sẵn một vài danh mục mẫu để dễ test
    public CategoryService() {
        listCategory.add(new Category(1, "Điện thoại"));
        listCategory.add(new Category(2, "Máy tính xách tay"));
        listCategory.add(new Category(3, "Phụ kiện"));
    }

    public List<Category> getAll() {
        return listCategory;
    }

    public Category get(int id) {
        return listCategory.stream()
                .filter(c -> c.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public void add(Category newCategory) {
        int maxId = listCategory.stream()
                .mapToInt(Category::getId)
                .max()
                .orElse(0);
        newCategory.setId(maxId + 1);
        listCategory.add(newCategory);
    }

    public void update(Category editCategory) {
        Category find = get(editCategory.getId());
        if (find != null) {
            find.setName(editCategory.getName());
            // Cập nhật thêm các thuộc tính khác của Category tại đây nếu có
        }
    }

    // Thêm hàm xóa để tiện quản lý
    public void delete(int id) {
        listCategory.removeIf(c -> c.getId() == id);
    }
}
