package com.example.studentportalspringboot.service.impl;

import com.example.studentportalspringboot.model.Student;
import com.example.studentportalspringboot.repository.StudentRepository;
import com.example.studentportalspringboot.service.StudentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository repository;

    public StudentServiceImpl(StudentRepository repository) {
        this.repository = repository;
    }



    public List<Student> getAllStudents() {
        return repository.findAll();
    }


    public void saveStudent(Student student) {
        repository.save(student);
    }


    public Student getStudentById(Long id) {
        return repository.findById(id).orElse(null);
    }


    public void deleteStudent(Long id) {
        repository.deleteById(id);
    }

}
