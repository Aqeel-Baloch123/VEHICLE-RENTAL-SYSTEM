package models;

public class Car extends Vehicle {
    private int seats;
    private final double ratePerDay = 5000;
    private final double finePerDay = 2000;

    public Car(){
        super();
    }
    public Car(int id,String regNo,String brand,String model,boolean available,int seats){
        super(id,regNo,brand,model,available);
        this.seats = seats;
    }
    public void setSeats(int seats){
        if (seats > 0){
            this.seats = seats;
        }
    }
    public int getSeats(){
        return seats;
    }
    @Override
    public double calculateRent(int days){
        return days * ratePerDay;
    }
    @Override
    public double calculateFine(int extraDays){
        return extraDays * finePerDay;
    }
    @Override
    public String getType(){
        return "Car";
    }
    @Override
    public String getDetails(){
        return super.getDetails() + " | Seats: " + seats;
    }
    @Override
    public String toString(){
        return super.toString() + "," + seats;
    }
}
