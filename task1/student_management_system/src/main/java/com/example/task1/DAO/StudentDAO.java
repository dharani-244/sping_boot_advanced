package com.example.task1.DAO;

import java.util.List;

import org.springframework.stereotype.Component;


import com.example.task1.Model.Student;
import com.example.task1.Repository.StudentRepository;
@Component 
public class StudentDAO {
    private final StudentRepository repository;
    public StudentDAO(StudentRepository repository){
        this.repository=repository;
    }
    
    public Student saveStudent(Student student){
        return repository.save(student);
    }

    public List<Student> getAllStudent(Student student){
        return repository.findAll();
    }
    public Student getStudentById(int id){
        return repository.findById(id).get();
    }
    public Student updateStudentById(int id,Student student){
        Student olddata=repository.findById(id).orElseThrow();
        olddata.setStudentName(student.getStudentName());
        olddata.setEmail(student.getEmail());
        olddata.setPhoneNumber(student.getPhoneNumber());
        olddata.setDepartment(student.getDepartment());
        olddata.setYear(student.getYear());
        olddata.setAdmissionData(student.getAdmissionData());
        olddata.setFeeStatus(student.getFeeStatus());
        return repository.save(student);
    }

    public void deleteStudentById(int id){
        repository.deleteById(id);
    }

    public List<Student> getStudentByDep(String department){
        return repository.findByDepartment(department);
    }

    public List<Student> getFeeStatus(String feeStatus){
        return repository.findByFeeStatus(feeStatus);
    }
}
