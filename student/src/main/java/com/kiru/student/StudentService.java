package com.kiru.student;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    // Get all students
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Get student by ID
   public Student getStudentById(int id) {
    return studentRepository.findById(id)
        .orElseThrow(() -> new StudentNotFoundException(id));
}

    // Add new student
    public Student addStudent(Student student) {
        return studentRepository.save(student);
    }

    // Update student
    public Student updateStudent(int id, Student student) {
        student.setId(id);
        return studentRepository.save(student);
    }

    // Delete student
    public String deleteStudent(int id) {
        studentRepository.deleteById(id);
        return "Student deleted successfully!";
    }
}