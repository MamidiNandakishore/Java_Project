package com.cg.StudentManagementSystem.service;

import java.util.List;

import com.cg.StudentManagementSystem.entity.Student;

public interface StudentService {
	public List<Student> getAllStudents();
	public Student getStudent(int id);
	public void saveStudent(Student s);
	public Student updateStudent(int id, Student s);
	public void deleteStudent(int id);
}
