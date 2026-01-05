package codeit.sb06.asyncp.order.dto;

public record OrderResponse(
        Long orderId,
        Long productId,
        Integer quantity,
        String status
) {
}
