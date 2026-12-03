package com.example.task2.Controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.task2.Model.Employee;
import com.example.task2.Service.EmployeeService;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RestController 
@RequestMapping ("/api/employees")
public class EmployeeController {

    private final EmployeeService service;
    public EmployeeController(EmployeeService service){
        this.service=service;
    }
    @PostMapping 
    public Employee addEmp(@RequestBody Employee employee){
        return service.addEmployee(employee);
    }
    @GetMapping 
    public Employee getemp(Employee employee){
    return service.addEmployee(employee);
    }
    @GetMapping ("/{id}")
    public Employee getEmById(@PathVariable int id){
        return service.getEmpById(id);
    }
    @PutMapping("path/{id}")
    public Employee updateById(@PathVariable int id,@RequestBody Employee employee){
        return service.updateEmpById(id, employee);
    }

    @DeleteMapping ("/{id}")
    public String delById(@PathVariable int id){
        service.deleteEmpById(id);
        return "delete successfully";
    }
    @GetMapping ("/department/{department}")
    public List<Employee> getDept(@PathVariable String department){
        return service.getByDept(department);
    }
    @GetMapping ("/designation/{designation}")
    public List<Employee> getDes(@PathVariable String designation){
        return service.getByDes(designation);
    }
    @GetMapping ("/salary/above/{salary}")
        public List<Employee> getSal(@PathVariable double salary){
            return service.getBySal(salary);
        }
    
}




















    
    

