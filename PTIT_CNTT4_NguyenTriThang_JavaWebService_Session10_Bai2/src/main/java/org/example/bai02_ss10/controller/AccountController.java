package org.example.bai02_ss10.controller;

import lombok.RequiredArgsConstructor;
import org.example.bai02_ss10.dto.AccountRequest;
import org.example.bai02_ss10.service.AccountService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {
    private final AccountService accountService;

    @PostMapping
    public ResponseEntity<?> create(@RequestBody AccountRequest request){
        return ResponseEntity.ok(accountService.create(request));
    }
}
