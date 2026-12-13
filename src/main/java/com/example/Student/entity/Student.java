package com.example.Student.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table
public class Student {
	@Id
	@GeneratedValue
	int id ; 
	String name ;
	@Column
	String email ;
	String course  ; 
	int age ; 
	public Student() {
		
	}
	public Student( String name, String email, String course, int age) {
		super();
	
		this.name = name;
		this.email = email;
		this.course = course;
		this.age = age;
	}
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
	   this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getCourse() {
		return course;
	}
	public void setCourse(String course) {
		this.course = course;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	@Override
	public String toString() {
		return "Student [id=" + id + ", Name=" + name + ", email=" + email + ", course=" + course + ", age=" + age
				+ "]";
	}
	

}
