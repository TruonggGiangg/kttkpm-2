package factory_method;

// Concrete Product: Ô tô
public class Car implements Vehicle {
    private String brand;

    public Car(String brand) {
        this.brand = brand;
    }

    @Override
    public String getType() { return "O to"; }

    @Override
    public int getSeats() { return 4; }

    @Override
    public double getPrice() { return 500000000; } // 500 triệu

    @Override
    public String getDescription() {
        return getType() + " " + brand + " - " + getSeats() + " cho - " + getPrice() + " VND";
    }
}
