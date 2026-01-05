package codeit.sb06.asyncp.order.service;

public interface InventoryCheckService {
    InventoryStatus checkStock(Long productId);
}
