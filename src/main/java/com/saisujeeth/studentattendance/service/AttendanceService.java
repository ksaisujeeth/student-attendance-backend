package com.saisujeeth.studentattendance.service;

import java.time.LocalDate;
import java.util.List;

import com.saisujeeth.studentattendance.dto.AttendanceRequestDto;
import com.saisujeeth.studentattendance.dto.AttendanceResponseDto;

public interface AttendanceService {
	
	
	// Method to mark attendance (create new attendance record)
    AttendanceResponseDto markAttendance(AttendanceRequestDto attendanceRequestDto);
	
	//To get all the details of Student's Attendance
    List<AttendanceResponseDto> getAllAttendances();
    
    //Get attendance details by Attendance Id
    AttendanceResponseDto getAttendanceById(Long attendanceId);
    
    //Method to get all attendances for a specific student
    List<AttendanceResponseDto> getAttendancesForStudent(Long studentId);
    
    // Method to update attendance record
    AttendanceResponseDto updateAttendanceById(Long attendanceId, AttendanceRequestDto attendanceRequestDto);
    
    // Method to delete attendance record
    void deleteAttendanceById(Long attendanceId);
    
    //Get list of all student names who have attendance on a specific date
    List<String> getPresentStudentNamesByDate(LocalDate date);

}
