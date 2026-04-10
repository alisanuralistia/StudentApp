package com.example.studentapp.service;

import com.example.studentapp.model.Student;
import java.util.ArrayList;
import java.util.List;

public class StudentService {
    private List<Student> students = new ArrayList<>();

    public void addStudent(Student student){
        students.add(student);
        System.out.println("Mahasiswa berhasil ditambahkan.");
    }

    public List<Student> getStudents(){
        return students;
    }

    public void deleteStudent(int id){
        boolean removed = students.removeIf(student -> student.getId() == id);

        if (removed){
            System.out.println("Mahasiswa dengan ID " + id + " berhasil dihapus.");
        } else {
            System.out.println("Mahasiswa dengan ID " + id + " tidak ditemukan.");
        }
    }
}
