package codeit.sb06.asyncp.order.dto;

public record InventoryResponse(
        Long productId,
        Boolean inStock,
        Integer availableQuantity
) {
}
