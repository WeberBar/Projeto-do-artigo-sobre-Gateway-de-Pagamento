package com.portfolio.spring_payment_api.services;

import java.math.BigDecimal;

import org.springframework.stereotype.Service;

import com.portfolio.spring_payment_api.gateway.PaymentGateway;
import com.portfolio.spring_payment_api.gateway.dto.PixData;
import com.portfolio.spring_payment_api.models.Order;
import com.portfolio.spring_payment_api.models.OrderStatus;
import com.portfolio.spring_payment_api.repository.OrderRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CheckoutService {
    
    private final OrderRepository orderRepository;

    private final PaymentGateway paymentGateway;

    @Transactional
    public PixData processCheckout(BigDecimal amount){
        // 1. Prepara o pedido inicial e salva no banco de dados
        Order order = new Order();
        order.setAmount(amount);
        order.setStatus(OrderStatus.PENDING_PAYMENT);
        
        order = orderRepository.save(order); // Salvamos para gerar o ID interno

        // 2. Aciona o Gateway de pagamento (O MercadoPagoGateway será usado por debaixo dos panos)
        PixData pixData = paymentGateway.generatePix(order);

        // 3. Atualiza o nosso pedido com o ID gerado lá no Mercado Pago e salva novamente
        order.setExternalPaymentId(pixData.externalTransactionId());
        orderRepository.save(order);

        // 4. Devolve os dados do Pix para o usuário escanear e pagar
        return pixData;
    }
}
