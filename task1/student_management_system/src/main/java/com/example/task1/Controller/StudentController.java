package com.example.task1.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.task1.Model.Student;
import com.example.task1.Service.StudentService;

import jakarta.validation.Valid;

@RestController 
@RequestMapping ("/api/students")
public class StudentController {
    private final StudentService service;
    public StudentController(StudentService service){
        this.service=service;

    }
    @PostMapping 
    public Student addStud(@Valid @RequestBody Student student){
        return service.addStudent(student);
    }
    @GetMapping 
    public List<Student> getAll(@RequestBody Student student){
        return service.getAllstud(student);

    }

    @GetMapping ("/{id}")
    public Student getById(@PathVariable int id){
        return service.getStuById(id);
    }

    @PutMapping ("/{id}")
    public Student updateById(@PathVariable int id,@RequestBody Student student){
        return service.updateStuById(id, student);

    }
    @DeleteMapping ("/{id}")
    public String delete(@PathVariable int id){
        service.deleteStuById(id);
        return "deleted successfully..";
    }
    @GetMapping ("/department/{department}")
    public List<Student> getdepartment(@PathVariable String department){
        return service.getbydepartment(department);
    }
    @GetMapping ("/fee-status/{feestatus}")
    public List<Student> getFee(@PathVariable String feeStatus){
        return  service.getFeeSta(feeStatus);
    }
    
   

    
}
