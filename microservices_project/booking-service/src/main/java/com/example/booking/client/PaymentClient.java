package com.example.booking.client;

import com.example.booking.dto.PaymentRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.ResponseEntity;

@Component
public class PaymentClient {
    private final RestTemplate restTemplate;

    public PaymentClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public ResponseEntity<?> processPayment(PaymentRequest request) {
        return restTemplate.postForEntity("http://payment-service:8082/payment/process", request, Object.class);
    }
}
