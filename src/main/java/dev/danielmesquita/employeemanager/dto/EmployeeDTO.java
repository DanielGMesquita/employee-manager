package dev.danielmesquita.employeemanager.dto;

import dev.danielmesquita.employeemanager.entities.Employee;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class EmployeeDTO {
    private String name;
    private BigDecimal salary;
    private String birthDate;
    private String title;

  public EmployeeDTO(Employee e) {
    this.name = e.getName();
    this.salary = e.getSalary();
    this.birthDate = formatDate(e.getBirthDate());
    this.title = e.getTitle();
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public BigDecimal getSalary() {
    return salary;
  }

  public void setSalary(BigDecimal salary) {
    this.salary = salary;
  }

  public String getBirthDate() {
    return birthDate;
  }

  public void setBirthDate(String birthDate) {
    this.birthDate = birthDate;
  }

  public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  private String formatDate(LocalDate date) {
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    return date.format(formatter);
  }

  public String toString() {
    return "Employee{" +
            "name='" + name + '\'' +
            ", formattedSalary='" + salary + '\'' +
            ", formattedBirthDate='" + birthDate + '\'' +
            ", title='" + title + '\'' +
            '}';
  }

}
