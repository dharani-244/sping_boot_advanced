package com.example.task1.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.task1.Model.Student;
@Repository 
public interface StudentRepository extends JpaRepository<Student,Integer> {
 List<Student> findByDepartment(String department);   
 List<Student> findByFeeStatus(String feeStatus);
}
