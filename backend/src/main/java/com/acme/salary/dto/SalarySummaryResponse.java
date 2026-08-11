package com.acme.salary.dto;
 import java.math.BigDecimal; 
 public record SalarySummaryResponse(long employeesWithSalary,BigDecimal totalPayroll,BigDecimal averageSalary){
    
 }
