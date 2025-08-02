package com.saisujeeth.studentattendance.dto;

import com.saisujeeth.studentattendance.entity.AttendanceStatus;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class AttendanceRequestDto {

    @NotNull(message = "Student ID is needed")
    private Long studentId;          

    @NotNull(message = "Status cannot be empty")
    private AttendanceStatus status; 

    @Size(max = 255, message = "Remarks must be below 255 characters")
    private String remarks; 
}
