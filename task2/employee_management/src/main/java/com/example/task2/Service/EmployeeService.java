package com.example.task2.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.task2.DAO.EmployeeDAO;
import com.example.task2.Model.Employee;

@Service 
public class EmployeeService {
    private final EmployeeDAO dao;
    public EmployeeService(EmployeeDAO dao){
        this.dao=dao;
    }
    public Employee addEmployee(Employee employee){
        return dao.saveEmployee(employee);
    }
    public List<Employee> getallEmp(Employee employee){
        return dao.getAllEmployees(employee);
    }
    public Employee getEmpById(int id){
        return dao.getEmployeeById(id);
    }
    public Employee updateEmpById(int id,Employee employee){
        return dao.updateEmployeeById(id, employee);
    }
    public void deleteEmpById(int id){
        dao.deleteEmployeeById(id);
    }
    public List<Employee> getByDept(String department){
        return dao.getByDepartment(department);
    }
    public List<Employee> getByDes(String designation){
        return dao.getByDesignation(designation);
    }
    public List<Employee> getBySal(double salary){
        return dao.getBySalary(salary);
    }
}
