package com.company.ems.repository;

import com.company.ems.model.Employee;
import java.util.List;

public interface EmployeeRepository {
    void addEmployee(Employee emp);
    List<Employee> getAllEmployees();
    void updateEmployee(Employee emp);
    void deleteEmployee(int id);
    Employee getEmployeeById(int id);
}