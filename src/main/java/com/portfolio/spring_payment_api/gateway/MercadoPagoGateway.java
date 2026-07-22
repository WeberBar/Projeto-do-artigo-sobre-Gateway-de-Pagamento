package com.portfolio.spring_payment_api.gateway;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import com.portfolio.spring_payment_api.gateway.dto.MercadoPagoRequest;
import com.portfolio.spring_payment_api.gateway.dto.MercadoPagoResponse;
import com.portfolio.spring_payment_api.gateway.dto.PixData;
import com.portfolio.spring_payment_api.models.Order;

@Component

public class MercadoPagoGateway implements PaymentGateway {

    private final RestClient restClient;
    private final String payerEmail;

    public MercadoPagoGateway(@Value("${mercadopago.access.token}") String accessToken,
            @Value("${mercadopago.payer.email}") String payerEmail) {
        this.restClient = RestClient.builder().baseUrl("https://api.mercadopago.com/v1")
                .defaultHeader("Authorization", "Bearer " + accessToken).build();
        this.payerEmail = payerEmail;
    }

    @Override
    public PixData generatePix(Order order) {
    // 1. Monta o corpo da requisição
        var requestBody = new MercadoPagoRequest(
                order.getAmount(),
                "pix",
                new MercadoPagoRequest.Payer(payerEmail) // Em um app real, viria do request
        );

        // 2. Faz a chamada HTTP POST
        MercadoPagoResponse response = restClient.post()
                .uri("/payments")
                .header("X-Idempotency-Key", UUID.randomUUID().toString()) // Previne cobrança duplicada
                .body(requestBody)
                .retrieve()
                .body(MercadoPagoResponse.class);

        // 3. Extrai os dados do QR Code da resposta aninhada
        var transactionData = response.pointOfInteraction().transactionData();

        // 4. Retorna no nosso formato padrão da Interface
        return new PixData(
                response.id().toString(), // Salvamos o ID para conciliação depois
                transactionData.qrCodeBase64(),
                transactionData.qrCode()
        );
    }

}
