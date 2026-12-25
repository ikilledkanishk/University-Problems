/*Problem Statement:
Write a Java program to create a class named Student with the following attributes:
• name • age • grade
Tasks:
1. Create a constructor to initialize these attributes.
2. Implement a method called displayInfo() that displays the 
student’s information .
Test Case 1
Input:
Rohit 
28 
A 
Output:
Student Name: Rohit
Age: 28
Grade: A
Test Case 2
Input:
Anita 
22 
B+ 
Output:
Student Name: Anita
Age: 22
Grade: B+*/

//Source Code: 

import java.util.Scanner;

class Student {
    String name;
    int age;
    String grade;

    Student(String name, int age, String grade) {
        this.name = name;
        this.age = age;
        this.grade = grade;
    }

    void displayInfo() {
        System.out.println("Student Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Grade: " + grade);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String name = sc.nextLine();
        int age = sc.nextInt();
        sc.nextLine();
        String grade = sc.nextLine();

        Student s = new Student(name, age, grade);
        s.displayInfo();

        sc.close();
    }
}
