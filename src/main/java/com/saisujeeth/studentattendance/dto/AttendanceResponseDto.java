package com.saisujeeth.studentattendance.dto;

import java.time.LocalDateTime;

import com.saisujeeth.studentattendance.entity.AttendanceStatus;

import lombok.Data;

@Data
public class AttendanceResponseDto {
    private Long attendanceId;
    private Long studentId;
    private AttendanceStatus status;
    private String remarks;
    private LocalDateTime createdAt;

}
