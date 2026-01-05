package codeit.sb06.asyncp.inventory.dto;

public record InventoryResponse(
        Long productId,
        Boolean inStock,
        Integer availableQuantity
) {
}
