/*Problem Statement:

An e-commerce website sells different categories of products.
Every product contains:
• Product ID 
• Product name 
• Price 
An Electronics product contains:
• Warranty 
• Brand 
A Clothing product contains:
• Size 
• Fabric 
A Book contains:
• Author 
• Publisher
Create objects of all three child classes and display their details.
===== ELECTRONICS =====
Product ID: 101
Product Name: Laptop
Price: ₹55000.0
Warranty: 2 Years
Brand: Dell
===== CLOTHING =====
Product ID: 102
Product Name: T-Shirt
Price: ₹999.0
Size: L
Fabric: Cotton
===== BOOK =====
Product ID: 103
Product Name: Java Programming
Price: ₹650.0
Author: Herbert Schildt
Publisher: McGraw Hill*/

//Source Code:

class Product {
    int productId;
    String productName;
    double price;

    Product(int productId, String productName, double price) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
    }

    void displayProductDetails() {
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + productName);
        System.out.println("Price: \u20B9" + price);
    }
}

class Electronics extends Product {
    String warranty;
    String brand;

    Electronics(int productId, String productName, double price, String warranty, String brand) {
        super(productId, productName, price);
        this.warranty = warranty;
        this.brand = brand;
    }

    void displayElectronicsDetails() {
        System.out.println("===== ELECTRONICS =====");
        displayProductDetails();
        System.out.println("Warranty: " + warranty);
        System.out.println("Brand: " + brand);
    }
}

class Clothing extends Product {
    String size;
    String fabric;

    Clothing(int productId, String productName, double price, String size, String fabric) {
        super(productId, productName, price);
        this.size = size;
        this.fabric = fabric;
    }

    void displayClothingDetails() {
        System.out.println("===== CLOTHING =====");
        displayProductDetails();
        System.out.println("Size: " + size);
        System.out.println("Fabric: " + fabric);
    }
}

class Book extends Product {
    String author;
    String publisher;

    Book(int productId, String productName, double price, String author, String publisher) {
        super(productId, productName, price);
        this.author = author;
        this.publisher = publisher;
    }

    void displayBookDetails() {
        System.out.println("===== BOOK =====");
        displayProductDetails();
        System.out.println("Author: " + author);
        System.out.println("Publisher: " + publisher);
    }
}

public class Main {
    public static void main(String[] args) {
        Electronics e = new Electronics(101, "Laptop", 55000.0, "2 Years", "Dell");
        Clothing c = new Clothing(102, "T-Shirt", 999.0, "L", "Cotton");
        Book b = new Book(103, "Java Programming", 650.0, "Herbert Schildt", "McGraw Hill");

        e.displayElectronicsDetails();
        c.displayClothingDetails();
        b.displayBookDetails();
    }
}
