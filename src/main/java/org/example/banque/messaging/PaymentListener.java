package org.example.banque.messaging;

import org.example.banque.config.RabbitMQConfig;
import org.example.banque.dto.PaymentRequest;
import org.example.banque.dto.PaymentResponse;
import org.example.banque.service.PersonneService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class PaymentListener {

    private final PersonneService personneService;
    private final RabbitTemplate rabbitTemplate;

    public PaymentListener(PersonneService personneService, RabbitTemplate rabbitTemplate) {
        this.personneService = personneService;
        this.rabbitTemplate = rabbitTemplate;
    }

    @RabbitListener(queues = RabbitMQConfig.PAYMENT_REQUEST_QUEUE)
    public void handlePaymentRequest(PaymentRequest request) {
        PaymentResponse response;

        try {
            BigDecimal montant = BigDecimal.valueOf(request.getMontant());
            String result = personneService.retrait(request.getNumeroCompte(), montant);

            if (result.contains("succès")) {
                response = new PaymentResponse(request.getOrderId(), request.getOrderType(), true, "Paiement effectué");
            } else {
                response = new PaymentResponse(request.getOrderId(), request.getOrderType(), false, result);
            }
        } catch (Exception e) {
            response = new PaymentResponse(request.getOrderId(), request.getOrderType(), false, e.getMessage());
        }

        rabbitTemplate.convertAndSend(
                RabbitMQConfig.EXCHANGE,
                RabbitMQConfig.PAYMENT_RESPONSE_QUEUE,
                response
        );
    }
}
