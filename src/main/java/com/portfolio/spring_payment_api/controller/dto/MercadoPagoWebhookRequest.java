package com.portfolio.spring_payment_api.controller.dto;

public record MercadoPagoWebhookRequest(
        String action,
        WebhookData data) {
    public record WebhookData(String id) {
    }
}
