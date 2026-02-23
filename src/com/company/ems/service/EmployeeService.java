package com.company.ems.service;

import com.company.ems.model.Employee;
import java.util.List;

public interface EmployeeService {
    void addEmployee(Employee emp);
    List<Employee> getAllEmployees();
    void updateEmployee(Employee emp);
    void deleteEmployee(int id);
//    boolean addEmployee(Employee emp);
}