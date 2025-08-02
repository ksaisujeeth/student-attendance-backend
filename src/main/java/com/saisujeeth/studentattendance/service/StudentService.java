package com.saisujeeth.studentattendance.service;

import java.util.List;

import com.saisujeeth.studentattendance.dto.StudentRequestDto;
import com.saisujeeth.studentattendance.dto.StudentResponseDto;

public interface StudentService {

	/**
    * Method to get all students from database
    */
	List<StudentResponseDto> getAllStudents();
	
	//Creating Student details
	StudentResponseDto createStudent(StudentRequestDto studentRequestDto);
	
	//Get Student Details by Id
	StudentResponseDto getStudentById(Long studentId);
	
	
	//Update the student details by Id
	StudentResponseDto updateStudentById(Long studentId, StudentRequestDto studentRequestDto);
	
	//deleting the details of student by Id
	void deleteStudentById (Long id);
}
