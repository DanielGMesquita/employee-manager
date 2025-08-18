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

    // Remover funcionário
    System.out.println("Removing employee with name 'João'...");
    employeeService.removeEmployeeByName(employees, "João");
    System.out.println("Employee removed successfully!");

    // Exibir todos os funcionários
    System.out.println("All employees:");
    employeePrinter.printAllEmployees(employees);

    // Aumentar salários
    employeeService.increaseAllSalaries(employees, new BigDecimal("0.10"));

    // Ordenar por nome
    List<EmployeeDTO> sortedEmployees = employeeService.sortByName(employees);

    // Exibir
    System.out.println("Employees ordered by name:");
    employeePrinter.printAllEmployees(sortedEmployees);

    // Agrupar por título
    Map<String, List<EmployeeDTO>> grouped = employeeService.groupByTitle(employees);
    System.out.println("Employees grouped by title:");
    employeePrinter.printEmployeesByTitle(grouped);

    // Total de salários
    employeePrinter.printTotalSalary(employees);

    // Salários em termos de mínimo
    BigDecimal minimumWage = new BigDecimal("1212.00");
    employeePrinter.printEmployeesInMinimumWage(employees, minimumWage);
  }
}
