package btvn.it211_ss8_ex5.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "stock_orders")
@Data
public class StockOrder {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;
    private String stockCode;
    private Integer quantity;
    private Double price;
    private String orderType;
    private String status;
    private LocalDateTime createdAt;
}