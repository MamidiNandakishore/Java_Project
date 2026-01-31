package com.cg.StudentManagementSystem.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.cg.StudentManagementSystem.entity.Student;
import com.cg.StudentManagementSystem.service.StudentService;

@Controller
@RequestMapping("/students")
public class StudentController {
	@Autowired
	StudentService service;
	@GetMapping()
	public String listStudent(Model model) {
		model.addAttribute("list", service.getAllStudents());
		return "students";
	}
	
	@GetMapping("/add")
	public String addStudent(Model model) {
		model.addAttribute("student",new Student());
		return "Student-form";
	}
	@PostMapping("/save")
	public String saveStudent(@ModelAttribute("student") Student s) {
		service.saveStudent(s);
		return "redirect:/students";
	}
	@GetMapping("/edit/{id}")
	public String editStudent(@PathVariable("id") int id,Model model) {
		model.addAttribute("student",service.getStudent(id));
		return "Student-form";
		
	}
	@PostMapping("/update/{id}")
	public String updateStudent(@PathVariable int id,@ModelAttribute Student s) {
		service.updateStudent(id, s);
		return "redirect:/students";
	}
	@GetMapping("delete/{id}")
	public String deleteStudent(@PathVariable int id) {
		service.deleteStudent(id);
		return "redirect:/students";
	}
}
