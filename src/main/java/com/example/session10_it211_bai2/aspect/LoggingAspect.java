package com.example.session10_it211_bai2.aspect;

import com.example.session10_it211_bai2.exception.BusinessException;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class LoggingAspect {
    // Ghi log WARN cho lỗi nghiệp vụ, ERROR cho lỗi hệ thống
    @AfterThrowing(pointcut = "execution(* com.example.session10_it211_bai2.service.PaymentService.*(..))", throwing = "ex")
    public void logAfterThrowing(Exception ex) {
        if (ex instanceof BusinessException) {
            log.warn("Lỗi nghiệp vụ: {}", ex.getMessage());
        } else {
            log.error("Lỗi hệ thống: ", ex);
        }
    }
}