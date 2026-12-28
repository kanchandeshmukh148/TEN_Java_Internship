package com.example;

public class Main {

    public static void main(String[] args) {

        Employee emp1 =
            new FullTimeEmployee(101, "Kanchan", 40000);

        Employee emp2 =
            new PartTimeEmployee(102, "Rahul", 80, 200);

        Employee[] employees = {emp1, emp2};

        System.out.println("EMPLOYEE PAYROLL SYSTEM");

        for (Employee emp : employees) {

            System.out.println("Employee ID: " + emp.getEmployeeId());
            System.out.println("Name: " + emp.getName());
            System.out.println("Salary: Rs. " + emp.calculateSalary());
        }
    }
}