package org.example.bai02_ss10.controller;

import lombok.RequiredArgsConstructor;
import org.example.bai02_ss10.dto.PaymentRequest;
import org.example.bai02_ss10.service.PaymentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/payment")
@RequiredArgsConstructor
public class PaymentController {
    private final PaymentService paymentService;

    @PostMapping("/pay")
    public ResponseEntity<?> pay(@RequestBody PaymentRequest request){
        return ResponseEntity.ok(paymentService.pay(request));
    }
}
