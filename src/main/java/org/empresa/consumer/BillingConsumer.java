package org.empresa.consumer;


import lombok.extern.log4j.Log4j2;
import org.empresa.orders.OrderCreated;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Log4j2
@Service
public class BillingConsumer {

    @RabbitListener(queues = "orders.q")
    public void handle(OrderCreated order) {
        log.info("\uD83D\uDCB0 Processing payment for order {} amount={}", order.id(), order.amountCents());

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        log.info("✅ Finished billing for {}", order.id());
    }
}