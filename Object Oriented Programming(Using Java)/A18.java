/*Problem Statement:

An online shopping system supports different types of payments.
Every payment has some common information and behavior:
• A payment has a transaction ID. 
• A payment has an amount. 
• Every payment should provide a method to process the 
payment. 
• Every payment should provide a method to display payment 
details. 
However, the way a payment is processed is different for each payment 
method.
A CreditCardPayment should:
• Process payment using a credit card. 
• Display the credit card payment details. 
A UPIPayment should:
• Process payment using UPI. 
• Display the UPI payment details. 
Since the common properties and behavior are shared by all payment 
types, create an abstract class Payment.
The Payment class should contain:
• transactionId 
• amount 
• A constructor to initialize these values. 
• A concrete method displayBasicDetails(). 
• An abstract method processPayment(). 
• An abstract method displayPaymentDetails(). 
Create two child classes:
• CreditCardPayment 
• UPIPayment 
Both classes should extend the abstract class Payment and provide their 
own implementation of the abstract methods.
Main Method
1. Create an object of CreditCardPayment. 
2. Create an object of UPIPayment. 
3. Process both payments. 
4. Display their payment details. 
Test Case
----- CREDIT CARD PAYMENT -----
Transaction ID: TXN101
Amount: Rs. 2500.0
Payment processed using Credit Card.
Credit Card Payment Details displayed.
----- UPI PAYMENT -----
Transaction ID: TXN102
Amount: Rs. 1500.0
Payment processed using UPI.
UPI Payment Details displayed.*/

//Source Code:

abstract class Payment {
    String transactionId;
    double amount;

    Payment(String transactionId, double amount) {
        this.transactionId = transactionId;
        this.amount = amount;
    }

    void displayBasicDetails() {
        System.out.println("Transaction ID: " + transactionId);
        System.out.println("Amount: Rs. " + amount);
    }

    abstract void processPayment();
    abstract void displayPaymentDetails();
}

class CreditCardPayment extends Payment {
    CreditCardPayment(String transactionId, double amount) {
        super(transactionId, amount);
    }

    void processPayment() {
        System.out.println("Payment processed using Credit Card.");
    }

    void displayPaymentDetails() {
        System.out.println("Credit Card Payment Details displayed.");
    }
}

class UPIPayment extends Payment {
    UPIPayment(String transactionId, double amount) {
        super(transactionId, amount);
    }

    void processPayment() {
        System.out.println("Payment processed using UPI.");
    }

    void displayPaymentDetails() {
        System.out.println("UPI Payment Details displayed.");
    }
}

public class Main {
    public static void main(String[] args) {
        CreditCardPayment cc = new CreditCardPayment("TXN101", 2500.0);
        System.out.println("CREDIT CARD PAYMENT");
        cc.displayBasicDetails();
        cc.processPayment();
        cc.displayPaymentDetails();

        UPIPayment upi = new UPIPayment("TXN102", 1500.0);
        System.out.println("UPI PAYMENT");
        upi.displayBasicDetails();
        upi.processPayment();
        upi.displayPaymentDetails();
    }
}
