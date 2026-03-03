package com.mycompany.oop_assignment_bank;

public class Account {
    private double balance = 0;
    
    public Account(){}
    public Account(double balance){
        if (balance > 0){
            this.balance = balance;       
        }
    }
  
    public double getBalance(){
        return this.balance;
    }
    
    public boolean deposit(double amount){
        if (amount > 0){
            this.balance += amount;
            return true;
        }
        return false;
    }
    
    public boolean withdraw(double amount){
        if (amount < this.balance && amount > 0){
            this.balance -= amount;
            return true;
        }
        return false;
    }
}
