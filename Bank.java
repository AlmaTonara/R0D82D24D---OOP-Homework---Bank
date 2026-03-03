package com.mycompany.oop_assignment_bank;

import java.util.ArrayList;

public class Bank {
    private String bankName;
    private ArrayList<Customer> customers = new ArrayList<>();
    private static int numberOfCustomers;

    public Bank(String bankName) {
        this.bankName = bankName;
    }
    
    public void addCustomer(String fName, String lName){
        customers.add(new Customer(fName,lName));
        numberOfCustomers++;
    }
    
    public void deleteCustomer(int index){
        customers.remove(index);
        numberOfCustomers--;
    }
   
    public int getNumberOfCustomers(){
        return numberOfCustomers;
    }
    
    public Customer getCustomer(int index){
        return customers.get(index);
    }
}
