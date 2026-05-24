package btvn.it211_ss8_ex5.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class OrderRequest {

    // Bẫy định dạng: Phải là 3 chữ cái in hoa từ A-Z
    @NotBlank(message = "Mã chứng khoán không được để trống")
    @Pattern(regexp = "^[A-Z]{3}$", message = "Mã chứng khoán không hợp lệ! Phải bao gồm đúng 3 chữ cái in hoa (VD: VNM, SSI).")
    private String stockCode;

    @NotNull(message = "Khối lượng không được để trống")
    @Min(value = 100, message = "Khối lượng đặt lệnh tối thiểu là 100")
    private Integer quantity;

    @NotNull(message = "Giá đặt lệnh không được để trống")
    @Positive(message = "Giá đặt lệnh phải lớn hơn 0")
    private Double price;

    @NotBlank(message = "Loại lệnh không được để trống")
    @Pattern(regexp = "^(BUY|SELL)$", message = "Loại lệnh chỉ được là BUY hoặc SELL")
    private String orderType;

    // Bẫy lô giao dịch (Lot Size Trap): Khối lượng phải chia hết cho 100
    // Spring Validation sẽ tự động gọi hàm bắt đầu bằng "is..." có chứa @AssertTrue
    @AssertTrue(message = "Khối lượng đặt lệnh sai quy định! Phải là bội số của 100 (VD: 100, 200, 1500).")
    public boolean isValidLotSize() {
        if (quantity == null) return true; // Bỏ qua nếu null để @NotNull xử lý
        return quantity % 100 == 0;
    }
}