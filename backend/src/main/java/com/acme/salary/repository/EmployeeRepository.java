package com.acme.salary.repository;
import com.acme.salary.entity.Employee; import org.springframework.data.domain.*; import org.springframework.data.jpa.repository.JpaRepository;
public interface EmployeeRepository extends JpaRepository<Employee,Long>{ Page<Employee> findByFullNameContainingIgnoreCaseOrEmailContainingIgnoreCase(String n,String e,Pageable p); }
