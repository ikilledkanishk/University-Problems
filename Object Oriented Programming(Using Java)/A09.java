/*Problem Statement:

Write a Java program to demonstrate the use of ‘this’ keyword. 
Create a class named Rectangle with the following requirements:
• Attributes:
o length
o breadth
• Tasks:
1. Write a constructor to initialize these values using this
keyword.
2. Define a method called area () that returns the area of 
the rectangle.
Test Case 1
Input: 
7 3 
Expected Output:
21*/

//Source Code: 

import java.util.Scanner;

class Rectangle {
    int length;
    int breadth;

    Rectangle(int length, int breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    int area() {
        return length * breadth;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int length = sc.nextInt();
        int breadth = sc.nextInt();

        Rectangle r = new Rectangle(length, breadth);
        System.out.println(r.area());

        sc.close();
    }
}
