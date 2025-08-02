package com.saisujeeth.studentattendance.repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.saisujeeth.studentattendance.entity.Attendance;
import com.saisujeeth.studentattendance.entity.Student;

@Repository
public interface AttendanceRepository extends JpaRepository<Attendance, Long> {
	
	
	// Find attendance for a student between two dates (for duplicate check)
	@Query("SELECT a FROM Attendance a WHERE a.student = :student AND a.createdAt >= :startDate AND a.createdAt < :endDate")
    Optional<Attendance> findByStudentAndCreatedAtBetween(@Param("student") Student student, 
                                                         @Param("startDate") LocalDateTime startDate, 
                                                         @Param("endDate") LocalDateTime endDate);

	
	//Find details of attendance for a particular student which is latest updated of attendance status
	@Query("SELECT a FROM Attendance a WHERE a.student = :student ORDER BY a.createdAt DESC")
	List<Attendance> findByStudentOrderByCreatedAtDesc(@Param("student") Student student);
	
	
	//get names of student who is present on specific date
	@Query("SELECT a.student.studentName FROM Attendance a WHERE DATE(a.createdAt) = :date AND a.status = 'PRESENT'")
	List<String> findPresentStudentNamesByDate(@Param("date") java.sql.Date date);


}
