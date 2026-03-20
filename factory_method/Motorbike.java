package factory_method;

// Concrete Product: Xe máy
public class Motorbike implements Vehicle {
    private String brand;

    public Motorbike(String brand) {
        this.brand = brand;
    }

    @Override
    public String getType() { return "Xe may"; }

    @Override
    public int getSeats() { return 2; }

    @Override
    public double getPrice() { return 30000000; } // 30 triệu

    @Override
    public String getDescription() {
        return getType() + " " + brand + " - " + getSeats() + " cho - " + getPrice() + " VND";
    }
}
