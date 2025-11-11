package com.example.hrapp;

import org.springframework.stereotype.Service;

@Service
public class EmployeeService {
    private final EmployeeRepository repo;

    // Constructor Injection (DI)
    public EmployeeService(EmployeeRepository repo) {
        this.repo = repo;
    }

    public String getEmployeeDetails() {
        return repo.getEmployeeInfo();
    }
}
