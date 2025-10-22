package org.example.crud.Services;

import org.example.crud.Model.Student;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class StudentServices {
    private final Map<Integer, Student> S = new HashMap<>();
    public StudentServices(){
        S.put(1,new Student(1,"Bella",23, "bella@gmail.com"));
        S.put(2,new Student(2,"Treasure",22, "treasure@gmail.com"));
        S.put(3,new Student(3,"Michelle",21, "michelle@gmail.com"));
    }
    public Map<Integer, Student> getAllStudents(){
        return S;
    }

    public Student getStudentById(Integer id){
        return S.get(id);
    }

    public void addStudent (Student student){
        S.put(student.getId(), student);
    }

    public void updateStudentById (Student student){
        S.put(student.getId(), student);
    }

    public void deleteStudent (Integer id){
        S.remove(id);
    }

}
