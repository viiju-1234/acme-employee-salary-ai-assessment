package com.acme.salary.dto;
 import java.math.*; 
 import java.time.*;
  public record SalaryResponse(Long employeeId,String employeeCode,String fullName,String email,String department,String country,String jobTitle,BigDecimal amount,String currency,LocalDate effectiveDate){
    
  }
