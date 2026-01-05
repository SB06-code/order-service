package codeit.sb06.asyncp.inventory.controller;

import codeit.sb06.asyncp.inventory.dto.InventoryResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Random;

@RestController
@RequestMapping("/mock-inventory")
public class MockInventoryController {

    private final Random random = new Random();

    @GetMapping("/check/{productId}")
    public ResponseEntity<?> checkStock(@PathVariable Long productId) {

        try {
            Thread.sleep(random.nextInt(2000) + 1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        if (productId == 999L) {
            throw new RuntimeException("service down");
        }

        if (productId >= 900L) {
            if (random.nextInt(10) < 8) {
                throw new RuntimeException("service temporarily unavailable");
            }
        }



        boolean inStock = random.nextBoolean();
        int quantity = inStock ? random.nextInt(100) + 1 : 0;

        return ResponseEntity.ok(new InventoryResponse(productId, inStock, quantity));
    }
}
