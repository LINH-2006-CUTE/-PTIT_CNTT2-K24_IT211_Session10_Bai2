package com.example.session10_it211_bai2.controller;

import com.example.session10_it211_bai2.model.dto.PaymentRequest;
import com.example.session10_it211_bai2.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping("/api")
public class PaymentController {
    @Autowired private PaymentService paymentService;

    @PostMapping("/payment/pay")
    public ResponseEntity<String> pay(@RequestBody PaymentRequest req) {
        paymentService.processPayment(req.getOrderId(), req.getUserId(), req.getAmount());
        return ResponseEntity.ok("Thanh toán thành công");
    }
}