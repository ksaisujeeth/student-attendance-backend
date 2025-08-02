package com.saisujeeth.studentattendance.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.saisujeeth.studentattendance.dto.AttendanceRequestDto;
import com.saisujeeth.studentattendance.dto.AttendanceResponseDto;
import com.saisujeeth.studentattendance.entity.Attendance;
import com.saisujeeth.studentattendance.entity.Student;
import com.saisujeeth.studentattendance.exception.InvalidAttendanceException;
import com.saisujeeth.studentattendance.exception.ResourceNotFoundException;
import com.saisujeeth.studentattendance.mapper.AttendanceMapper;
import com.saisujeeth.studentattendance.repository.AttendanceRepository;
import com.saisujeeth.studentattendance.repository.StudentRepository;

@Service
public class AttendanceServiceImpl implements AttendanceService {
	
	private final AttendanceRepository attendanceRepository;
    private final StudentRepository studentRepository;
    
    // Constructor injection
    public AttendanceServiceImpl(AttendanceRepository attendanceRepository, 
                               StudentRepository studentRepository) {
        this.attendanceRepository = attendanceRepository;
        this.studentRepository = studentRepository;
    }
    
    
    @Override
    public AttendanceResponseDto markAttendance(AttendanceRequestDto attendanceRequestDto) {
        
        //Check if student exists
        Student student = studentRepository.findById(attendanceRequestDto.getStudentId())
                .orElseThrow(() -> new ResourceNotFoundException(
                    "Student with ID " + attendanceRequestDto.getStudentId() + " not found"));
        
        //Check if attendance already marked today for this student
        Optional<Attendance> existingAttendance = attendanceRepository
                .findByStudentAndCreatedAtBetween(
                    student, 
                    LocalDate.now().atStartOfDay(), 
                    LocalDate.now().plusDays(1).atStartOfDay()
                );
        
        if (existingAttendance.isPresent()) {
            throw new InvalidAttendanceException(
                "Attendance already marked today for student: " + student.getStudentName());
        }
        
        //Convert DTO to Entity
        Attendance attendance = AttendanceMapper.toEntity(attendanceRequestDto, student);
        
        //Save to database
        Attendance savedAttendance = attendanceRepository.save(attendance);
        
        //Convert to DTO and return
        return AttendanceMapper.toResponseDto(savedAttendance);
    }

    
    
    //If you want code without Streams go to getAllStudents method in StudentServiceImpl for reference
	@Override
	public List<AttendanceResponseDto> getAllAttendances() {
		
		List<Attendance> attendances = attendanceRepository.findAll();
        
        return attendances.stream()
                .map(AttendanceMapper::toResponseDto)
                .collect(Collectors.toList());
		
	}


	
	//To get the Attendance Details by Attendance Id
	@Override
	public AttendanceResponseDto getAttendanceById(Long attendanceId) {
		
		//Get the Attendance details by Id
		//If not found throw the custom exception
		Attendance attendance = attendanceRepository.findById(attendanceId)
                .orElseThrow(() -> new ResourceNotFoundException(
                    "Attendance with ID " + attendanceId + " not found"));
		
		//Return the received entity and convert to DTO
		return AttendanceMapper.toResponseDto(attendance);
	}


	
	
	@Override
	public List<AttendanceResponseDto> getAttendancesForStudent(Long studentId) {
		
		//get the student details with student Id
		Student fetchedStudent = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException(
                    "Student with ID " + studentId + " not found"));
		
		//Get all attendances for this student
        List<Attendance> attendances = attendanceRepository.findByStudentOrderByCreatedAtDesc(fetchedStudent);
		
		//Convert to DTOs and return
        return attendances.stream()
        		.map(AttendanceMapper::toResponseDto)
        		.collect(Collectors.toList());
	}


	@Override
    public AttendanceResponseDto updateAttendanceById(Long attendanceId, 
                                                    AttendanceRequestDto attendanceRequestDto) {
        
        // Step 1: Find existing attendance
        Attendance existingAttendance = attendanceRepository.findById(attendanceId)
                .orElseThrow(() -> new ResourceNotFoundException(
                    "Attendance with ID " + attendanceId + " not found"));
        
        // Step 2: Update the attendance using mapper
        AttendanceMapper.updateEntity(attendanceRequestDto, existingAttendance);
        
        // Step 3: Save updated attendance
        Attendance updatedAttendance = attendanceRepository.save(existingAttendance);
        
        // Step 4: Convert to DTO and return
        return AttendanceMapper.toResponseDto(updatedAttendance);
    }
	
	
	
    @Override
    public void deleteAttendanceById(Long attendanceId) {
        
        // Step 1: Check if attendance exists
        Attendance existingAttendance = attendanceRepository.findById(attendanceId)
                .orElseThrow(() -> new ResourceNotFoundException(
                    "Attendance with ID : " + attendanceId + " not found"));
        
        // Step 2: Delete the attendance
        attendanceRepository.deleteById(attendanceId);
    }


    
    //Get list of all student names who have attendance on a specific date
	@Override
	public List<String> getPresentStudentNamesByDate(LocalDate date) {
		
		java.sql.Date sqlDate = java.sql.Date.valueOf(date);
		return attendanceRepository.findPresentStudentNamesByDate(sqlDate);
	}
	
	
	
    
    
    
    
    
    
	

}
