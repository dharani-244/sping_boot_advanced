package com.example.task2.DAO;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.task2.Model.Employee;
import com.example.task2.Repository.EmployeeRepository;

@Component 
public class EmployeeDAO {
    private final EmployeeRepository repository;
    public EmployeeDAO(EmployeeRepository repository){
        this.repository=repository;
    }
    public Employee saveEmployee(Employee employee){
        return repository.save(employee);
    }

    public List<Employee> getAllEmployees(Employee employee){
        return repository.findAll();
    }
    public Employee getEmployeeById(int id){
        return repository.findById(id).orElseThrow();
    }
    public Employee updateEmployeeById(int id,Employee employee){
        Employee old=repository.findById(id).orElseThrow();

        old.setEmployeeName(employee.getEmployeeName());
        old.setEmail(employee.getEmail());
        old.setPhoneNumber(employee.getPhoneNumber());
        old.setDesignation(employee.getDesignation());
        old.setDepartment(employee.getDepartment());
        old.setSalary(employee.getSalary());
        old.setSalary(employee.getSalary());
        old.setJoiningDate(employee.getJoiningDate());
        old.setEmploymentStatus(employee.getEmploymentStatus());

        return repository.save(old);
    }
    public void deleteEmployeeById(int id){
        repository.deleteById(id);
    }

    public List<Employee> getByDepartment(String department){
        return repository.findByDepartment(department);
    }
    public List<Employee> getByDesignation(String designation){
        return repository.findByDesignation(designation);
    }
    public List<Employee> getBySalary(double salary){
        return repository.findBySalary(salary);
    }
}
