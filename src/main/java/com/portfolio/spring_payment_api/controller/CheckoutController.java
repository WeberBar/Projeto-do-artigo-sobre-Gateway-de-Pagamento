package com.portfolio.spring_payment_api.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.portfolio.spring_payment_api.controller.dto.CheckoutRequest;
import com.portfolio.spring_payment_api.gateway.dto.PixData;
import com.portfolio.spring_payment_api.services.CheckoutService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/checkout")
@RequiredArgsConstructor
public class CheckoutController {
      private final CheckoutService checkoutService;

      @PostMapping
      public ResponseEntity<PixData> checkout(@Valid @RequestBody CheckoutRequest request) {
        PixData pixData = checkoutService.processCheckout(request.amount());
        return ResponseEntity.ok(pixData);  
      }
      
}
