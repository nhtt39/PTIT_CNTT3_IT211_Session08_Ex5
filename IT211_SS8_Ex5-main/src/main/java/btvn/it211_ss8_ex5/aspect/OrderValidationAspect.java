package btvn.it211_ss8_ex5.aspect;

import btvn.it211_ss8_ex5.dto.OrderRequest;
import btvn.it211_ss8_ex5.exception.InsufficientFundsException;
import btvn.it211_ss8_ex5.exception.MarginViolationException;
import btvn.it211_ss8_ex5.exception.MarketClosedException;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.time.LocalTime;

@Aspect
@Component
@Slf4j
public class OrderValidationAspect {

    // Pointcut tái sử dụng cho tất cả các Advice
    private final String PLACE_ORDER_POINTCUT =
            "execution(* btvn.it211_ss8_ex5.service.OrderService.placeOrder(..)) && args(request, username)";

    // Lớp 1: Kiểm tra Giờ giao dịch
    @Before(value = PLACE_ORDER_POINTCUT, argNames = "joinPoint,request,username")
    @Order(1)
    public void checkMarketHours(JoinPoint joinPoint, OrderRequest request, String username) {
        log.info("[Layer 1] Checking Market Hours...");
        LocalTime now = LocalTime.now();
    }

    // Lớp 2: Kiểm tra Số dư khả dụng
    @Before(value = PLACE_ORDER_POINTCUT, argNames = "joinPoint,request,username")
    @Order(2)
    public void checkFunds(JoinPoint joinPoint, OrderRequest request, String username) {
        log.info("[Layer 2] Checking Available Funds for {}", username);
        if ("BUY".equalsIgnoreCase(request.getOrderType())) {
            double totalRequired = request.getPrice() * request.getQuantity();
            // Giả lập logic kiểm tra DB: Nếu user là 'GUEST' thì luôn báo hết tiền
            if ("GUEST".equals(username) && totalRequired > 1000) {
                throw new InsufficientFundsException("Số dư khả dụng không đủ để đặt lệnh mua này.");
            }
        }
    }

    // Lớp 3: Kiểm tra Cảnh báo Ký quỹ (Margin)
    @Before(value = PLACE_ORDER_POINTCUT, argNames = "joinPoint,request,username")
    @Order(3)
    public void checkMarginRules(JoinPoint joinPoint, OrderRequest request, String username) {
        log.info("[Layer 3] Checking Margin Rules for {}", request.getStockCode());
        // Giả lập: Cổ phiếu mã "ROS" hoặc "FLC" bị cấm giao dịch Margin/đặt lệnh
        if ("ROS".equals(request.getStockCode()) || "FLC".equals(request.getStockCode())) {
            throw new MarginViolationException("Mã chứng khoán này đang bị đình chỉ giao dịch hoặc vi phạm tỷ lệ ký quỹ.");
        }
    }
}