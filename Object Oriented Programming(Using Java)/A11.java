/*Problem Statement:
A company wants to develop an Employee Record Management 
System. Every employee should have an automatically generated 
Employee ID.
Create a class Employee with the following data members:
• Employee Name 
• Department 
• Employee ID 
• Salary 
The Employee ID should start from 5001 and increase by 1 for 
every new employee.
Create two constructors:
1. A constructor that accepts:
o Employee Name 
o Department 
In this case, the salary should be set to 30000 by default.
2. A constructor that accepts:
o Employee Name 
o Department 
o Salary 
In this case, the given salary should be stored.*/

//Source Code:

class Employee {
    private static int nextId = 5001;

    String employeeName;
    String department;
    int employeeId;
    int salary;

    Employee(String employeeName, String department) {
        this.employeeName = employeeName;
        this.department = department;
        this.employeeId = nextId++;
        this.salary = 30000;
    }

    Employee(String employeeName, String department, int salary) {
        this.employeeName = employeeName;
        this.department = department;
        this.employeeId = nextId++;
        this.salary = salary;
    }

    void displayInfo() {
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Department: " + department);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Salary: " + salary);
    }
}

public class Main {
    public static void main(String[] args) {
        Employee e1 = new Employee("Rahul", "CSE");
        e1.displayInfo();

        Employee e2 = new Employee("Priya", "HR", 45000);
        e2.displayInfo();
    }
}
