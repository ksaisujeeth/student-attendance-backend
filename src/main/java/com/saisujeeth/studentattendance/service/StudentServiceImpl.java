package com.saisujeeth.studentattendance.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.saisujeeth.studentattendance.dto.StudentRequestDto;
import com.saisujeeth.studentattendance.dto.StudentResponseDto;
import com.saisujeeth.studentattendance.entity.Student;
import com.saisujeeth.studentattendance.exception.DuplicateStudentException;
import com.saisujeeth.studentattendance.exception.ResourceNotFoundException;
import com.saisujeeth.studentattendance.mapper.StudentMapper;
import com.saisujeeth.studentattendance.repository.StudentRepository;

@Service
public class StudentServiceImpl implements StudentService {

	private final StudentRepository studentRepository;
	
	public StudentServiceImpl (StudentRepository studentRepository) {
		this.studentRepository = studentRepository;
	}

	@Override
	public List<StudentResponseDto> getAllStudents() {

		// Get all students from database
		List<Student> students = studentRepository.findAll();
		
		// Create empty list for DTOs
		List<StudentResponseDto> studentDtos = new ArrayList<>();
		
		// Loop through each student and convert to DTO
		for(Student student: students) {
			StudentResponseDto dto = StudentMapper.toResponseDto(student);
			studentDtos.add(dto);
		}
		return studentDtos;
	}

	
	
	@Override
	public StudentResponseDto createStudent(StudentRequestDto studentRequestDto) {
		
		//Checking Student name & Student class
		Optional<Student> existingStudent =
				studentRepository.findByStudentNameAndStudentClass(studentRequestDto.getStudentName(),
									studentRequestDto.getStudentClass());
		
		//If student already exists, throw exception
		if (existingStudent.isPresent()) {
			throw new DuplicateStudentException(
					"Student With Name: " + studentRequestDto.getStudentName() + 
					"  Student With Class: " + studentRequestDto.getStudentClass() 
					+ "  already exists");
		}
		
		//Convert DTO to Entity
		Student student = StudentMapper.toEntity(studentRequestDto);
		
		//Save to DB
		Student savedStudent = studentRepository.save(student);
		
		//Convert saved entity back to DTO and return
		StudentResponseDto createdStudent = StudentMapper.toResponseDto(savedStudent);
		
		return createdStudent;
	}

	
	
	@Override
	public StudentResponseDto getStudentById(Long studentId) {

	    // Try to find student by ID in database
	    Optional<Student> studentOptional = studentRepository.findById(studentId);
	    
	    //  If student not found, throw exception
	    if (studentOptional.isEmpty()) {
	        throw new ResourceNotFoundException("Student with ID " + studentId + " not found");
	    }
	    
	    //  Get the student from Optional wrapper
	    Student student = studentOptional.get();
	    
	    // Convert entity to DTO and return
	    return StudentMapper.toResponseDto(student);
	}

	
	
	
	@Override
	public StudentResponseDto updateStudentById(Long studentId, StudentRequestDto studentRequestDto) {
		
		//Find the student by ID (throw exception if not found)
		Student existingStudent = studentRepository.findById(studentId)
				.orElseThrow( ()-> new ResourceNotFoundException("Student Id with : "+ studentId + " not found"));
		
		//Update the existing student with new data using mapper
		StudentMapper.updateEntity(studentRequestDto, existingStudent);
		
		//Save the updated student to database
		Student updatedStudent = studentRepository.save(existingStudent);
		
		//Convert updated entity to DTO and return
		return StudentMapper.toResponseDto(updatedStudent) ;
	}

	
	
	
	@Override
	public void deleteStudentById(Long id) {
		
		//Checking the student details
		Student existingStudent = studentRepository.findById(id)
	            .orElseThrow(() -> new ResourceNotFoundException("Student with ID " + id + " not found"));
		
		 //delete the student details by id
		 studentRepository.deleteById(id);
	}
	
	
	
	
	
	
	
	
	
}
