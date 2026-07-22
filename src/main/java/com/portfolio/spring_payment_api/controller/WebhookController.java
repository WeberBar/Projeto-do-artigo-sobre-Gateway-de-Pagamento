package com.portfolio.spring_payment_api.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.portfolio.spring_payment_api.controller.dto.MercadoPagoWebhookRequest;
import com.portfolio.spring_payment_api.services.PaymentNotificationService;
import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/api/webhooks")
@RequiredArgsConstructor
public class WebhookController {

    private final PaymentNotificationService notificationService;

    @PostMapping("/mercadopago")
    public ResponseEntity<Void> receiveNotification(@RequestBody MercadoPagoWebhookRequest payload) {
        
        // O Mercado Pago envia vários tipos de eventos. Só nos interessa quando um pagamento é criado ou atualizado.
        if (payload.action() != null && payload.action().contains("payment")) {
            // Repassa o ID externo (do Mercado Pago) para o nosso serviço processar
            notificationService.processPaymentUpdate(payload.data().id());
        }

        // É OBRIGATÓRIO devolver HTTP 200 (OK) rapidamente, senão o Mercado Pago acha que deu erro e fica reenviando a notificação
        return ResponseEntity.ok().build();
    }
}