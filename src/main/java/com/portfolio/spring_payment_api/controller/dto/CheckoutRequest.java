package com.portfolio.spring_payment_api.controller.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;

public record CheckoutRequest(
    @NotNull(message = "O valor é obrigatório") 
    @Positive(message = "O valor deve ser maior que zero") 
    BigDecimal amount
) {}