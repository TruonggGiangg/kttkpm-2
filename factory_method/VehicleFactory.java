package factory_method;

// Creator (Abstract): Factory Method - định nghĩa phương thức tạo phương tiện
public abstract class VehicleFactory {

    // Factory Method: Lớp con sẽ quyết định tạo loại phương tiện nào
    public abstract Vehicle createVehicle(String brand);

    // Template method: Tạo và đăng ký phương tiện
    public Vehicle orderVehicle(String brand) {
        Vehicle vehicle = createVehicle(brand);
        System.out.println("[Factory Method] Da tao: " + vehicle.getDescription());
        return vehicle;
    }
}
