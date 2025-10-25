package com.example.studentmanager.service;

import com.example.studentmanager.entity.Student;
import com.example.studentmanager.repository.StudentRepo;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class StudentService {
    StudentRepo repo;

    public StudentService(StudentRepo repo) {
        this.repo = repo;
    }

    public List<Student> getAllStudents() {
        return repo.findAll();
    }

    public void saveAllStudents(Student students) {
                  repo.save(students);

    }

    public void  DeleteID(Long aLong) {
        repo.deleteById(aLong);
    }

}
