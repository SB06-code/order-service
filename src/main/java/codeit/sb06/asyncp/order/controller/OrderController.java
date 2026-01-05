package codeit.sb06.asyncp.order.controller;

import codeit.sb06.asyncp.order.dto.OrderRequest;
import codeit.sb06.asyncp.order.dto.OrderResponse;
import codeit.sb06.asyncp.order.service.OrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<?> createOrder(@RequestBody OrderRequest request) {
        long startTime = System.currentTimeMillis();

        try {
            OrderResponse response = orderService.createOrder(request);
            long duration = System.currentTimeMillis() - startTime;
            log.info("⏱️ 총 처리 시간: {} ms", duration);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            long duration = System.currentTimeMillis() - startTime;
            log.info("❌ 주문 실패 (처리 시간: {} ms): {}", duration, e.getMessage());
            throw e;
        }
    }
}
