package abstract_factory;

// Abstract Factory: Tạo bộ sản phẩm (phương tiện + động cơ) theo hãng
public interface TransportFactory {
    AbstractVehicle createVehicle();
    Engine createEngine();
    String getBrandName();
}
