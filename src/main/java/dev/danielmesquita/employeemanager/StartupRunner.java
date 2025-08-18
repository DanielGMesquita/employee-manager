package dev.danielmesquita.employeemanager;

import dev.danielmesquita.employeemanager.dto.EmployeeDTO;
import dev.danielmesquita.employeemanager.service.EmployeeService;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class StartupRunner implements CommandLineRunner {
  @Autowired private EmployeeService employeeService;

  @Override
  public void run(String... args) throws Exception {
    System.out.println("Application started successfully!");
    List<EmployeeDTO> employees = new ArrayList<>(employeeService.getAllEmployees());

    String employeeToFind = "João";
    EmployeeDTO employeeToRemove =
        employees.stream()
            .filter(employee -> employee.getName().equals(employeeToFind))
            .findFirst()
            .orElse(null);

    // Remove the employee with the specified name
    System.out.println("Removing employee with name: " + employeeToFind);
    employees.remove(employeeToRemove);

    if (employeeToRemove != null) {
      System.out.println("Removed employee: " + employeeToRemove.getName());
    } else {
      System.out.println("No employee found with the name: " + employeeToFind);
    }

    // Print all employees
    System.out.println("Current employees:");
    employees.forEach(
        employeeDTO ->
            System.out.println(
                "Employee: "
                    + employeeDTO.getName()
                    + ", Salary: "
                    + employeeService.formatSalary(employeeDTO.getSalary())
                    + ", Birth Date: "
                    + employeeDTO.getBirthDate()
                    + ", Title: "
                    + employeeDTO.getTitle()));

    // Increase employee salaries by 10% and print
    System.out.println("Increasing employee salaries by 10%...");
    employees.forEach(
        employee -> {
          employee.setSalary(employee.getSalary().multiply(new BigDecimal("1.10")));
        });
    employees.forEach(
        employee ->
            System.out.println(
                " - "
                    + employee.getName()
                    + " (New Salary: "
                    + employeeService.formatSalary(employee.getSalary())
                    + ")"));

    // Group employees by title
    System.out.println("Grouping employees by title...");
    Map<String, List<EmployeeDTO>> employeesByTitle =
        employees.stream().collect(Collectors.groupingBy(EmployeeDTO::getTitle));
    employeesByTitle.forEach(
        (title, empList) -> {
          System.out.println("Title: " + title);
          empList.forEach(
              emp -> {
                System.out.println(
                    " - "
                        + emp.getName()
                        + " (Salary: "
                        + employeeService.formatSalary(emp.getSalary())
                        + ")");
              });
        });

    // Find the employees with birthdate in month of October and December
    System.out.println("Employees with birth date in October and December:");
    List<EmployeeDTO> employeesWithBirthDateInOctoberAndDecember =
        employees.stream()
            .filter(
                employee -> {
                  String birthDate = employee.getBirthDate();
                  return birthDate != null
                      && (birthDate.contains("/10/") || birthDate.contains("/12/"));
                })
            .toList();
    if (employeesWithBirthDateInOctoberAndDecember.isEmpty()) {
      System.out.println("No employees found with birth date in October or December.");
    } else {
      employeesWithBirthDateInOctoberAndDecember.forEach(
          employee -> {
            System.out.println(
                " - " + employee.getName() + " (Birth Date: " + employee.getBirthDate() + ")");
          });
    }

    // Find the older employee
    System.out.println("Finding the oldest employee...");
    Optional<EmployeeDTO> oldestEmployee =
        employees.stream()
            .min(
                (e1, e2) -> {
                  String date1 = e1.getBirthDate();
                  String date2 = e2.getBirthDate();
                  return date1.compareTo(date2);
                });
    if (oldestEmployee.isPresent()) {
      System.out.println(
          "Oldest employee: "
              + oldestEmployee.get().getName()
              + " (Birth Date: "
              + oldestEmployee.get().getBirthDate()
              + ")");
    } else {
      System.out.println("No employees found.");
    }

    // Print ordered employees by name
    System.out.println("Employees ordered by name:");
    employees.sort((e1, e2) -> e1.getName().compareToIgnoreCase(e2.getName()));
    employees.forEach(
        employee -> {
          System.out.println(
              " - "
                  + employee.getName()
                  + " (Salary: "
                  + employeeService.formatSalary(employee.getSalary())
                  + ", Birth Date: "
                  + employee.getBirthDate()
                  + ", Title: "
                  + employee.getTitle()
                  + ")");
        });

    // Print total salary of all employees
    System.out.println(
        "Total salary of all employees: " + employeeService.getTotalSalary(employees));

    // Print how much minimum wage is worth in the current employee's salary
    BigDecimal minimumWage = new BigDecimal("1212.00");
    System.out.println("Minimum wage: " + employeeService.formatSalary(minimumWage));
    System.out.println("Employees' salaries in terms of minimum wage:");
    employees.forEach(
        employee -> {
          BigDecimal salary = employee.getSalary();
          BigDecimal salaryInMinimumWage = salary.divide(minimumWage, RoundingMode.HALF_UP);
          System.out.println(
              " - "
                  + employee.getName()
                  + ": "
                  + employeeService.formatSalary(salary)
                  + " ("
                  + salaryInMinimumWage.setScale(2, RoundingMode.HALF_UP)
                  + " minimum wages)");
        });
  }
}
