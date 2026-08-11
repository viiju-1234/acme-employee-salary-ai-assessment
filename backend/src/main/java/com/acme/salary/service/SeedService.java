package com.acme.salary.service;
import com.acme.salary.entity.*;
import com.acme.salary.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class SeedService {
    private final EmployeeRepository er;
    private final SalaryRepository sr;
    private final List<String> deps = List.of("Engineering", "Finance", "HR", "Sales", "Product", "Operations");
    private final List<String> countries = List.of("India", "USA", "UK", "Germany", "Singapore", "Australia");

    public SeedService(EmployeeRepository er, SalaryRepository sr) {
        this.er = er;
        this.sr = sr;
    }

    @Transactional
    public int seed(int requested) {
        int n = Math.min(Math.max(requested, 1), 10000);
        int created = 0;
        Set<String> emails = new HashSet<>();
        er.findAll().forEach(e -> emails.add(e.getEmail()));
        for (int i = 1; i <= n; i++) {
            String email = "employee" + i + "@acme.example";
            if (emails.contains(email)) {
                continue;
            }
            Employee e = new Employee();
            e.setEmployeeCode(String.format("EMP%05d", i));
            e.setFullName("Employee " + i);
            e.setEmail(email);
            e.setDepartment(deps.get(i % deps.size()));
            e.setCountry(countries.get(i % countries.size()));
            e.setJobTitle(i % 5 == 0 ? "Senior Software Engineer" : "Software Engineer");
            e.setCreatedAt(LocalDateTime.now());
            e = er.save(e);

            Salary salary = new Salary();
            salary.setEmployee(e);
            salary.setAmount(BigDecimal.valueOf(35000 + (i % 25) * 5000L));
            salary.setCurrency("INR");
            salary.setEffectiveDate(LocalDate.now());
            salary.setUpdatedAt(LocalDateTime.now());
            sr.save(salary);
            created++;
        }
        return created;
    }
}
