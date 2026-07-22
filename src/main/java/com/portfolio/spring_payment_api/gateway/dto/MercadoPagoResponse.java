package com.portfolio.spring_payment_api.gateway.dto;

public record MercadoPagoResponse(Long id,PointOfInteraction pointOfInteraction) {
    public record PointOfInteraction(TransactionData transactionData){
        public record TransactionData(String qrCode, String qrCodeBase64){}
    }
}
