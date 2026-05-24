package btvn.it211_ss8_ex5.service;

import btvn.it211_ss8_ex5.dto.OrderRequest;
import btvn.it211_ss8_ex5.entity.StockOrder;
import btvn.it211_ss8_ex5.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;

    // Hàm này hoàn toàn "Sạch", không chứa Logic kiểm duyệt bảo mật
    public StockOrder placeOrder(OrderRequest request, String username) {
        StockOrder order = new StockOrder();
        order.setUsername(username);
        order.setStockCode(request.getStockCode());
        order.setQuantity(request.getQuantity());
        order.setPrice(request.getPrice());
        order.setOrderType(request.getOrderType());
        order.setStatus("PENDING_MATCH");
        order.setCreatedAt(LocalDateTime.now());

        return orderRepository.save(order);
    }
}