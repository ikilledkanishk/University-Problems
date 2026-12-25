/*Problem Statement:

Write a Java program that demonstrates constructor overloading by 
creating a class named Student with the following requirements:
The class should have two constructors:
1. A constructor that accepts name and age.
2. A constructor that accepts name, age, and grade.
Implement a method called displayInfo() that prints the student’s 
information .
Test Case 1
Input:
Rohit 
27 
Output:
Name: Rohit
Age: 27
Test Case 2
Input:
Amit
30
A
Output:
Name: Amit
Age: 30 Grade: A*/

//Source Code:

class Student {
    String name;
    int age;
    String grade;

    Student(String name, int age) {
        this.name = name;
        this.age = age;
        this.grade = null;
    }

    Student(String name, int age, String grade) {
        this.name = name;
        this.age = age;
        this.grade = grade;
    }

    void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        if (grade != null) {
            System.out.println("Grade: " + grade);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student("Rohit", 27);
        s1.displayInfo();

        Student s2 = new Student("Amit", 30, "A");
        s2.displayInfo();
    }
}
