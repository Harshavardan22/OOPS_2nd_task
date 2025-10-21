package com.oops.second;

import java.util.Scanner;

public class DriverMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("--- Employee Tax Calculation ---");
        System.out.print("Enter Employee ID: ");
        int empId = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Monthly Salary: ");
        double salary = sc.nextDouble();

        Employee emp = new Employee(empId, name, salary);
        emp.display();

        System.out.println("\n--- Product Tax Calculation ---");
        System.out.print("Enter Product ID: ");
        int pid = sc.nextInt();
        System.out.print("Enter Unit Price: ");
        double price = sc.nextDouble();
        System.out.print("Enter Quantity: ");
        int qty = sc.nextInt();

        Product prod = new Product(pid, price, qty);
        prod.display();
    }
}