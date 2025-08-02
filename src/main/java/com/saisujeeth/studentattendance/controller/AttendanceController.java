package com.saisujeeth.studentattendance.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.saisujeeth.studentattendance.dto.AttendanceRequestDto;
import com.saisujeeth.studentattendance.dto.AttendanceResponseDto;
import com.saisujeeth.studentattendance.service.AttendanceService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {
	
    private final AttendanceService attendanceService;
    
    // Constructor injection
    public AttendanceController(AttendanceService attendanceService) {
        this.attendanceService = attendanceService;
    }

    
    // Mark attendance (Create)
    @PostMapping
    public AttendanceResponseDto markAttendance(@Valid @RequestBody AttendanceRequestDto attendanceRequestDto) {
        return attendanceService.markAttendance(attendanceRequestDto);
    }
    
    
    // Get all attendance records
    @GetMapping
    public List<AttendanceResponseDto> getAllAttendances() {
        return attendanceService.getAllAttendances();
    }
    
    
    //Get the details by id
    @GetMapping("/{id}")
    public AttendanceResponseDto getAttendanceById(@PathVariable Long id) {
    	return attendanceService.getAttendanceById(id);
    }
    
    @GetMapping("/student/{id}")
    public List<AttendanceResponseDto> getgetAttendanceById(@PathVariable Long id) {
    	return attendanceService.getAttendancesForStudent(id);
    }
    
    @PutMapping("/{id}")
    public AttendanceResponseDto updateAttendanceById(@PathVariable Long id,
                                                    @Valid @RequestBody AttendanceRequestDto attendanceRequestDto) {
        return attendanceService.updateAttendanceById(id, attendanceRequestDto);
    }
    
    // Delete attendance record
    @DeleteMapping("/{id}")
    public void deleteAttendanceById(@PathVariable Long id) {
        attendanceService.deleteAttendanceById(id);
    }

    
    // Example URL: 
    //http://localhost:8080/api/attendance/present-student-names-by-date?date=2025-07-26
    @GetMapping("/present-student-names-by-date")
    public List<String> getPresentStudentNamesByDate(@RequestParam String date) {
        LocalDate localDate = LocalDate.parse(date);
        return attendanceService.getPresentStudentNamesByDate(localDate);
    }

}
