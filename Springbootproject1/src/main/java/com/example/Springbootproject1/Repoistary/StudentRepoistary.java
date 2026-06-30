package com.example.Springbootproject1.Repoistary;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Springbootproject1.Model.Student;

public interface StudentRepoistary extends JpaRepository<Student,Long>{
	  // Search by name containing keyword
    List<Student> findByNameContainingIgnoreCase(String name);

    // Search by course containing keyword
    List<Student> findByCourseContainingIgnoreCase(String course);

    // Search by department containing keyword
    List<Student> findByDeptContainingIgnoreCase(String dept);
    
  

 

}
