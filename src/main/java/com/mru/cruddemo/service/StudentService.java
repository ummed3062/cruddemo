package com.mru.cruddemo.service;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mru.cruddemo.entity.Student;
import com.mru.cruddemo.repository.StudentRepo;

@Service
public class StudentService {

    @Autowired
    StudentRepo studentRepo;
    
    public String createStudent(Student student) {
       
        studentRepo.save(student);
        return "Student created";
    }


    public List<Student> getStudentList() {
         List<Student> stuList = studentRepo.findAll();

        return stuList;
    }


    public Student getStudent(int id) {
        Student student = studentRepo.getReferenceById(id);
        return student;
    }

    public void deleteStudent(int id) {

        studentRepo.deleteById(id);
    }


    public Student updateStudent(Student student) {

        Student existingStudent = studentRepo.getById(student.getId());
        existingStudent.setName(student.getName());
        existingStudent.setEmail(student.getEmail());
        existingStudent.setContact(student.getContact());

        existingStudent = studentRepo.save(existingStudent);

        return existingStudent;
    }





    // void dummy(){

    //     int[] arr = new int[10];


    //     List<Trainer> list = new ArrayList<>();

    //     Trainer t = new Trainer();
    //     list.add(t);


    //     MRU mru = new MRU();
    //     list.add(mru);
    // }
}


