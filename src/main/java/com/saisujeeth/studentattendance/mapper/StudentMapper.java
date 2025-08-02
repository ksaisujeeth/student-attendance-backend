package com.saisujeeth.studentattendance.mapper;

import com.saisujeeth.studentattendance.dto.StudentRequestDto;
import com.saisujeeth.studentattendance.dto.StudentResponseDto;
import com.saisujeeth.studentattendance.entity.Student;

/* Utility class – only static methods, no objects needed */
public final class StudentMapper {
	
	 private StudentMapper() { /* stop others from making objects */ }
	 
	    /* DTO ➜ Entity (for saving) */
	    public static Student toEntity(StudentRequestDto dto) {
	        if (dto == null) return null;

	        Student student = new Student();
	        student.setStudentName(dto.getStudentName());
	        student.setStudentClass(dto.getStudentClass());
	        student.setStudentGender(dto.getStudentGender());
	        // studentId is NOT set here – DB will create it.
	        return student;
	    }
	    
	    
	    /* Entity ➜ DTO (for response) */
	    public static StudentResponseDto toResponseDto(Student student) {
	        if (student == null) return null;

	        StudentResponseDto dto = new StudentResponseDto();
	        dto.setStudentId(student.getStudentId());
	        dto.setStudentName(student.getStudentName());
	        dto.setStudentClass(student.getStudentClass());
	        dto.setStudentGender(student.getStudentGender());
	        return dto;
	    }

	    
	    
	    /* Update existing entity with new data (for PUT/PATCH) */
	    public static void updateEntity(StudentRequestDto dto, Student student) {
	        if (dto == null || student == null) return;

	        if (dto.getStudentName() != null)
	            student.setStudentName(dto.getStudentName());

	        if (dto.getStudentClass() != null)
	            student.setStudentClass(dto.getStudentClass());

	        if (dto.getStudentGender() != null)
	            student.setStudentGender(dto.getStudentGender());
	    }

}
