package com.saisujeeth.studentattendance.mapper;

import com.saisujeeth.studentattendance.dto.AttendanceRequestDto;
import com.saisujeeth.studentattendance.dto.AttendanceResponseDto;
import com.saisujeeth.studentattendance.entity.Attendance;
import com.saisujeeth.studentattendance.entity.Student;

/* Utility class – only static methods, no objects needed */
public final class AttendanceMapper {
	
	private AttendanceMapper() {/* stop others from making objects */ }
	
	
	/* DTO ➜ Entity (needs Student already fetched) */
	public static Attendance toEntity(AttendanceRequestDto dto, Student student) {
        if (dto == null || student == null) return null;

        Attendance attendance = new Attendance();
        attendance.setStudent(student);              // link to parent
        attendance.setStatus(dto.getStatus());
        attendance.setRemarks(dto.getRemarks());
        // attendanceId & createdAt come later (DB + auditing)
        return attendance;
    }
	
	
    /* Entity ➜ DTO (for response) */
    public static AttendanceResponseDto toResponseDto(Attendance attendance) {
        if (attendance == null) return null;

        AttendanceResponseDto dto = new AttendanceResponseDto();
        dto.setAttendanceId(attendance.getAttendanceId());
        dto.setStudentId(attendance.getStudent().getStudentId());
        dto.setStatus(attendance.getStatus());
        dto.setRemarks(attendance.getRemarks());
        dto.setCreatedAt(attendance.getCreatedAt());
        return dto;
    }
    
    
    /* Update existing attendance record (if needed) */
    public static void updateEntity(AttendanceRequestDto dto, Attendance attendance) {
        if (dto == null || attendance == null) return;

        if (dto.getStatus() != null)
            attendance.setStatus(dto.getStatus());

        if (dto.getRemarks() != null)
            attendance.setRemarks(dto.getRemarks());
    }

}
