package com.example.employeemicroservice;

import org.springframework.web.bind.annotation.*;
import java.io.FileWriter;
import java.io.IOException;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    @PostMapping
    public String saveEmployee(@RequestBody Employee emp) {
        try (FileWriter writer = new FileWriter("employee_data.txt", true)) {
            writer.write("ID: " + emp.getId() +
                         ", Name: " + emp.getName() +
                         ", Department: " + emp.getDepartment() + "\n");
            return "Employee data saved to file!";
        } catch (IOException e) {
            return "Error writing to file: " + e.getMessage();
        }
    }
}
