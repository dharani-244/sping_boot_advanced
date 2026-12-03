package com.example.task1.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.task1.DAO.StudentDAO;
import com.example.task1.Model.Student;
@Service 
public class StudentService {
    private final StudentDAO dao;
    public StudentService(StudentDAO dao){
        this.dao=dao;
    }

   public Student addStudent(Student student){
    return dao.saveStudent(student);
   }
   public List<Student> getAllstud(Student student){
    return dao.getAllStudent(student);
   }
   public Student getStuById(int id){
    return dao.getStudentById(id);
   }
   public Student updateStuById(int id,Student student){
    return dao.updateStudentById(id,student);

   }
   public void deleteStuById(int id){
    dao.deleteStudentById(id);
   }

   public List<Student> getbydepartment(String department){
    return dao.getStudentByDep(department);
   }
   public List<Student> getFeeSta(String feeStatus){
    return dao.getFeeStatus(feeStatus);
   }
    
}
