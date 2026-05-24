package btvn.it211_ss8_ex5.controller;

import btvn.it211_ss8_ex5.dto.OrderRequest;
import btvn.it211_ss8_ex5.entity.StockOrder;
import btvn.it211_ss8_ex5.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping("/place")
    public ResponseEntity<StockOrder> placeOrder(
            @RequestHeader(value = "X-User", defaultValue = "UNKNOWN") String username,
            @Valid @RequestBody OrderRequest request) {

        StockOrder placedOrder = orderService.placeOrder(request, username);
        return ResponseEntity.ok(placedOrder);
    }
}