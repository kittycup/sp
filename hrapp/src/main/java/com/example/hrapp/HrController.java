package com.example.hrapp;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/hr")
public class HrController {
    private final EmployeeService service;

    // Constructor Injection
    public HrController(EmployeeService service) {
        this.service = service;
    }

    @GetMapping("/employee")
    public String showEmployee() {
        return service.getEmployeeDetails();
    }
}
