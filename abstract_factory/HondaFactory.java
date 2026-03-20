package abstract_factory;

// ========== Concrete Products cho Honda ==========

// Concrete Product A1: Xe Honda
class HondaVehicle implements AbstractVehicle {
    @Override
    public String getName() { return "Honda Wave Alpha"; }

    @Override
    public String getType() { return "Xe may"; }

    @Override
    public double getPrice() { return 18000000; } // 18 triệu
}

// Concrete Product B1: Động cơ Honda
class HondaEngine implements Engine {
    @Override
    public String getEngineType() { return "Honda 110cc"; }

    @Override
    public int getHorsepower() { return 9; }
}

// Concrete Factory 1: Honda Factory
public class HondaFactory implements TransportFactory {

    @Override
    public AbstractVehicle createVehicle() {
        return new HondaVehicle();
    }

    @Override
    public Engine createEngine() {
        return new HondaEngine();
    }

    @Override
    public String getBrandName() {
        return "Honda";
    }
}
