package com.portfolio.spring_payment_api.gateway.dto;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonProperty;

public record MercadoPagoRequest(
    @JsonProperty("transaction_amount")BigDecimal transactionAmount,
    @JsonProperty("payment_method_id")String paymentMethodId,
    Payer payer
) {
    
    public record Payer(String email) {}
}
