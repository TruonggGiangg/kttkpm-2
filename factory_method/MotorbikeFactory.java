package factory_method;

// Concrete Creator: Factory tạo xe máy
public class MotorbikeFactory extends VehicleFactory {

    @Override
    public Vehicle createVehicle(String brand) {
        return new Motorbike(brand);
    }
}
