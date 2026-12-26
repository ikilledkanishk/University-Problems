/*Problem Statement: 

A company maintains employee information such as employee ID, name, and 
salary. A manager is also an employee but has additional information such as 
team size and department managed.
Design a Java program using single inheritance:
• Employee should contain common employee information.
• Manager should inherit from Employee.
• Manager should contain additional manager-specific information.
• Display all information using appropriate methods.
Test Case:
----- Manager Details -----
Employee ID : 101
Name : Rahul
Salary : 75000.0
Team Size : 8
Department : Software Development*/


//Source Code:

class Employee {
    int employeeId;
    String name;
    double salary;

    Employee(int employeeId, String name, double salary) {
        this.employeeId = employeeId;
        this.name = name;
        this.salary = salary;
    }

    void displayEmployeeDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
}

class Manager extends Employee {
    int teamSize;
    String department;

    Manager(int employeeId, String name, double salary, int teamSize, String department) {
        super(employeeId, name, salary);
        this.teamSize = teamSize;
        this.department = department;
    }

    void displayManagerDetails() {
        System.out.println("Manager Details");
        displayEmployeeDetails();
        System.out.println("Team Size: " + teamSize);
        System.out.println("Department: " + department);
    }
}

public class Main {
    public static void main(String[] args) {
        Manager m = new Manager(101, "Rahul", 75000.0, 8, "Software Development");
        m.displayManagerDetails();
    }
}
