package com.springboot.learn.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springboot.learn.repo.EmployeeRepo;
@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepo employeeRepo;

    public List<com.springboot.learn.model.Employee> getAllEmployees() {

        List<com.springboot.learn.model.Employee> employees = employeeRepo.findAll();
        System.out.println("Fetched Employees: " + employees);
        return employees;
    }



}
