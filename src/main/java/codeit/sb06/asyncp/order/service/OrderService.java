package codeit.sb06.asyncp.order.service;

import codeit.sb06.asyncp.order.dto.OrderRequest;
import codeit.sb06.asyncp.order.dto.OrderResponse;
import codeit.sb06.asyncp.order.event.OrderCreatedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.util.concurrent.atomic.AtomicLong;

@Slf4j
@Service
@RequiredArgsConstructor
public class OrderService {

    private final InventoryCheckService inventoryService;
    private final ApplicationEventPublisher eventPublisher;
    private final AtomicLong orderIdGenerator = new AtomicLong(1);

    public OrderResponse createOrder(OrderRequest request) {
        log.info("[{}] 주문 처리 시작 - 상품 ID: {}", Thread.currentThread().getName(), request.productId());

        InventoryStatus inventory = inventoryService.checkStock(request.productId());

        if (!inventory.inStock()) {
            throw new RuntimeException("재고 부족");
        }

        Long orderId = orderIdGenerator.getAndIncrement();
        OrderResponse order = new OrderResponse(
                orderId,
                request.productId(),
                request.quantity(),
                "CREATED"
        );

        eventPublisher.publishEvent(new OrderCreatedEvent(
                order.orderId(),
                order.productId(),
                order.quantity(),
                "customer@example.com"
        ));

        log.info("[{}] 주문 생성 완료 - 주문 ID: {}", Thread.currentThread().getName(), orderId);
        return order;
    }
}
