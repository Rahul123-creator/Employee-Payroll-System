package com.payroll.model;


public class Employee {
    private int id;
    private String name;
    private String position;
    private double basicSalary;
    private double allowances;
    private double deductions;

    public Employee() {}

    public Employee(int id, String name, String position, double basicSalary, double allowances, double deductions) {
        this.id = id;
        this.name = name;
        this.position = position;
        this.basicSalary = basicSalary;
        this.allowances = allowances;
        this.deductions = deductions;
    }

    public Employee(String name, String position, double basicSalary, double allowances, double deductions) {
        this.name = name;
        this.position = position;
        this.basicSalary = basicSalary;
        this.allowances = allowances;
        this.deductions = deductions;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getPosition() {
        return position;
    }
    public void setPosition(String position) {
        this.position = position;
    }
    public double getBasicSalary() {
        return basicSalary;
    }
    public  void setBasicSalary(double basicSalary) {
        this.basicSalary = basicSalary;
    }
    public double getAllowances() {
        return allowances;
    }
    public void setAllowances(double allowances) {
        this.allowances = allowances;
    }
    public double getDeductions() {
        return deductions;
    }
    public void setDeductions(double deductions) {
        this.deductions = deductions;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", position='" + position + '\'' +
                ", basicSalary=" + basicSalary +
                ", allowances=" + allowances +
                ", deductions=" + deductions +
                '}';
    }
}
