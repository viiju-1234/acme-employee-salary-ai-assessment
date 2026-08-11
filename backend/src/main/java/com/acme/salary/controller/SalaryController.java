package com.acme.salary.controller;

import com.acme.salary.dto.EmployeeResponse;
import com.acme.salary.dto.SalaryRequest;
import com.acme.salary.dto.SalaryResponse;
import com.acme.salary.dto.SalarySummaryResponse;
import com.acme.salary.service.SalaryService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:4200")
public class SalaryController {
    private final SalaryService s;

    public SalaryController(SalaryService s) {
        this.s = s;
    }

    @GetMapping("/employees")
    Page<EmployeeResponse> employees(@RequestParam(defaultValue = "") String search,
                                     @RequestParam(defaultValue = "0") int page,
                                     @RequestParam(defaultValue = "20") int size) {
        return s.employees(search, page, size);
    }

    @GetMapping("/employees/{id}/salary")
    SalaryResponse get(@PathVariable Long id) {
        return s.get(id);
    }

    @PutMapping("/salaries")
    SalaryResponse save(@Valid @RequestBody SalaryRequest q) {
        return s.upsert(q);
    }

    @GetMapping("/salary-summary")
    SalarySummaryResponse summary() {
        return s.summary();
    }
}
