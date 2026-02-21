package com.solid.srp;

public class EmployeeReportPrinter {

    public void printReport(Employee employee) {
        System.out.println("Employee Report:");
        System.out.println("Name: " + employee.getName());
        System.out.println("Salary: $" + employee.getSalary());
    }
}