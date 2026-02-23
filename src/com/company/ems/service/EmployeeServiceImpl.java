package com.company.ems.service;

import com.company.ems.config.DatabaseConnection;
import com.company.ems.exception.EmployeeNotFoundException;
import com.company.ems.model.Employee;
import com.company.ems.repository.EmployeeRepository;
import com.company.ems.repository.EmployeeRepositoryImpl;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class EmployeeServiceImpl implements EmployeeService {

    private EmployeeRepository repo = new EmployeeRepositoryImpl();

    @Override
    public void addEmployee(Employee emp) {
        repo.addEmployee(emp);
        System.out.println("employee added successfully...");
    }

    @Override
    public List<Employee> getAllEmployees() {

        List<Employee> list = new ArrayList<>();
        String sql = "SELECT * FROM employees";

        try (Connection con = DatabaseConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Employee(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("department"),
                        rs.getDouble("salary")));
            }

        } catch (SQLException e) {
            System.out.println("⚠ Unable to fetch employees. Please check database.");
        }

        return list;
    }

    @Override
    public void updateEmployee(Employee emp) {
        if (repo.getEmployeeById(emp.getId()) == null) {
            System.out.println("Employee not found!");
            return;
        }
        repo.updateEmployee(emp);
    }

    @Override
    public void deleteEmployee(int id) {
        if (repo.getEmployeeById(id) == null) {
            System.out.println("Employee not found!");
            return;
        }
        repo.deleteEmployee(id);
    }
}