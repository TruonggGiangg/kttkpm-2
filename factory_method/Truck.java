package factory_method;

// Concrete Product: Xe tải
public class Truck implements Vehicle {
    private String brand;

    public Truck(String brand) {
        this.brand = brand;
    }

    @Override
    public String getType() { return "Xe tai"; }

    @Override
    public int getSeats() { return 2; }

    @Override
    public double getPrice() { return 800000000; } // 800 triệu

    @Override
    public String getDescription() {
        return getType() + " " + brand + " - " + getSeats() + " cho - " + getPrice() + " VND";
    }
}
