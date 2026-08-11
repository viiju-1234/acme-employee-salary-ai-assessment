package com.acme.salary.service;

import com.acme.salary.dto.EmployeeResponse;
import com.acme.salary.dto.SalaryRequest;
import com.acme.salary.dto.SalaryResponse;
import com.acme.salary.dto.SalarySummaryResponse;
import com.acme.salary.entity.Employee;
import com.acme.salary.entity.Salary;
import com.acme.salary.exception.NotFoundException;
import com.acme.salary.repository.EmployeeRepository;
import com.acme.salary.repository.SalaryRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class SalaryService {
    private final EmployeeRepository er;
    private final SalaryRepository sr;

    public SalaryService(EmployeeRepository er, SalaryRepository sr) {
        this.er = er;
        this.sr = sr;
    }

    @Transactional(readOnly = true)
    public Page<EmployeeResponse> employees(String search, int page, int size) {
        Pageable p = PageRequest.of(Math.max(page, 0), Math.min(Math.max(size, 1), 100), Sort.by("id").descending());
        Page<Employee> r = (search == null || search.isBlank())
                ? er.findAll(p)
                : er.findByFullNameContainingIgnoreCaseOrEmailContainingIgnoreCase(search.trim(), search.trim(), p);
        return r.map(e -> new EmployeeResponse(e.getId(), e.getEmployeeCode(), e.getFullName(), e.getEmail(), e.getDepartment(), e.getCountry(), e.getJobTitle()));
    }

    @Transactional
    public SalaryResponse upsert(SalaryRequest q) {
        Employee e = er.findById(q.employeeId()).orElseThrow(() -> new NotFoundException("Employee not found"));
        Salary s = sr.findByEmployeeId(e.getId()).orElseGet(Salary::new);
        s.setEmployee(e);
        s.setAmount(q.amount());
        s.setCurrency(q.currency().trim().toUpperCase());
        s.setEffectiveDate(q.effectiveDate());
        s.setUpdatedAt(LocalDateTime.now());
        return out(sr.save(s));
    }

    @Transactional(readOnly = true)
    public SalaryResponse get(Long id) {
        return sr.findByEmployeeId(id).map(this::out).orElseThrow(() -> new NotFoundException("Salary not found"));
    }

    @Transactional(readOnly = true)
    public SalarySummaryResponse summary() {
        return new SalarySummaryResponse(sr.salaryCount(), sr.totalPayroll(), sr.averageSalary());
    }

    SalaryResponse out(Salary s) {
        Employee e = s.getEmployee();
        return new SalaryResponse(e.getId(), e.getEmployeeCode(), e.getFullName(), e.getEmail(), e.getDepartment(), e.getCountry(), e.getJobTitle(), s.getAmount(), s.getCurrency(), s.getEffectiveDate());
    }
}
