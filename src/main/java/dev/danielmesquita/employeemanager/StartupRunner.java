package dev.danielmesquita.employeemanager;

import dev.danielmesquita.employeemanager.dto.EmployeeDTO;
import dev.danielmesquita.employeemanager.service.EmployeePrinter;
import dev.danielmesquita.employeemanager.service.EmployeeService;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class StartupRunner implements CommandLineRunner {
  @Autowired private EmployeeService employeeService;
  @Autowired private EmployeePrinter employeePrinter;

  @Override
  public void run(String... args) throws Exception {
    System.out.println("Application started successfully!");

    List<EmployeeDTO> employees = new ArrayList<>(employeeService.getAllEmployees());

    // Remove employee
    System.out.println("Removing employee with name 'João'...");
    employeeService.removeEmployeeByName(employees, "João");
    System.out.println("Employee removed successfully!");

    // Show all employees
    System.out.println("All employees:");
    employeePrinter.printAllEmployees(employees);

    // Raise salaries
    System.out.println("Increasing all salaries by 10%...");
    employeeService.increaseAllSalaries(employees, new BigDecimal("0.10"));

    // Order by name
    System.out.println("Sorting employees by name...");
    List<EmployeeDTO> sortedEmployees = employeeService.sortByName(employees);

    // Print sorted employees
    System.out.println("Employees ordered by name:");
    employeePrinter.printAllEmployees(sortedEmployees);

    // Group by title
    System.out.println("Grouping employees by title...");
    Map<String, List<EmployeeDTO>> grouped = employeeService.groupByTitle(employees);
    System.out.println("Employees grouped by title:");
    employeePrinter.printEmployeesByTitle(grouped);

    // Total salary
    System.out.println("Calculating total salary of all employees...");
    employeePrinter.printTotalSalary(employees);

    // Employees in terms of minimum wage
    System.out.println("Calculating employees' salaries in terms of minimum wage...");
    // Assuming the minimum wage is 1212.00 BRL
    // This value can be adjusted as needed
    BigDecimal minimumWage = new BigDecimal("1212.00");
    employeePrinter.printEmployeesInMinimumWage(employees, minimumWage);
  }
}
