package com.example.demo.service;

import java.util.List;

import com.example.demo.entity.School;

public interface SchoolService {
	public List<School> getAllSchool();
	public School addSchool(School school);

}
