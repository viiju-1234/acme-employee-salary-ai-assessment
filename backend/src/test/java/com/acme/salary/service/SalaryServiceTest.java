package com.acme.salary.service;

import com.acme.salary.dto.SalaryRequest;
import com.acme.salary.entity.Employee;
import com.acme.salary.repository.EmployeeRepository;
import com.acme.salary.repository.SalaryRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SalaryServiceTest {
    @Mock
    EmployeeRepository er;
    @Mock
    SalaryRepository sr;
    @InjectMocks
    SalaryService s;

    @Test
    void save() {
        Employee e = new Employee();
        e.setId(1L);
        e.setEmployeeCode("EMP1");
        e.setFullName("Alice");
        e.setEmail("a@x");
        e.setDepartment("Engineering");
        e.setCountry("India");
        e.setJobTitle("Engineer");
        e.setCreatedAt(LocalDateTime.now());

        when(er.findById(1L)).thenReturn(Optional.of(e));
        when(sr.findByEmployeeId(1L)).thenReturn(Optional.empty());
        when(sr.save(any())).thenAnswer(i -> i.getArgument(0));

        var r = s.upsert(new SalaryRequest(1L, new BigDecimal("100"), "inr", LocalDate.now()));
        assertEquals("INR", r.currency());
        verify(sr).save(any());
    }

    @Test
    void missing() {
        when(er.findById(9L)).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> s.upsert(new SalaryRequest(9L, BigDecimal.ONE, "INR", LocalDate.now())));
    }
}
