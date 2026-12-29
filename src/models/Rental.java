package models;

public class Rental implements Billable {
    private int rentalId;
    private Customer customer;
    private Vehicle vehicle;
    private int days;
    private int daysKept;
    private double rent;
    private double discount;
    private double fine;
    private boolean returned;
    static int lastId = 0;

    public Rental() {

    }

    public Rental(int rentalId, Customer customer, Vehicle vehicle, int days, int daysKept, double rent, double discount, double fine, boolean returned) {
        this.rentalId = rentalId;
        this.customer = customer;
        this.vehicle = vehicle;
        this.days = days;
        this.daysKept = daysKept;
        this.rent = rent;
        this.discount = discount;
        this.fine = fine;
        this.returned = returned;
    }

    public Rental(int rentalId, Customer customer, Vehicle vehicle, int days, double discountPercent) {
        this.rentalId = rentalId;
        this.customer = customer;
        this.vehicle = vehicle;
        this.days = days;
        this.rent = vehicle.calculateRent(days);
        this.discount = rent * discountPercent / 100;
        this.fine = 0;
        this.returned = false;
    }

    public static void setLastId(int id) {
        lastId = id;
    }

    public void returnVehicle(int daysKept) {
        this.daysKept = daysKept;
        if (daysKept > days) {
            fine = vehicle.calculateFine(daysKept - days);
        } else {
            fine = 0;
        }
        returned = true;
        vehicle.setAvailable(true);
    }

    public double getRentAfterDiscount() {
        return rent - discount;
    }

    @Override
    public double getTotal() {
        return rent - discount + fine;
    }

    public int getRentalId() {
        return rentalId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public int getDays() {
        return days;
    }

    public int getDaysKept() {
        return daysKept;
    }

    public double getRent() {
        return rent;
    }

    public double getDiscount() {
        return discount;
    }

    public double getFine() {
        return fine;
    }

    public boolean isReturned() {
        return returned;
    }

    public static int getNextId() {
        lastId++;
        return lastId;
    }

    @Override
    public String getDetails() {
        String text = "Rental " + rentalId + " | " + customer.getName() + " | " + vehicle.getBrand() + " " + vehicle.getModel();
        text = text + " | Days: " + days;
        if (returned) {
            text = text + " | Returned after " + daysKept + " days";
        } else {
            text = text + " | Not returned yet";
        }
        if (discount > 0) {
            text = text + " | Discount: " + discount;
        }
        text = text + " | Fine: " + fine + " | Total: " + getTotal();
        return text;
    }

    @Override
    public String toString() {
        return rentalId + "," + customer.getId() + "," + vehicle.getId() + "," + days + "," + daysKept + "," + rent + "," + fine + "," + returned + "," + discount;
    }

}
