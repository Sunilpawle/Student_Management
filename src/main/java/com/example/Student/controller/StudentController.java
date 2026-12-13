package com.example.Student.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Student.entity.Student;
import com.example.Student.service.StudentService;

@RestController
@RequestMapping("/api/students")
public class StudentController {

	private final StudentService studentservice;
	
	public StudentController(StudentService studentservice) {
		this.studentservice = studentservice ; 
	}
	
	@GetMapping
	public List<Student> getAllStudents(){
		return studentservice.getAllStudents();
		
	}
	
	@GetMapping("/{id}")
	public Optional<Student>  getStudentById( @PathVariable("id")  int id ){
		Optional<Student> result = studentservice.getStudentById(id);
		if (result.isEmpty()) {
            throw new RuntimeException("Student not found with id: " + id);
            
		}
        
		return result;

        }
	
	@PostMapping
	public Student addStudent( @RequestBody Student student) {
		
		return studentservice.saveStudent(student);
		
	}
	
	@PutMapping("/{id}")
	public Student updateStudent(
	        @PathVariable("id") int id,
	        @RequestBody Student updatedStudent) {
	    return studentservice.updateStudent(id, updatedStudent);
	}
	
	@DeleteMapping("/{id}")
	public void Delete(@PathVariable("id") int id) {
		studentservice.deleteStudent(id);
		
	}
}
