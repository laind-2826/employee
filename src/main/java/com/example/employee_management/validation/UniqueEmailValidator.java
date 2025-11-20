package com.example.employee_management.validation;

import com.example.employee_management.repository.EmployeeRepository;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.beans.factory.annotation.Autowired;

public class UniqueEmailValidator implements ConstraintValidator<UniqueEmail, String> {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Override
    public boolean isValid(String email, ConstraintValidatorContext context) {
        if (employeeRepository == null) {
            return true; // Skip validation if injection failed (e.g. during JPA lifecycle)
        }
        if (email == null || email.isEmpty()) {
            return true; // Let @NotBlank handle null/empty
        }
        return !employeeRepository.existsByEmail(email);
    }
}
