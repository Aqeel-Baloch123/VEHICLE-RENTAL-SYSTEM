package models;

public class Customer extends Person {
    private String cnic;
    private String licenseNumber;
    static int lastId=0;
    public Customer(){
        super();
        cnic = "";
        licenseNumber = "";
    }
    public Customer(int id, String name, String phone, String cnic, String licenseNumber) {
        super(id, name, phone);
        this.cnic = cnic;
        this.licenseNumber = licenseNumber;
    }
    public static int getNextId(){
        lastId++;
        return lastId;
    }

    public static void setLastId(int id) {
        lastId = id;
    }
    public void setCnic(String cnic){
        if(cnic!=null){
            this.cnic=cnic;
        }
    }
    public String getCnic() {
        return cnic;
    }
    public void setLicenseNumber(String licenseNumber){
        if(licenseNumber!=null){
            this.licenseNumber=licenseNumber;
        }
    }
    public String getLicenseNumber() {
        return licenseNumber;
    }
    @Override
    public String getRoleDetails(){
        return "Customer: " + getName() + " | CNIC: " + cnic + " | License: " + licenseNumber;
    }
    @Override
    public String toString(){
        return super.toString() + "," + cnic + "," + licenseNumber;
    }
}
