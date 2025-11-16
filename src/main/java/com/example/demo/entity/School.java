package com.example.demo.entity;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="school_data")
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class School {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long schoolId;
	
	private String schoolName;
	
	@OneToMany(mappedBy="school", cascade=CascadeType.ALL)
	@JsonBackReference
	private List<Student> student_School;
	

}
