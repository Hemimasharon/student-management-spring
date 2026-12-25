package com.training.student.service;

import com.training.student.model.Student;
import com.training.student.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentService {
    private final StudentRepository studentRepository;

    @Autowired
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student addStudent(String fullName, String email, String course, int age) {
        if (fullName == null || fullName.trim().isEmpty()) {
            throw new IllegalArgumentException("Full name cannot be empty.");
        }
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Invalid email address.");
        }
        if (age < 16 || age > 100) {
            throw new IllegalArgumentException("Age must be between 16 and 100.");
        }
        Student student = new Student(0, fullName.trim(), email.trim(), course.trim(), age);
        return studentRepository.save(student);
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student getStudentById(int id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with ID: " + id));
    }

    public void updateStudent(int id, String fullName, String email, String course, int age) {
        Student existing = getStudentById(id);
        existing.setFullName(fullName);
        existing.setEmail(email);
        existing.setCourse(course);
        existing.setAge(age);
        studentRepository.update(existing);
    }

    public boolean deleteStudent(int id) {
        return studentRepository.deleteById(id);
    }

    public List<Student> searchStudents(String keyword) {
        String term = keyword.toLowerCase().trim();
        return studentRepository.findAll().stream()
                .filter(s -> s.getFullName().toLowerCase().contains(term) ||
                             s.getEmail().toLowerCase().contains(term) ||
                             s.getCourse().toLowerCase().contains(term))
                .collect(Collectors.toList());
    }
}
