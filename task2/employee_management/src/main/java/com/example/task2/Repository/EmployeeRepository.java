package com.example.task2.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.task2.Model.Employee;
import java.util.List;


@Repository 
public interface EmployeeRepository extends JpaRepository<Employee,Integer> {
 List<Employee> findByDepartment(String department);
 List<Employee> findByDesignation(String designation);
 List<Employee> findBySalary(double salary);
}
