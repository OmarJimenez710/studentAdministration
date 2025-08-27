package com.primariaMiguelAleman.studentsAdministration.controllers;

import com.primariaMiguelAleman.studentsAdministration.models.Student;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("/student")
public class StudentController {
    // creación de lista de alumnos
    List<Student> studentList = new ArrayList<Student>(Arrays.asList(
            new Student(1, "Omar Jimenez Flores", "omar@gmail.com", 25, "Programación full stack"),
            new Student(2, "Aldair Flores", "alda@gmail.com", 30, "Seguridad informatica"),
            new Student(3, "Citlali Jimenez", "citla@gmail.com", 27, "Curso de enfermeria"),
            new Student(4, "Virginia Flores", "vicky@gmail.com", 54, "Curso de primer grado")));

    @GetMapping
    public List<Student> getStudentList() {
        return studentList;
    }

    @GetMapping("/{email}")
    public Student getStudentByEmail(@PathVariable String email) {
        for (Student s : studentList) {
            if (s.getEmail().equals(email)) {
                return s;
            }
        }
        return new Student(0, "", "", 0, "");
    }

    @PostMapping
    public List<Student> createStudent(@RequestBody Student student) {
        studentList.add(student);

        return studentList;
    }

    @PutMapping
    public List<Student> updateStudent(@RequestBody Student student) {
        for (Student s : studentList) {
            if (s.getId() == student.getId()) {
                s.setId(student.getId());
                s.setName(student.getName());
                s.setEmail(student.getEmail());
                s.setAge(student.getAge());
                s.setCourse(student.getCourse());
            }
        }

        return studentList;
    }

    @DeleteMapping("/{studentId}")
    public List<Student> deleteStudent(@PathVariable int studentId) {
        for (Student s : studentList) {
            if (s.getId() == studentId) {
                studentList.remove(s);
            }
        }

        return studentList;
    }
}
