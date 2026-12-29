package models;

abstract public class Vehicle implements Rentable {
    private int id;
    private String regNo;
    private String brand;
    private String model;
    private boolean available;
    static int lastId = 0;

    public Vehicle() {
        regNo = "";
        brand = "";
        model = "";
        available = true;
    }

    public Vehicle(int id, String regNo, String brand, String model, boolean available) {
        this.id = id;
        this.regNo = regNo;
        this.brand = brand;
        this.model = model;
        this.available = available;
    }

    public static int getNextId() {
        lastId++;
        return lastId;
    }

    public static void setLastId(int id) {
        lastId = id;
    }

    public void setId(int id) {
        if (id > 0) {
            this.id = id;
        } else {
            System.out.println("Invalid ID");
        }
    }

    public int getId() {
        return id;
    }

    public void setRegNo(String regNo) {
        if (regNo != null) {
            this.regNo = regNo;
        }
    }

    public String getRegNo() {
        return regNo;
    }

    public void setBrand(String brand) {
        if (brand != null) {
            this.brand = brand;
        }
    }

    public String getBrand() {
        return brand;
    }

    public void setModel(String model) {
        if (model != null) {
            this.model = model;
        }
    }

    public String getModel() {
        return model;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public boolean isAvailable() {
        return available;
    }

    abstract public double calculateRent(int days);

    abstract public double calculateFine(int extraDays);

    abstract public String getType();

    public String getDetails() {
        String status;
        if (available) {
            status = "Available";
        } else {
            status = "Rented";
        }
        return "Id: " + id + " | " + getType() + " | " + brand + " " + model + " | Reg: " + regNo + " | " + status;
    }

    @Override
    public String toString() {
        return getType() + "," + id + "," + regNo + "," + brand + "," + model + "," + available;
    }
}

