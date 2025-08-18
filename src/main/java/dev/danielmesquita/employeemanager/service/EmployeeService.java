package dev.danielmesquita.employeemanager.service;

import dev.danielmesquita.employeemanager.dto.EmployeeDTO;
import dev.danielmesquita.employeemanager.entities.Employee;
import dev.danielmesquita.employeemanager.repository.EmployeeRepository;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {
  @Autowired private EmployeeRepository employeeRepository;

  public List<EmployeeDTO> getAllEmployees() {
    List<Employee> entities = employeeRepository.findAll();
    return entities.stream().map(EmployeeDTO::new).toList();
  }

  public String getTotalSalary(List<EmployeeDTO> employees) {
    BigDecimal totalSalary =
        employees.stream().map(EmployeeDTO::getSalary).reduce(BigDecimal.ZERO, BigDecimal::add);
    return formatSalary(totalSalary);
  }

  public String formatSalary(BigDecimal salary) {
    NumberFormat nf = NumberFormat.getInstance(new Locale("pt", "BR"));
    nf.setMinimumFractionDigits(2);
    nf.setMaximumFractionDigits(2);
    return nf.format(salary);
  }

  public void removeEmployeeByName(List<EmployeeDTO> employees, String name) {
    employees.removeIf(emp -> emp.getName().equals(name));
  }

  public void increaseAllSalaries(List<EmployeeDTO> employees, BigDecimal percentage) {
    employees.forEach(
        emp -> emp.setSalary(emp.getSalary().multiply(BigDecimal.ONE.add(percentage))));
  }

  public Map<String, List<EmployeeDTO>> groupByTitle(List<EmployeeDTO> employees) {
    return employees.stream().collect(Collectors.groupingBy(EmployeeDTO::getTitle));
  }

  public List<EmployeeDTO> sortByName(List<EmployeeDTO> employees) {
    return employees.stream()
        .sorted(Comparator.comparing(EmployeeDTO::getName, String.CASE_INSENSITIVE_ORDER))
        .toList();
  }
}
