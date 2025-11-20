package com.std.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.std.entity.Student;
import com.std.repository.StudentRepository;

@Service
public class StudentService {

    @Autowired
    private StudentRepository sRepo;

    public void save(Student s) {
        sRepo.save(s);
    }

    public List<Student> getAllStudents() {
        return sRepo.findAll();
    }

    public Student getStudentById(int id) {
        return sRepo.findById(id).get();
    }

    public void deleteById(int id) {
        sRepo.deleteById(id);
    }
}

