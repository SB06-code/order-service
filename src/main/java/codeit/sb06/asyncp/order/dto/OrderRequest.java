package codeit.sb06.asyncp.order.dto;

public record OrderRequest(
        Long productId,
        Integer quantity
) {
}
