package services;

import models.*;
import java.util.*;

public class CustomerService {
    private ArrayList<Customer> customers = new ArrayList<>();
    public void addCustomer(Customer c){
        customers.add(c);
    }
    public void addCustomer(String name,String phone,String cnic,String licenseNumber) throws Exception {
        checkFields(name, phone, cnic, licenseNumber);
        for (Customer c : customers) {
            if (c.getCnic().equals(cnic)) {
                throw new Exception("A customer with this CNIC already Exist");
            }
        }
        Customer c = new Customer(Customer.getNextId(), name, phone, cnic, licenseNumber);
        customers.add(c);
    }
    public Customer findById(int id){
        for(Customer c : customers){
            if(c.getId()==id){
                return c;
            }
        }
        return null;
    }
    public void updateCustomer(int id,String name,String phone,String cnic,String licenseNumber) throws Exception{
        Customer c = findById(id);
        if(c==null){
            throw new Exception("Customer Not found");
        }
        checkFields(name,phone,cnic,licenseNumber);
        c.setName(name);
        c.setPhone(phone);
        c.setCnic(cnic);
        c.setLicenseNumber(licenseNumber);
    }
    private void checkFields(String name,String phone,String cnic,String licenseNumber)throws Exception{
        if(name.isEmpty()||phone.isEmpty()||cnic.isEmpty()||licenseNumber.isEmpty()){
            throw new Exception("Please Fill All fields");
        }

    }



}
