package com.mycompany.oop_assignment_bank;

public class Customer {
   private String firstName = new String();
   private String lastName = new String();
   private Account account = new Account();
   
   public Customer(String f, String l){
       this.firstName = f;
       this.lastName = l;
   }
   
   public String getFirstName(){
       return this.firstName;
   }
   
   public String getLastName(){
       return this.lastName;
   }
   
   public Account getAccount(){
       return this.account;
   }
   
   public void setAccount(Account acct){
       this.account = acct;
   }
}
