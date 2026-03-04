package com.mycompany.oop_assignment_bank;

import java.util.Scanner;
public class OOP_Assignment_Bank {
    public static void main(String[] args) {
        Scanner input = new java.util.Scanner(System.in);
        
        Bank bank1 = new Bank("Little Saint James Bank");
        
        Bank current_bank = bank1;
        bank1.addCustomer("Dummy", "Account");
        
        boolean active = true;
        boolean home = true;
        boolean logging_in = false;
        boolean logged_in = false;
        
        String status = new String();
        int account_index = 0;
        while (active){
            while (home){
                 System.out.println("Log in as an admin or a customer?");
                 System.out.println("1. Admin");
                 System.out.println("2. Customer");
                 System.out.println("3. Quit");
                 System.out.println("Waiting for input....");

                 int chosen = input.nextInt();

                 if (chosen == 1){
                     status = "admin";
                     logged_in = true;
                     System.out.println("Welcome administrator");
                 }
                 else if (chosen == 2){
                     status = "customer";
                     logging_in = true;
                 }
                 else if (chosen == 3){
                     System.exit(0);
                 }

                 home = false;
                 System.out.println();
            }

            while (logging_in && (status.equals("customer"))){
                System.out.println("Who are you?");
                for (int i = 0; i < current_bank.getNumberOfCustomers(); i++){
                    System.out.println((i + 1) + ". " + current_bank.getCustomer(i).getFirstName() + " " + current_bank.getCustomer(i).getLastName());
                }

                account_index = input.nextInt() - 1;
                input.nextLine();
                logging_in = false;
                logged_in = true;
            }

            while (logged_in && (status.equals("customer"))){
                System.out.println("What actions do you want to commit " + current_bank.getCustomer(account_index).getFirstName() + "?");
                System.out.println("1. Balance Inquiry");
                System.out.println("2. Deposit");
                System.out.println("3. Withdraw");
                System.out.println("4. Transfer");
                System.out.println("5. Quit");
                System.out.println("Waiting for input...");

                int customer_choice = input.nextInt();
                input.nextLine();

                if (customer_choice == 1){
                    System.out.println("Current balance is: " + current_bank.getCustomer(account_index).getAccount().getBalance());
                }

                else if (customer_choice == 2){
                    System.out.println("How much?");
                    current_bank.getCustomer(account_index).getAccount().deposit(input.nextInt());
                    input.nextLine();
                }

                else if (customer_choice == 3){
                    System.out.println("How much?");
                    current_bank.getCustomer(account_index).getAccount().withdraw(input.nextInt());
                    input.nextLine();
                }

                else if (customer_choice == 4){
                    for (int i = 0; i < current_bank.getNumberOfCustomers(); i++){
                        System.out.println((i + 1) + ". " + current_bank.getCustomer(i).getFirstName() + " " + current_bank.getCustomer(i).getLastName());
                    }
                    System.out.println("Which account index?");
                    int customer_choice4 = input.nextInt() - 1;
                    System.out.println("How much?");
                    int amount = input.nextInt();
                    current_bank.getCustomer(account_index).getAccount().withdraw(amount);
                    current_bank.getCustomer(customer_choice4).getAccount().deposit(amount);

                }

                else if (customer_choice == 5){
                    System.exit(0);
                }

                System.out.println();
            }

            while (logged_in && (status.equals("admin"))){
                System.out.println("What actions do you want to commit administrator?");
                System.out.println("1. Add a new customer");
                System.out.println("2. Search a customer and display their details");
                System.out.println("3. Delete a customer's data");
                System.out.println("4. Display customers");
                System.out.println("5. Create an account for a customer");
                System.out.println("6. Home");
                System.out.println("7. Quit");
                System.out.println("Waiting for input...");

                int admin_choice = input.nextInt();
                input.nextLine();

                System.out.println();

                if (admin_choice == 1){
                    System.out.println("What is the first name of your new customer?");
                    String first = input.nextLine();

                    System.out.println();

                    System.out.println("What is the last name of your new customer?");
                    String last = input.nextLine();

                    current_bank.addCustomer(first, last); 
                    System.out.println("Customer successfully added");
                }

                else if (admin_choice == 2){
                    System.out.println("Search customer by first name");
                    String first2 = input.nextLine();

                    int j = 1;
                    for (int i = 0; i < current_bank.getNumberOfCustomers(); i++){
                        if (current_bank.getCustomer(i).getFirstName().equals(first2)){
                            System.out.println((j) + ". " + current_bank.getCustomer(i).getFirstName() + " " + current_bank.getCustomer(i).getLastName() + ": " + current_bank.getCustomer(i).getAccount().getBalance() + " in balance");
                            j++;
                        }
                    }
                }

                else if (admin_choice == 3){
                    for (int i = 0; i < current_bank.getNumberOfCustomers(); i++){
                        System.out.println((i + 1) + ". " + current_bank.getCustomer(i).getFirstName() + " " + current_bank.getCustomer(i).getLastName());
                    }

                    System.out.println("Choose which customer");
                    int admin_choice3 = input.nextInt();
                    input.nextLine();

                    current_bank.deleteCustomer(admin_choice3 - 1);
                }

                else if (admin_choice == 4){
                    System.out.print("Current customer amount: ");
                    System.out.println(current_bank.getNumberOfCustomers());

                    for (int i = 0; i < current_bank.getNumberOfCustomers(); i++){
                        System.out.println((i + 1) + ". " + current_bank.getCustomer(i).getFirstName() + " " + current_bank.getCustomer(i).getLastName());
                    }
                }

                else if (admin_choice == 5){
                    for (int i = 0; i < current_bank.getNumberOfCustomers(); i++){
                        System.out.println((i + 1) + ". " + current_bank.getCustomer(i).getFirstName() + " " + current_bank.getCustomer(i).getLastName());
                    }

                    System.out.println("Choose which customer");
                    int admin_choice5 = input.nextInt();
                    input.nextLine();

                    current_bank.getCustomer(admin_choice5).setAccount(new Account());
                    System.out.println("Account successfully created");
                }

                else if (admin_choice == 6){
                    home = true;
                    logging_in = false;
                    logged_in = false;
                }

                else if (admin_choice == 7){
                    System.exit(0);
                } 

                System.out.println();
            }
        }
    }
}
