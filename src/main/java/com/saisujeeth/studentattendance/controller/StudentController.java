package com.saisujeeth.studentattendance.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.saisujeeth.studentattendance.dto.StudentRequestDto;
import com.saisujeeth.studentattendance.dto.StudentResponseDto;
import com.saisujeeth.studentattendance.service.StudentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/students")
public class StudentController {
	
	private final StudentService studentService;
	
	public StudentController(StudentService studentService) {
		this.studentService =studentService;
	}

	@GetMapping
	public ResponseEntity<List<StudentResponseDto>> getAllStudentDetails(){
		
		//getting the list of students form StudentService
		List<StudentResponseDto> students = studentService.getAllStudents();
		
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(students);
	}
	
	
	@PostMapping
	public ResponseEntity<StudentResponseDto> createStudent(
												@Valid @RequestBody
												StudentRequestDto studentRequestDto){
		
		StudentResponseDto createdStudent = studentService.createStudent(studentRequestDto);
		
		return new ResponseEntity<>(createdStudent, HttpStatus.CREATED);

	
}

	
	@GetMapping("/{id}")
	public StudentResponseDto getElementById(@PathVariable Long id){	 
		return studentService.getStudentById(id);
	}
	
	
	@PutMapping("/{id}")
	public StudentResponseDto updateStudentById(@PathVariable Long id,
												@Valid @RequestBody
												StudentRequestDto studentRequestDto) {
		return studentService.updateStudentById(id, studentRequestDto);
	}
	
	
	@DeleteMapping("/{id}")
	public void deleteStudentById(@PathVariable Long id) {
	    studentService.deleteStudentById(id);
	
	}
	
	
	
}
