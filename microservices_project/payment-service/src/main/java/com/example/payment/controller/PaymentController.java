package com.example.payment.controller;

import com.example.payment.dto.PaymentRequest;
import com.example.payment.model.Payment;
import com.example.payment.repository.PaymentRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;

@RestController
@RequestMapping("/payment")
public class PaymentController {
    private final PaymentRepository paymentRepository;
    public PaymentController(PaymentRepository paymentRepository) { this.paymentRepository = paymentRepository; }

    @PostMapping("/process")
    public ResponseEntity<?> processPayment(@RequestBody PaymentRequest request) {
        Payment p = new Payment();
        p.setPaymentId(UUID.randomUUID().toString());
        p.setBookingId(request.getBookingId());
        p.setAmount(request.getAmount());
        p.setMethod(request.getPaymentMethod());
        p.setStatus("success");
        paymentRepository.save(p);
        return ResponseEntity.ok(p);
    }
}
