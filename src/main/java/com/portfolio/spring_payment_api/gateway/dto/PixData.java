package com.portfolio.spring_payment_api.gateway.dto;

public record PixData(
    String externalTransactionId, 
    String qrCodeBase64,        
    String qrCode
) {
} 
