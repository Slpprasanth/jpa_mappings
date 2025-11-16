package com.example.demo.entity;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="course_data")
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class Course {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long courseId;
	
	private String courseName;
	
	@ManyToMany(mappedBy="course",cascade=CascadeType.ALL)
	@JsonIgnore
	private Set<Student> studentData;

}
