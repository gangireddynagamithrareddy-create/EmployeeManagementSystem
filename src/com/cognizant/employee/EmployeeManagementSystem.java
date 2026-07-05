package com.cognizant.employee;

public class EmployeeManagementSystem {

    public static void main(String[] args) {

        Employee emp1 = new Employee(101, "John", "Manager", 75000);
        Employee emp2 = new Employee(102, "Alice", "Developer", 60000);
        Employee emp3 = new Employee(103, "Bob", "Tester", 50000);

        System.out.println("Employee Details:");
        System.out.println("------------------------------");

        System.out.println("ID: " + emp1.employeeId);
        System.out.println("Name: " + emp1.name);
        System.out.println("Position: " + emp1.position);
        System.out.println("Salary: " + emp1.salary);

        System.out.println();

        System.out.println("ID: " + emp2.employeeId);
        System.out.println("Name: " + emp2.name);
        System.out.println("Position: " + emp2.position);
        System.out.println("Salary: " + emp2.salary);

        System.out.println();

        System.out.println("ID: " + emp3.employeeId);
        System.out.println("Name: " + emp3.name);
        System.out.println("Position: " + emp3.position);
        System.out.println("Salary: " + emp3.salary);
    }
}