package codeit.sb06.asyncp.order.service;

import codeit.sb06.asyncp.order.dto.InventoryResponse;
import io.github.resilience4j.circuitbreaker.CallNotPermittedException;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.Duration;

@Slf4j
@Component
@RequiredArgsConstructor
public class InventoryCheckAdapter implements InventoryCheckService {

    private final WebClient inventoryWebClient;

    @Override
    @CircuitBreaker(name = "inventory", fallbackMethod = "fallbackStock")
    public InventoryStatus checkStock(Long productId) {
        log.info("[{}] 재고 확인 API 호출 - 상품 ID: {}", Thread.currentThread().getName(), productId);

        return inventoryWebClient.get()
                .uri("/check/{productId}", productId)
                .retrieve()
                .bodyToMono(InventoryResponse.class)
                .map(body -> new InventoryStatus(
                        body.productId(),
                        body.inStock(),
                        body.availableQuantity()
                    )
                ).timeout(Duration.ofSeconds(5))
                .block();
    }

    public InventoryStatus fallbackStock(Long productId, Exception ex) {
        if (ex instanceof CallNotPermittedException) {
            log.warn("Circuit OPEN");
        } else {
            log.warn("API 호출 실패");
        }
        throw new RuntimeException("API 호출 실패로 인한 fallback 로직 예외 발생");
    }
}
