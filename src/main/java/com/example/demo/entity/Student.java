package com.example.demo.entity;

import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="student_data")
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter

public class Student {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long studentId;
	
	private String studentName;
	
	@OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "family_id")
	@JsonManagedReference
    private Family data;
	
	@ManyToOne(cascade = CascadeType.ALL)
	@JoinColumn(name="school_id")
	@JsonManagedReference
	private School school;
	
	@ManyToMany(cascade = { CascadeType.PERSIST, CascadeType.MERGE })
	@JoinTable(
			name="student_course",
			joinColumns=@JoinColumn(name="student_id"),
			inverseJoinColumns = @JoinColumn(name="course_id")
	)
//	@JsonIgnore
	private Set<Course> course; 

}
