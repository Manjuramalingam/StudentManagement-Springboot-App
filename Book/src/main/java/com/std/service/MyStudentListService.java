package com.std.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.std.entity.MyStudentList;
import com.std.repository.MyStudentRepository;

@Service
public class MyStudentListService {

    @Autowired
    private MyStudentRepository myStudentRepo;

    public void saveMyStudents(MyStudentList student) {
        myStudentRepo.save(student);
    }

    public List<MyStudentList> getAllMyStudents() {
        return myStudentRepo.findAll();
    }

    public void deleteById(int id) {
        myStudentRepo.deleteById(id);
    }
}

