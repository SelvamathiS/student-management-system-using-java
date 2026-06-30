package com.example.Springbootproject1.Service;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.Springbootproject1.Model.Student;
import com.example.Springbootproject1.Repoistary.StudentRepoistary;

@Service
public class StudentService {

    @Autowired
    private StudentRepoistary repository;

    // Get all students
    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    // Save student
    public void saveStudent(Student student) {
        repository.save(student);
    }

    // Get student by ID
    public Student getStudentById(Long id) {
        return repository.findById(id).orElse(null);
    }

    // Delete student
    public void deleteStudent(Long id) {
        repository.deleteById(id);
    }

    // =========================
    // SEARCH FUNCTION (ID + NAME + COURSE + DEPT)
    // =========================
    public List<Student> searchStudents(String keyword) {

        List<Student> result = new ArrayList<>();

        if (keyword == null || keyword.trim().isEmpty()) {
            return getAllStudents();
        }

        //  Search by ID
        try {
            Long id = Long.parseLong(keyword);
            repository.findById(id).ifPresent(result::add);
        } catch (NumberFormatException e) {
            // not a number → ignore
        }

        //  Search by Name
        List<Student> byName = repository.findByNameContainingIgnoreCase(keyword);
        for (Student s : byName) {
            if (!result.contains(s)) {
                result.add(s);
            }
        }

        //  Search by Course
        List<Student> byCourse = repository.findByCourseContainingIgnoreCase(keyword);
        for (Student s : byCourse) {
            if (!result.contains(s)) {
                result.add(s);
            }
        }

        //  Search by Dept
        List<Student> byDept = repository.findByDeptContainingIgnoreCase(keyword);
        for (Student s : byDept) {
            if (!result.contains(s)) {
                result.add(s);
            }
        }

        return result;
    }
}