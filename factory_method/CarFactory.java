package factory_method;

// Concrete Creator: Factory tạo ô tô
public class CarFactory extends VehicleFactory {

    @Override
    public Vehicle createVehicle(String brand) {
        return new Car(brand);
    }
}
