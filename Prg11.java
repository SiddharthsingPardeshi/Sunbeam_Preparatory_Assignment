import java.util.Scanner;

class Employee {
    String firstName;
    String lastName;
    double salary;

    // Initialize employee details
    void initialize(String fName, String lName, double sal) {
        firstName = fName;
        lastName = lName;
        salary = sal;
    }

    // Display employee details
    void display() {
        System.out.println("First Name: " + firstName);
        System.out.println("Last Name: " + lastName);
        System.out.println("Monthly Salary: " + salary);
    }

    // Modify salary
    void modifySalary(double newSalary) {
        salary = newSalary;
    }

    // Increase salary by 10%
    void increaseSalary() {
        salary = salary + (salary * 0.10);
    }

    // Calculate yearly salary
    double yearlySalary() {
        return salary * 12;
    }
}

 class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Employee e1 = new Employee();
        Employee e2 = new Employee();

        // Employee 1
        System.out.println("Enter Employee 1 details:");
        System.out.print("Enter First Name: ");
        String f1 = sc.nextLine();

        System.out.print("Enter Last Name: ");
        String l1 = sc.nextLine();

        System.out.print("Enter Monthly Salary: ");
        double s1 = sc.nextDouble();
        sc.nextLine();

        e1.initialize(f1, l1, s1);

        // Employee 2
        System.out.println("\nEnter Employee 2 details:");
        System.out.print("Enter First Name: ");
        String f2 = sc.nextLine();

        System.out.print("Enter Last Name: ");
        String l2 = sc.nextLine();

        System.out.print("Enter Monthly Salary: ");
        double s2 = sc.nextDouble();

        e2.initialize(f2, l2, s2);

        // Display yearly salary before increase
        System.out.println("\nYearly Salary Before 10% Increase:");
        System.out.println(e1.firstName + ": " + e1.yearlySalary());
        System.out.println(e2.firstName + ": " + e2.yearlySalary());

        // Increase salary by 10%
        e1.increaseSalary();
        e2.increaseSalary();

        // Display yearly salary after increase
        System.out.println("\nYearly Salary After 10% Increase:");
        System.out.println(e1.firstName + ": " + e1.yearlySalary());
        System.out.println(e2.firstName + ": " + e2.yearlySalary());

        sc.close();
    }
}