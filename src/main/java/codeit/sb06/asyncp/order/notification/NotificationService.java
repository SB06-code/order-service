package codeit.sb06.asyncp.order.notification;

import codeit.sb06.asyncp.order.event.OrderCreatedEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class NotificationService {

    @Async("eventHandlerTaskExecutor")
    @EventListener
    public void logOrderActivity(OrderCreatedEvent event) {
        log.info("[{}] Event 수신: {}", Thread.currentThread().getName(), event);
    }
}
