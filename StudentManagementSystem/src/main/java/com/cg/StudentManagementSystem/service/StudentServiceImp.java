package com.cg.StudentManagementSystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cg.StudentManagementSystem.entity.Student;
import com.cg.StudentManagementSystem.repository.StudentRepository;

@Service
public class StudentServiceImp implements StudentService {
	@Autowired
	private StudentRepository repo;

	@Override
	public List<Student> getAllStudents() {
		return repo.findAll();
	}

	@Override
	public Student getStudent(int id) {
		return repo.findById(id).get();
	}

	@Override
	public void saveStudent(Student s) {
		repo.save(s);
	}

	@Override
	public Student updateStudent(int id, Student s) {
		Student s1=repo.findById(id).get();
		s1.setName(s.getName());
		s1.setBranch(s.getBranch());
		s1.setMobNum(s.getMobNum());
		return null;
	}

	@Override
	public void deleteStudent(int id) {
		Student s=repo.findById(id).get();
		repo.delete(s);
	}
	
	
	
}
