package com.saisujeeth.studentattendance.dto;

import lombok.Data;

@Data
public class StudentResponseDto {

	private Long studentId;
	private String studentName;
	private String studentClass;
	private String studentGender;
}
