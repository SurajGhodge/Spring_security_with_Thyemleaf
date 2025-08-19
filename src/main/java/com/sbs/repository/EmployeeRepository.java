package com.sbs.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sbs.entites.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
public Employee findByEmail(String email);
}
