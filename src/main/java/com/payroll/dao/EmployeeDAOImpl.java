package com.payroll.dao;

import com.payroll.db.DBConnection;
import com.payroll.model.Employee;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAOImpl implements EmployeeDAO {

    @Override
    public boolean addEmployee(Employee employee) {
        String sql = "INSERT INTO employees (name, position, basic_salary, allowances, deductions) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

                 ps.setString(1, employee.getName());
                 ps.setString(2, employee.getPosition());
                 ps.setDouble(3, employee.getBasicSalary());
                 ps.setDouble(4, employee.getAllowances());
                 ps.setDouble(5, employee.getDeductions());

                 int rows = ps.executeUpdate();
                 if (rows == 0) return false;

            ResultSet rs = ps.getGeneratedKeys();
            if(rs.next()) employee.setId(rs.getInt(1));

            return true;
        } catch (SQLException e) {
                 System.out.println("Error adding employee: " + e.getMessage());
                 return false;
        }
    }

    @Override
    public boolean updateEmployee(Employee employee) {
        String sql = "UPDATE employees SET name=?, position=?, basic_salary=?, allowances=?, deductions=? WHERE id=?";

        try(Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, employee.getName());
            ps.setString(2, employee.getPosition());
            ps.setDouble(3, employee.getBasicSalary());
            ps.setDouble(4, employee.getAllowances());
            ps.setDouble(5, employee.getDeductions());
            ps.setInt(6, employee.getId());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error updating employee: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean deleteEmployee(int id) {
        String sql = "DELETE FROM employees WHERE id=?";

        try(Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error deleting employee: " + e.getMessage());
            return false;
        }
    }

    @Override
    public Employee getEmployeeById(int id) {
        String sql = "SELECT * FROM employees WHERE id=?";

        try(Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if(rs.next()) return extractEmployee(rs);
        } catch (SQLException e) {
            System.out.println("Error fetching employee: " + e.getMessage());
        }
        return null;
    }

    @Override
    public List<Employee> getAllEmployees() {
        String sql = "SELECT * FROM employees";
        List<Employee> list = new ArrayList<>();

        try(Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(extractEmployee(rs));
            }
        } catch (SQLException e) {
            System.out.println("Error fetching employees: " + e.getMessage());
        }
        return list;
    }

    @Override
    public double calculateNetSalary(int id) {
        Employee emp = getEmployeeById(id);
        if(emp == null) {
            System.out.println("Employee not found.");
            return 0.0;
        }
        return emp.getBasicSalary() + emp.getAllowances() - emp.getDeductions();
    }

    private Employee extractEmployee(ResultSet rs) throws SQLException {
        return  new Employee(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("position"),
                rs.getDouble("basic_salary"),
                rs.getDouble("allowances"),
                rs.getDouble("deductions")
        );
    }
}
