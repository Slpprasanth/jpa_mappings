package com.example.demo.entity;
import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="family_data")
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter

public class Family {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long familyId;
	
	private String motherName;
	private String fatherName;
	private String address;
	
	@OneToOne(mappedBy="data",cascade=CascadeType.ALL)
	@JsonBackReference
	private Student studentData;

}
