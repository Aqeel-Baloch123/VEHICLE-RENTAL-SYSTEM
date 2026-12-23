package models;

public class Bike extends Vehicle {
    private int engineCC;
    private final double ratePerDay = 1500;
    private final double finePerDay = 500;

    public Bike(){
        super();
    }
    public Bike(int id,String regNo,String brand,String model,boolean available,int engineCC){
        super(id,regNo,brand,model,available);
        this.engineCC = engineCC;
    }
    public void setEngineCC(int engineCC){
        if (engineCC > 0){
            this.engineCC = engineCC;
        }
    }
    public int getEngineCC(){
        return engineCC;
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
        return "Bike";
    }
    @Override
    public String getDetails(){
        return super.getDetails() + " | Engine : " + engineCC + "cc";
    }
    @Override
    public String toString(){
        return super.toString() + "," + engineCC;
    }
}
