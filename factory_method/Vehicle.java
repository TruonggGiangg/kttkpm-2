package factory_method;

// Product Interface: Định nghĩa phương tiện giao thông
public interface Vehicle {
    String getType();       // Loại phương tiện
    int getSeats();         // Số chỗ ngồi
    double getPrice();      // Giá
    String getDescription();// Mô tả chi tiết
}
