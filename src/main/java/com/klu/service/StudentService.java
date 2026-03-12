package com.klu.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.klu.model.Student;
import com.klu.exception.StudentNotFoundException;

@Service
public class StudentService {

    private static Map<Integer, Student> students = new HashMap<>();

    static {
        students.put(1, new Student(1, "Rahul", "CSE"));
        students.put(2, new Student(2, "Anjali", "IT"));
    }

    public Student getStudentById(int id) {

        Student student = students.get(id);

        if(student == null){
            throw new StudentNotFoundException("Student with ID " + id + " not found");
        }

        return student;
    }
}