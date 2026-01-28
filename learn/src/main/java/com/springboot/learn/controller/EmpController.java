package com.springboot.learn.controller;

import org.springframework.web.bind.annotation.RestController;

import com.springboot.learn.model.Employee;
import com.springboot.learn.service.EmployeeService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import java.util.List;

@RestController
@RequestMapping("/api")
public class EmpController {

    private EmployeeService employeeService;

    public EmpController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }


    @GetMapping("/employees")
    public ResponseEntity<List<Employee>> getAllEmployees() {
        List<Employee> employees = employeeService.getAllEmployees();


        return ResponseEntity.ok().body(employees);
    }

}


