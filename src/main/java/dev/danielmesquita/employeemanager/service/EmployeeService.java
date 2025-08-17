package dev.danielmesquita.employeemanager.service;

import dev.danielmesquita.employeemanager.dto.EmployeeDTO;
import dev.danielmesquita.employeemanager.entities.Employee;
import dev.danielmesquita.employeemanager.repository.EmployeeRepository;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {
  @Autowired private EmployeeRepository employeeRepository;

  public List<EmployeeDTO> getAllEmployees() {
    List<Employee> entities = employeeRepository.findAll();
    return entities.stream().map(EmployeeDTO::new).toList();
  }

  public String getTotalSalary() {
    List<EmployeeDTO> employees = getAllEmployees();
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
}
