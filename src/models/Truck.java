package models;

public class Truck extends Vehicle {
    private int loadCapacity;
    private final double ratePerDay = 8000;
    private final double finePerDay = 3000;

    public Truck() {
        super();
    }

    public Truck(int id, String regNo, String brand, String model, boolean available, int loadCapacity) {
        super(id, regNo, brand, model, available);
        this.loadCapacity = loadCapacity;
    }

    public void setLoadCapacity(int loadCapacity) {
        if (loadCapacity > 0) {
            this.loadCapacity = loadCapacity;
        }
    }

    public int getLoadCapacity() {
        return loadCapacity;
    }

    @Override
    public double calculateRent(int days) {
        return days * (ratePerDay + loadCapacity * 0.1);
    }

    @Override
    public double calculateFine(int extraDays) {
        return extraDays * finePerDay;
    }

    @Override
    public String getType() {
        return "Truck";
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Load : " + loadCapacity + "Kg";
    }

    @Override
    public String toString() {
        return super.toString() + "," + loadCapacity;
    }


}
