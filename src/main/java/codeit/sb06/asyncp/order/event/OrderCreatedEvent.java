package codeit.sb06.asyncp.order.event;

public record OrderCreatedEvent(
        Long orderId,
        Long productId,
        Integer quantity,
        String customerEmail
) {
}
