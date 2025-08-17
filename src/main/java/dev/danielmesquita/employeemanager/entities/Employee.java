package dev.danielmesquita.employeemanager.entities;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

@Entity
@Table(name = "tb_employees")
public class Employee extends Person {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private BigDecimal salary;
  private String title;

  public Employee(Long id, String name, LocalDate birthDate, BigDecimal salary, String title) {
    super(name, birthDate);
    this.id = id;
    this.salary = salary;
    this.title = title;
  }

  public Employee() {
    super();
  }

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public BigDecimal getSalary() {
    return salary;
  }

  public void setSalary(BigDecimal salary) {
    this.salary = salary;
  }

  public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title = title;
  }
}
