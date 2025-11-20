package com.example.employee_management.repository;

import com.example.employee_management.entity.Employee;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    Optional<Employee> findByEmail(String email);

    boolean existsByEmail(String email);

    java.util.List<Employee> findByNameContainingOrEmailContaining(String name, String email);
}