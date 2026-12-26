/*Problem Statement:

Create a reusable Calculator class that can perform addition for different scenarios 
without requiring unique method names for each type of input.
Requirements
• Scenario 1: The user wants to add two integers (e.g., standard numbers).
• Scenario 2: The user wants to add three integers (e.g., calculating a total 
of three items).
• Scenario 3: The user wants to add two decimal numbers (e.g., calculating 
prices or measurements).
Test Case 1 (5 + 10): 15
Test Case 2 (1 + 2 + 3): 6
Test Case 3 (5.5 + 2.5): 8.0*/


//Source Code:

class Calculator {
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

    double add(double a, double b) {
        return a + b;
    }
}

public class Main {
    public static void main(String[] args) {
        Calculator calc = new Calculator();

        System.out.println(calc.add(5, 10));
        System.out.println(calc.add(1, 2, 3));
        System.out.println(calc.add(5.5, 2.5));
    }
}
