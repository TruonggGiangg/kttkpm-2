package singleton;

// Singleton: Sổ đăng ký phương tiện - chỉ có DUY NHẤT 1 instance trong toàn hệ thống
// Quản lý danh sách phương tiện đã đăng ký
import java.util.ArrayList;
import java.util.List;

public class VehicleRegistry {
    // Instance duy nhất (volatile đảm bảo thread-safe)
    private static volatile VehicleRegistry instance;

    // Danh sách phương tiện đã đăng ký
    private List<String> registeredVehicles;
    private int autoId;

    // Private constructor - không cho phép tạo instance từ bên ngoài
    private VehicleRegistry() {
        registeredVehicles = new ArrayList<>();
        autoId = 0;
        System.out.println("[Singleton] VehicleRegistry duoc khoi tao (chi 1 lan duy nhat).");
    }

    // Double-checked locking để đảm bảo thread-safe
    public static VehicleRegistry getInstance() {
        if (instance == null) {
            synchronized (VehicleRegistry.class) {
                if (instance == null) {
                    instance = new VehicleRegistry();
                }
            }
        }
        return instance;
    }

    // Đăng ký phương tiện mới
    public String registerVehicle(String vehicleInfo) {
        autoId++;
        String registration = "REG-" + String.format("%04d", autoId);
        String entry = registration + " | " + vehicleInfo;
        registeredVehicles.add(entry);
        System.out.println("[Singleton] Da dang ky: " + entry);
        return registration;
    }

    // Xem danh sách phương tiện đã đăng ký
    public void displayAllRegistrations() {
        System.out.println("\n===== SO DANG KY PHUONG TIEN =====");
        System.out.println("Tong so phuong tien: " + registeredVehicles.size());
        System.out.println("-----------------------------------");
        for (String v : registeredVehicles) {
            System.out.println("  " + v);
        }
        System.out.println("===================================\n");
    }

    // Đếm số phương tiện
    public int getCount() {
        return registeredVehicles.size();
    }
}
