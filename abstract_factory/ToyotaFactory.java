package abstract_factory;

// ========== Concrete Products cho Toyota ==========

// Concrete Product A2: Xe Toyota
class ToyotaVehicle implements AbstractVehicle {
    @Override
    public String getName() { return "Toyota Vios"; }

    @Override
    public String getType() { return "O to"; }

    @Override
    public double getPrice() { return 480000000; } // 480 triệu
}

// Concrete Product B2: Động cơ Toyota
class ToyotaEngine implements Engine {
    @Override
    public String getEngineType() { return "Toyota 1.5L Dual VVT-i"; }

    @Override
    public int getHorsepower() { return 107; }
}

// Concrete Factory 2: Toyota Factory
public class ToyotaFactory implements TransportFactory {

    @Override
    public AbstractVehicle createVehicle() {
        return new ToyotaVehicle();
    }

    @Override
    public Engine createEngine() {
        return new ToyotaEngine();
    }

    @Override
    public String getBrandName() {
        return "Toyota";
    }
}
