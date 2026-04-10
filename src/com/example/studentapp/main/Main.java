package com.example.studentapp.main;

import com.example.studentapp.model.Student;
import com.example.studentapp.service.StudentService;

public class Main {
    public static void main(String[] args){
        StudentService service = new StudentService();

        service.addStudent(new Student(1, "Budi", "Informatika"));
        service.addStudent(new Student(2, "Ani", "Sistem Informasi"));
        service.addStudent(new Student(3, "Rina", "Teknik Komputer"));

        System.out.println("\nDaftar Mahasiswa:");
        for (Student student : service.getStudents()) {
            System.out.println(student);
        }

        System.out.println("\nMenghapus mahasiswa dengan ID 2...");
        service.deleteStudent(2);

        System.out.println("\nDaftar Mahasiswa Setelah Penghapusan:");
        for (Student student : service.getStudents()) {
            System.out.println(student);
        }
    }
}
