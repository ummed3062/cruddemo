package com.mru.cruddemo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mru.cruddemo.entity.Student;
import com.mru.cruddemo.service.StudentService;

@RestController
@RequestMapping("/student")
public class StudentAPI {


    @Autowired
    StudentService studentService;

    @PostMapping("/create")
    String createStudent(@RequestBody Student student) {

        studentService.createStudent(student);

        return "Student created";
    }


    @GetMapping("/getStudents")
    List<Student> getStudentList() {

        List<Student> studentList = studentService.getStudentList();
        return studentList;
    }


    @GetMapping("/getStudent/{id}")
    Student getStudent(@PathVariable  int id) {
        Student student = studentService.getStudent(id);
        return student;
    }

    @DeleteMapping("/deleteStudent/{id}")
    String deleteStudent(@PathVariable int id) {
        studentService.deleteStudent(id);
        return "Student deleted";
    }

    @PutMapping("/updateStudent")
    Student updateStudent(@RequestBody Student student) {

        Student updatedStudent = studentService.updateStudent(student);
        return updatedStudent;
    }
}
