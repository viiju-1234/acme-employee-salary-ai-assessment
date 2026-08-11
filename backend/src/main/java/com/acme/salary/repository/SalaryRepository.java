package com.acme.salary.repository;
import com.acme.salary.entity.Salary; import org.springframework.data.jpa.repository.*; import java.math.*; import java.util.*;
public interface SalaryRepository extends JpaRepository<Salary,Long>{ Optional<Salary> findByEmployeeId(Long id); @Query("select coalesce(sum(s.amount),0) from Salary s") BigDecimal totalPayroll(); @Query("select coalesce(avg(s.amount),0) from Salary s") BigDecimal averageSalary(); @Query("select count(s) from Salary s") long salaryCount(); }
