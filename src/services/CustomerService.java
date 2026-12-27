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
    public void updateCustomer(int id,String name,String phone,String cnic,String licenseNumber){
        Customer c = findById(id);
    }

}
