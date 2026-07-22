package com.portfolio.spring_payment_api.gateway;

import com.portfolio.spring_payment_api.gateway.dto.PixData;
import com.portfolio.spring_payment_api.models.Order;

public interface PaymentGateway {
    PixData generatePix(Order order);
}
