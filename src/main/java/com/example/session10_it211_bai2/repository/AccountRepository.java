package com.example.session10_it211_bai2.repository;

import com.example.session10_it211_bai2.model.entity.Order;
import com.example.session10_it211_bai2.model.entity.UserAccount;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AccountRepository extends JpaRepository<UserAccount, Long> {
    Optional<UserAccount> findByUserId(Long userId);
}

