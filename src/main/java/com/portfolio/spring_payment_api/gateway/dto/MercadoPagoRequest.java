package com.portfolio.spring_payment_api.gateway.dto;

import java.math.BigDecimal;

public record MercadoPagoRequest(BigDecimal transactionAmount,
    String paymentMethodId,
    Payer payer
) {
    
    public record Payer(String email) {}
}
