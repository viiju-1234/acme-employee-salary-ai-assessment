package com.acme.salary.dto;
 import jakarta.validation.constraints.*;
  import java.math.*; import java.time.*;
   public record SalaryRequest(@NotNull Long employeeId,@NotNull @DecimalMin("0") BigDecimal amount,@NotBlank String currency,@NotNull LocalDate effectiveDate){
    
   }
