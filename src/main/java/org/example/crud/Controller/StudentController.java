package org.example.crud.Controller;
import org.example.crud.Model.Student;
import org.example.crud.Services.StudentServices;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

    @RestController
    @RequestMapping("/students")
    public class StudentController {
        private final StudentServices studentService;

        public StudentController(StudentServices studentService){
            this.studentService = studentService;
        }

        @GetMapping
        public Map<Integer, Student> getAllStudents(){
            return studentService.getAllStudents();
        }

        @GetMapping("/{id}")
        public Student getStudentById(@PathVariable int id){
            return studentService.getStudentById(id);
        }

        @PostMapping
        public void addStudent(@RequestBody Student student){
            studentService.addStudent(student);
        }

        @PutMapping("/{id}")
        public void updateStudentById(@RequestBody Student student){
            studentService.updateStudentById(student);
        }

        @DeleteMapping("/{id}")
        public void deleteStudent(@PathVariable int id){
            studentService.deleteStudent(id);
        }
    }

