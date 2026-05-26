package com.example.session10_it211_bai2.service;

import com.example.session10_it211_bai2.exception.BusinessException;
import com.example.session10_it211_bai2.model.entity.Order;
import com.example.session10_it211_bai2.model.entity.UserAccount;
import com.example.session10_it211_bai2.repository.AccountRepository;
import com.example.session10_it211_bai2.repository.OrderRepository;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service
@Slf4j
public class PaymentService {
    @Autowired
    private OrderRepository orderRepo;

    @Autowired
    private AccountRepository accountRepo;
    @Transactional
    public void processPayment(Long orderId, Long userId, Double amount) {
        if (amount == 9999) throw new RuntimeException("Đứt kết nối DB");
        Order order = orderRepo.findById(orderId)
                .orElseThrow(() -> new BusinessException("Không tìm thấy đơn hàng"));

        if (!order.getUserId().equals(userId))
            throw new BusinessException("Đơn hàng không thuộc về người dùng này");

        if ("PAID".equals(order.getStatus()))
            throw new BusinessException("Đơn hàng đã được thanh toán");

        UserAccount account = accountRepo
                .findByUserId(userId)
                .orElseThrow(() -> new BusinessException("Không tìm thấy tài khoản"));

        if (account.getBalance() < amount)
            throw new BusinessException("Số dư không đủ");

        account.setBalance(account.getBalance() - amount);
        order.setStatus("PAID");

        accountRepo.save(account);
        orderRepo.save(order);

        log.info("Thanh toán thành công: Order ID {}", orderId);
    }
}