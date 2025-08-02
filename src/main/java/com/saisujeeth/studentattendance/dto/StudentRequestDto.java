package com.saisujeeth.studentattendance.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class StudentRequestDto {

	@NotBlank(message="Student Name must not be empty")
	private String studentName;
	
	@NotBlank(message="Student Class must not be empty")
	private String studentClass;
	
	@Pattern(regexp="M|F", message="Gender must be M or F")
	private String studentGender;
}
