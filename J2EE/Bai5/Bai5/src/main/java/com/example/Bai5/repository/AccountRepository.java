package com.example.Bai5.repository;

import com.example.Bai5.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface AccountRepository extends JpaRepository<Account, Integer> {

    @Query("SELECT a FROM Account a WHERE a.login_name = :login_name")
        // Bổ sung @Param("login_name") vào trước String
    Optional<Account> findByLoginName(@Param("login_name") String login_name);
}