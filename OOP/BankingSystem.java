/*
TEST 2 (PRACTICAL)
SUBJECT CODE    : SECJ2154
SUBJECT NAME    : OBJECT ORIENTED PROGRAMMING
YEAR/COURSE     : 2 (SECB/ SECJ/ SECP/ SECR/ SECV)
TIME            : 08:00 PM– 10:00 PM MYT (2 HOURS)
DATE            : 29th MAY 2024 (WEDNESDAY)

NAME            : AHMAD ADIB ZIKRI BIN A.MAZLAM
MATRIC NO       : A23CS0205
YEAR/PROGRAM    : 2/SECPH
SECTION         : 03
LECTURER NAME   : DR KHATIB

Objective:
Refer Question Booklet.
*/

import java.util.ArrayList;

import iman.Account;
import iman.Address;
import iman.Transaction;

class Bank { //Total 15 marks for Bank class
    private String name;
    private Address address;
    private ArrayList<Account> accounts;

    public Bank(String name, Address address){
        this.name=name;
        this.address=address;
        this.accounts = new ArrayList<>();
    }

    public String getName(){
        return this.name;
    }

    public String getAddress(){
        return this.address;
    }

    public void addAccount(Account account){
        this.accounts.add(account);
    }

    public void removeAccount(Account account){
        accounts.remove(account);

    }

    public void prinAllInfo(){
        System.out.println("Bank Name: "+ name);
        System.out.println("Bank Address: " + address);
        System.out.println("Number of Accounts (s) Registered: " + accounts.size());
        System.out.println("List of Account(s): ");
        for(int i = 0; i < transactions.size(); i++){
            System.out.println(i+1 + "Account #: " + accounts.get(i).getAccountNumber() + ", Type: " + accounts.get(i).getType());

        }
        System.out.println();


    }
}

class Account { //Total 15 marks
    private String accountNumber;
    private String owner;
    private double balance;
    private String type;
    private ArrayList<Transaction> transactions;

    public Account(String accountNumber, String type){
        this.accountNumber = accountNumber;
        this.type = type;
        owner = "";
        transactions = new ArrayList<>();

    }

    public void setOwner(String owner){
        this.owner = owner;

    }

    public getAccountNumber(){
        return accountNumber;

    }

    public getBalance(){
        return balance;

    }

    public getType(){
        return type;
    }

    public void deposit(double amount){
        balance = balance + amount;
        Transaction transaction = new Transaction("Deposit", amount);
        transactions.add(transaction);
    }

    public void withdraw(double amount){
        if(balance > amount){
            balance = balance - amount;
            Transaction transaction - new Transaction("Withdraw", amount);
            transactions.add(transaction);

        }

    public void printAllInfo(){
        System.out.println("Account #: " + accountNumber);
        System.out.println("Owner: " + owner);
        System.out.println("Type: "+ type);
        System.out.println("Number of transaction(s): " + transactions);
        System.out.println("List of transaction(s): ");
        for(int i = 0; i < transactions.size(); i++){
            System.out.println(i+1 + ". Type: "+ accounts.get(i).
        }
    }
        
        
    }
}

class Customer { //Total 15 marks
    private String customerID;
    private String name;
    private Address address;
    private ArrayList<Account> accounts;

    public Customer(String customerID, String name, Address address){
        this.customerID = customerID;
        this.name = name;
        this.address = address;
        accounts = new ArrayList<>();

    public 
}

class Address { //Total 5 marks
    // ???
    // ???
    // ???
}

class Transaction { //Total 5 marks
    // ???
    // ???
    // ???
}

public class BankingSystem { //Total 15 marks
    public static void main(String[] args) {
        // Create TWO (2) address objects, 1 for bank and 1 for customer
        // 1 marks
        // 1 marks

        // Create a bank object
        // 1 marks

        // Create a customer object
        // 1 marks

        // Create an account object and link it to the customer object
        // 1 marks
        // 1 marks

        // Create another account object and link it to the customer object
        // 1 marks
        // 1 marks

        // Deposit and withdraw from the first account
        // 1 marks
        // 1 marks

        // Deposit to the second account
        // 1 marks

        // Print info for bank, account 1 & 2, customer
        // 0.5 marks
        // 0.5 marks
        // 0.5 marks
        // 0.5 marks

        // Remove account 2 from customer
        // 1 marks

        // Print info for bank, customer
        // 0.5 marks
        // 0.5 marks
    }
}
