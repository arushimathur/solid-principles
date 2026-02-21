package com.solid;

import com.solid.srp.Employee;
import com.solid.srp.EmployeeReportPrinter;
import com.solid.ocp.Shape;
import com.solid.ocp.Rectangle;
import com.solid.ocp.Circle;
import com.solid.ocp.Triangle;
import com.solid.ocp.AreaCalculator;
import com.solid.isp.OfficeWorker;
import com.solid.isp.RobotWorker;
import com.solid.dip.EmailService;
import com.solid.dip.SMSService;
import com.solid.dip.Notification;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== SOLID Principles Demonstration ===\n");

        // SRP Demonstration
        System.out.println("1. Single Responsibility Principle (SRP):");
        System.out.println("   Employee class handles data, EmployeeReportPrinter handles printing");
        Employee employee = new Employee("John Doe", 50000);
        EmployeeReportPrinter printer = new EmployeeReportPrinter();
        printer.printReport(employee);
        System.out.println();

        // OCP Demonstration
        System.out.println("2. Open-Closed Principle (OCP):");
        System.out.println("   New shapes can be added without modifying existing code");
        Shape[] shapes = {
            new Rectangle(5, 10),
            new Circle(7),
            new Triangle(6, 8)
        };
        double totalArea = AreaCalculator.calculateTotalArea(shapes);
        System.out.println("Total area of shapes: " + totalArea);
        System.out.println();

        // LSP Demonstration
        System.out.println("3. Liskov Substitution Principle (LSP):");
        System.out.println("   Rectangle and Square are separate implementations of Shape");
        com.solid.lsp.Shape rect = new com.solid.lsp.Rectangle(4, 5);
        com.solid.lsp.Shape square = new com.solid.lsp.Square(4);
        System.out.println("Rectangle area: " + rect.getArea());
        System.out.println("Square area: " + square.getArea());
        System.out.println();

        // ISP Demonstration
        System.out.println("4. Interface Segregation Principle (ISP):");
        System.out.println("   RobotWorker only implements Workable, not Eatable or Sleepable");
        OfficeWorker officeWorker = new OfficeWorker();
        RobotWorker robotWorker = new RobotWorker();

        System.out.println("Office Worker:");
        officeWorker.work();
        officeWorker.eat();
        officeWorker.sleep();

        System.out.println("Robot Worker (only works):");
        robotWorker.work();
        System.out.println();

        // DIP Demonstration
        System.out.println("5. Dependency Inversion Principle (DIP):");
        System.out.println("   Notification depends on MessageService abstraction, not concrete classes");
        Notification emailNotification = new Notification(new EmailService());
        Notification smsNotification = new Notification(new SMSService());

        emailNotification.notify("Hello via Email");
        smsNotification.notify("Hello via SMS");
        System.out.println();

        System.out.println("=== All SOLID principles demonstrated successfully! ===");
    }
}