package factory_method;

// Concrete Creator: Factory tạo xe tải
public class TruckFactory extends VehicleFactory {

    @Override
    public Vehicle createVehicle(String brand) {
        return new Truck(brand);
    }
}
