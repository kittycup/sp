package com.example.hrapp;

import org.springframework.stereotype.Repository;

@Repository
public class EmployeeRepository {
    public String getEmployeeInfo() {
        return "Employee: Bhakti, Role: Software Developer";
    }
}
