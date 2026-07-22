package com.portfolio.spring_payment_api.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.portfolio.spring_payment_api.models.Order;
import com.portfolio.spring_payment_api.models.OrderStatus;
import com.portfolio.spring_payment_api.repository.OrderRepository;

@Service
@RequiredArgsConstructor
public class PaymentNotificationService {

    private final OrderRepository orderRepository;

    @Transactional
    public void processPaymentUpdate(String externalPaymentId) {
        
        // 1. Buscamos no nosso banco de dados o pedido que tem esse ID do Mercado Pago
        // (Nota: Você precisará criar o método findByExternalPaymentId na sua interface OrderRepository)
        Order order = orderRepository.findByExternalPaymentId(externalPaymentId)
                .orElseThrow(() -> new IllegalArgumentException("Pedido não encontrado para o ID externo: " + externalPaymentId));

        // 2. Regra de negócio: só atualiza se estiver pendente
        if (order.getStatus() == OrderStatus.PENDING_PAYMENT) {
            
            // Aqui, em um cenário super avançado, você poderia consultar a API do MP de novo 
            // para confirmar se o ID é real (Padrão: Trust but Verify).
            // Para o nosso escopo, vamos assumir que o pagamento foi aprovado.
            
            order.setStatus(OrderStatus.PAID);
            orderRepository.save(order);
            
            // Aqui você poderia disparar um e-mail de "Pagamento Confirmado", liberar o curso, etc.
            System.out.println("Pagamento confirmado para o pedido interno: " + order.getId());
        }
    }
}