package com.saisujeeth.studentattendance.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.saisujeeth.studentattendance.entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
	
	@Query("SELECT s FROM Student s WHERE s.studentName = :studentName AND s.studentClass = :studentClass")
	Optional<Student> findByStudentNameAndStudentClass (@Param("studentName") String studentName,
														@Param("studentClass") String studentClass);

}
