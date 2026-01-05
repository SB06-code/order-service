package codeit.sb06.asyncp.order.service;

public record InventoryStatus(
        Long productId,
        Boolean inStock,
        Integer availableQuantity
) {
}
