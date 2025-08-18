package dev.danielmesquita.employeemanager.service;

import dev.danielmesquita.employeemanager.dto.EmployeeDTO;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class EmployeePrinter {
  private final EmployeeService employeeService;

  public EmployeePrinter(EmployeeService employeeService) {
    this.employeeService = employeeService;
  }

  public void printAllEmployees(List<EmployeeDTO> employees) {
    employees.forEach(emp ->
            System.out.println(
                    " - " + emp.getName()
                            + " (Salary: " + employeeService.formatSalary(emp.getSalary())
                            + ", Birth Date: " + emp.getBirthDate()
                            + ", Title: " + emp.getTitle() + ")"
            )
    );
  }

  public void printEmployeesByTitle(Map<String, List<EmployeeDTO>> grouped) {
    grouped.forEach((title, list) -> {
      System.out.println("Title: " + title);
      printAllEmployees(list);
    });
  }

  public void printTotalSalary(List<EmployeeDTO> employees) {
    System.out.println("Total salary of all employees: "
            + employeeService.getTotalSalary(employees));
  }

  public void printEmployeesInMinimumWage(List<EmployeeDTO> employees, BigDecimal minimumWage) {
    System.out.println("Employees' salaries in terms of minimum wage:");
    employees.forEach(emp -> {
      BigDecimal salaryInMin = emp.getSalary().divide(minimumWage, 2, RoundingMode.HALF_UP);
      System.out.println(
              " - " + emp.getName()
                      + ": " + employeeService.formatSalary(emp.getSalary())
                      + " (" + salaryInMin + " minimum wages)"
      );
    });
  }
}
