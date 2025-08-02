package com.saisujeeth.studentattendance.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Data;

@Entity
@Data
public class Student {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long studentId;
	
	private String studentName;
	
	@Column(name="studentClass",nullable = false)
	private String studentClass;
	
	@Column(name="studentGender",nullable = false)
	private String studentGender;
	
	
	/* One student can have MANY attendance rows */
    @OneToMany(
            mappedBy = "student",
            cascade = CascadeType.ALL, //Student save/delete cheste, tana attendance rows automatic ga save/delete avtāyi.
            fetch = FetchType.LAZY  //Data late ga load chestundi; unnecessary ga RAM occupy avvakunda chustundi.
    )
    private List<Attendance> attendances = new ArrayList<>();
}
