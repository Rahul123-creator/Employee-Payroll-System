package com.payroll.main;

import com.payroll.dao.EmployeeDAO;
import com.payroll.dao.EmployeeDAOImpl;
import com.payroll.model.Employee;

import java.util.List;
import java.util.Scanner;

public class PayrollMain {

    private static final EmployeeDAO dao = new EmployeeDAOImpl();
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("===== EMPLOYEE PAYROLL MANAGEMENT SYSTEM =====");

        while (true) {
            printMenu();
            System.out.print("Enter choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1 -> addEmployee();
                case 2 -> updateEmployee();
                case 3 -> deleteEmployee();
                case 4 -> viewAllEmployees();
                case 5 -> viewEmployeeById();
                case 6 -> calculateSalary();
                case 7 -> {
                    System.out.println("Thank you! Exiting...");
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n1. Add Employee");
        System.out.println("2. Update Employee");
        System.out.println("3. Delete Employee");
        System.out.println("4. View All Employees");
        System.out.println("5. View Employee By ID");
        System.out.println("6. Calculate Net Salary");
        System.out.println("7. Exit");
    }

    private static void addEmployee() {
        System.out.println("\n--- Add Employee ---");

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Position: ");
        String position = sc.nextLine();

        System.out.print("Basic Salary: ");
        double basic = Double.parseDouble(sc.nextLine());

        System.out.print("Allowances: ");
        double allowances = Double.parseDouble(sc.nextLine());

        System.out.print("Deductions: ");
        double deductions = Double.parseDouble(sc.nextLine());

        Employee emp = new Employee(name, position, basic, allowances, deductions);

        if (dao.addEmployee(emp)) {
            System.out.println("Employee added successfully! ID = " + emp.getId());
        } else {
            System.out.println("Failed to add employee.");
        }
    }

    private static void updateEmployee() {
        System.out.print("Enter employee ID to update: ");
        int id = Integer.parseInt(sc.nextLine());

        Employee emp = dao.getEmployeeById(id);
        if (emp == null) {
            System.out.println("Employee not found.");
            return;
        }

        System.out.println("Leave field blank to keep old value.");

        System.out.print("Name (" + emp.getName() + "): ");
        String name = sc.nextLine();
        if (!name.isEmpty()) emp.setName(name);

        System.out.print("Position (" + emp.getPosition() + "): ");
        String position = sc.nextLine();
        if (!position.isEmpty()) emp.setPosition(position);

        System.out.print("Basic Salary (" + emp.getBasicSalary() + "): ");
        String basicSalaryStr = sc.nextLine();
        if (!basicSalaryStr.isEmpty()) emp.setBasicSalary(Double.parseDouble(basicSalaryStr));

        System.out.print("Allowances (" + emp.getAllowances() + "): ");
        String allowanceStr = sc.nextLine();
        if (!allowanceStr.isEmpty()) emp.setAllowances(Double.parseDouble(allowanceStr));

        System.out.print("Deductions (" + emp.getDeductions() + "): ");
        String deductionStr = sc.nextLine();
        if (!deductionStr.isEmpty()) emp.setDeductions(Double.parseDouble(deductionStr));

        if (dao.updateEmployee(emp)) {
            System.out.println("Updated successfully!");
        } else {
            System.out.println("Update failed!");
        }
    }

    private static void deleteEmployee() {
        System.out.print("Enter employee ID to delete: ");
        int id = Integer.parseInt(sc.nextLine());

        if (dao.deleteEmployee(id)) {
            System.out.println("Deleted successfully!");
        } else {
            System.out.println("Deletion failed or employee not found.");
        }
    }

    private static void viewAllEmployees() {
        List<Employee> employees = dao.getAllEmployees();
        if (employees.isEmpty()) {
            System.out.println("No employees available.");
        } else {
            employees.forEach(System.out::println);
        }
    }

    private static void viewEmployeeById() {
        System.out.print("Enter employee ID: ");
        int id = Integer.parseInt(sc.nextLine());

        Employee emp = dao.getEmployeeById(id);
        if (emp == null) {
            System.out.println("Employee not found.");
        } else {
            System.out.println(emp);
        }
    }

    private static void calculateSalary() {
        System.out.print("Enter employee ID: ");
        int id = Integer.parseInt(sc.nextLine());

        double netSalary = dao.calculateNetSalary(id);
        if (netSalary == 0) {
            System.out.println("Employee not found.");
        } else {
            System.out.println("Net Salary = " + netSalary);
        }
    }
}
