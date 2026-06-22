package iman;
/*
TEST 2 (PRACTICAL)
SUBJECT CODE    : SECJ2154
SUBJECT NAME    : OBJECT ORIENTED PROGRAMMING
YEAR/COURSE     : 2 (SECB/ SECJ/ SECP/ SECR/ SECV)
TIME            : 08:00 PM– 10:00 PM MYT (2 HOURS)
DATE            : 29th MAY 2024 (WEDNESDAY)

NAME            : ???
MATRIC NO       : ???
YEAR/PROGRAM    : ???
SECTION         : ???
LECTURER NAME   : ???

Objective:
Refer Question Booklet.
*/

import java.util.ArrayList;

class Bank { //Total 15 marks for Bank class
    
    private String name;
    private Address address;
    private ArrayList<Account> accounts;
    
    public Bank(String name, Address address){
        this.name = name;
        this.address = address;
        this.accounts = new ArrayList<>();
    }

    public String getName(){
        return this.name;
    }

    public void addAccount(Account account){
        this.accounts.add(account);    
        
    } 

    public void removeAccount(Account account){
        accounts.remove(accounts); 
    }

    public void prinAllInfo(){
        System.out.println("Bank Name: " + name);
        System.out.println("Bank Address: " + address.getFullAddress());
        System.out.println("List of Account(s) Registered: " + accounts.size());
        System.out.println("List of Account(s): ");
        for (int i = 0; i < accounts.size(); i++){
            System.out.println(i+1 + ". Account #: " + accounts.get(i).getAccountNumber() + ", Type: " + accounts.get(i).getType());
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

    public String getAccountNumber(){
        return accountNumber;
    }

    public double getBalance(){
        return balance;
    }

    public String getType(){
        return type;
    }

    public void deposit(double amount){
        balance += amount;
        Transaction transaction = new Transaction("Deposit", amount); 
        transactions.add(transaction);
    }

    public void withdraw(double amount){
        if(balance > amount){
            balance -= amount;
            Transaction transaction = new Transaction("Withdrawal", amount); 
            transactions.add(transaction);
        } 
    }

    public void printAllInfo(){
        System.out.println("Account #: " + accountNumber);
        System.out.println("Owner: " + owner);
        System.out.println("Type : " + type);
        System.out.println("Balance: " + balance);
        System.out.println("Number of Transaction(s): " + transactions.size());
        System.out.println("List of Transaction(s): ");
        for (int i = 0; i < transactions.size(); i++){
            System.out.println(i+1 + ". Type: " + transactions.get(i).getTransactionType() + ", Amount: " + transactions.get(i).getAmount());
        }
        System.out.println();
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
    }

    public String getCustomerID(){
        return customerID;
    }

    public String getName(){
        return name;
    }

    public String getAddress(){
        return this.address.getFullAddress();
    }

    public void addAccount(Account account, Bank bank){
        accounts.add(account);
        bank.addAccount(account);
        account.setOwner(name);
    }

    public void removeAccount(Account account, Bank bank){
        bank.removeAccount(account);
        accounts.remove(account);
    }

    public void prinAllInfo(){
        System.out.println("Customer Name: " + name);
        System.out.println("Customer ID: " + customerID);
        System.out.println("Customer Address: " + address.getFullAddress());
        System.out.println("Number of Account(s) Registered: " + this.accounts.size());
        System.out.println("List of Account(s): ");
        for (int i = 0; i < accounts.size(); i++){
            System.out.println(i+1 + ". Account #: " + accounts.get(i).getAccountNumber() + ", Balance: " + accounts.get(i).getBalance() + ", Type: " + accounts.get(i).getType());
        }
        System.out.println();
    }

}

class Address { //Total 5 marks
    
    private String roadName;
    private String city;
    private String state;
    private String country;
    
    public Address(String roadName, String city, String state, String country){
        this.roadName = roadName;
        this.city = city;
        this.state = state;
        this.country = country;
    }

    public String getFullAddress(){
        return roadName + ", " + city + ", " + state + ", " + country;
    }
}

class Transaction { //Total 5 marks
    private String transactionType;
    private double amount;

    public Transaction(String transactionType, double amount ){
        this.transactionType = transactionType;
        this.amount = amount;
    }

    public String getTransactionType(){
        return transactionType;
    }

    public double getAmount(){
        return amount;
    }
}

public class BankingSystem_iman { //Total 15 marks
    public static void main(String[] args) {
        // Create TWO (2) address objects, 1 for bank and 1 for customer
        // 1 marks
        Address add1 = new Address("Jalan Kebudayaan", "Skudai", "Johor", "Malaysia");
        // 1 marks
        Address add2 = new Address("Jalan Pendididkan", "Skudai", "Johor", "Malaysia");

        // Create a bank object
        // 1 marks
        Bank bank1 = new Bank("Beacon Bank", add1);

        // Create a customer object
        // 1 marks
        Customer cust1 = new Customer("C001", "John Doe", add2);

        // Create an account object and link it to the customer object
        // 1 marks
        Account acc1 = new Account("A001", "Savings");
        // 1 marks
        cust1.addAccount(acc1, bank1);

        // Create another account object and link it to the customer object
        // 1 marks
        Account acc2 = new Account("A002", "Current");
        // 1 marks
        cust1.addAccount(acc2, bank1);

        // Deposit and withdraw from the first account
        // 1 marks
        acc1.deposit(1000);
        // 1 marks
        acc1.withdraw(200);

        // Deposit to the second account
        // 1 marks
        acc2.deposit(2000);

        // Print info for bank, account 1 & 2, customer
        // 0.5 marks
        bank1.prinAllInfo();
        // 0.5 marks
        acc1.printAllInfo();
        // 0.5 marks
        acc2.printAllInfo();
        // 0.5 marks
        cust1.prinAllInfo();

        // Remove account 2 from customer
        // 1 marks
        cust1.removeAccount(acc2, bank1);

        // Print info for bank, customer
        // 0.5 marks
        bank1.prinAllInfo();
        // 0.5 marks
        cust1.prinAllInfo();
    }
}
