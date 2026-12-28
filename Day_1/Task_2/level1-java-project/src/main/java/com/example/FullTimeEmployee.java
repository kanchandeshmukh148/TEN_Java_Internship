package com.example;

public class FullTimeEmployee extends Employee {
	
	private double monthlySalary;

    public FullTimeEmployee(int id, String name, double salary) {
        super(id, name);
        this.monthlySalary = salary;
    }

    @Override
    public double calculateSalary() {
        return monthlySalary;
    }

}
