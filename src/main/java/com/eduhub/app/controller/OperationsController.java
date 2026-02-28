package com.eduhub.app.controller;

import com.eduhub.app.model.InquiryRequest;
import com.eduhub.app.model.PaymentOrderRequest;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api")
public class OperationsController {

    @PostMapping("/inquiries")
    public Map<String, String> createInquiry(@Valid @RequestBody InquiryRequest request) {
        return Map.of(
                "status", "received",
                "ticket", "INQ-" + UUID.randomUUID().toString().substring(0, 8),
                "student", request.studentName()
        );
    }

    @PostMapping("/payments/create-order")
    public Map<String, String> createPaymentOrder(@Valid @RequestBody PaymentOrderRequest request) {
        return Map.of(
                "status", "created",
                "orderId", "ORD-" + UUID.randomUUID().toString().substring(0, 10),
                "courseId", request.courseId(),
                "amountInr", String.valueOf(request.amountInr()),
                "provider", request.provider(),
                "expiresAt", Instant.now().plusSeconds(900).toString(),
                "note", "Wire this endpoint to Razorpay/Stripe/PayU SDK in production"
        );
    }
}
