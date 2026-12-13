package com.example.Student.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.Student.entity.Student;
import com.example.Student.repository.StudentRepository;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }
    
    
    public Optional<Student> getStudentById(int id) {
        return studentRepository.findById(id);
    }
    
    public Student saveStudent(Student student) {
		return studentRepository.save(student);
    	
    }
    
    public void deleteStudent(int id) {
    	studentRepository.deleteById(id);
    }
    
    public Student updateStudent(int id, Student newStudent) {
        Optional<Student> result = studentRepository.findById(id);

        if (result.isEmpty()) {
            throw new RuntimeException("Student not found with id: " + id);
        }

        Student existingStudent = result.get();
        existingStudent.setName(newStudent.getName());
        existingStudent.setEmail(newStudent.getEmail());
        existingStudent.setCourse(newStudent.getCourse());
        existingStudent.setAge(newStudent.getAge());

        return studentRepository.save(existingStudent);
    }
}