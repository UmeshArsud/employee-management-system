package com.company.ems;

import com.company.ems.model.Employee;
import com.company.ems.service.EmployeeService;
import com.company.ems.service.EmployeeServiceImpl;

import java.util.List;
import java.util.Scanner;

public class EmployeeManagementApp {

    public static void main(String[] args) {

        EmployeeService service = new EmployeeServiceImpl();
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.println("\n===== Employee Management System =====");
                System.out.println("1. Add Employee");
                System.out.println("2. View All Employees");
                System.out.println("3. Update Employee");
                System.out.println("4. Delete Employee");
                System.out.println("5. Exit");
                System.out.println("=====================================");
                System.out.print("Enter your choice: ");

                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1:
                        System.out.print("Name: ");
                        String name = sc.nextLine();

                        System.out.print("Department: ");
                        String dept = sc.nextLine();

                        System.out.print("Salary: ");
                        double sal = sc.nextDouble();

                        service.addEmployee(new Employee(name, dept, sal));
                        break;

                    case 2:
                        List<Employee> list = service.getAllEmployees();

                        if (list.isEmpty()) {
                            System.out.println("No employees found.");
                        } else {
                            System.out.println("\n====================================================");
                            System.out.printf("| %-4s | %-15s | %-12s | %-10s |\n",
                                    "ID", "Name", "Department", "Salary");
                            System.out.println("====================================================");

                            for (Employee e : list) {
                                System.out.printf("| %-4d | %-15s | %-12s | %-10.2f |\n",
                                        e.getId(),
                                        e.getName(),
                                        e.getDepartment(),
                                        e.getSalary());
                            }

                            System.out.println("====================================================");
                        }
                        break;

                    case 3:
                        System.out.print("Enter ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("New Name: ");
                        name = sc.nextLine();

                        System.out.print("New Department: ");
                        dept = sc.nextLine();

                        System.out.print("New Salary: ");
                        sal = sc.nextDouble();

                        service.updateEmployee(new Employee(id, name, dept, sal));
                        break;

                    case 4:
                        System.out.print("Enter ID to delete: ");
                        id = sc.nextInt();
                        service.deleteEmployee(id);
                        break;

                    case 5:
                        System.exit(0);

                    default:
                        System.out.println("Invalid choice");
                }

            } catch (Exception e) {
                System.out.println("Invalid input! Please try again.");
                sc.nextLine(); // clear buffer
            }
        }
    }
}