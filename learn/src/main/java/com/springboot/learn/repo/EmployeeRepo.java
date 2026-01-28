package com.springboot.learn.repo;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.springboot.learn.model.Employee;

@Repository

public interface EmployeeRepo extends JpaRepository<Employee, Long> {


}
