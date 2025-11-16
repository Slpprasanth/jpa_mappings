package com.example.demo.serviceImp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.School;
import com.example.demo.repository.SchoolRepo;
import com.example.demo.service.SchoolService;

@Service
public class SchoolServiceImp implements SchoolService{
	
	@Autowired
	private SchoolRepo schoolRepo;

	@Override
	public List<School> getAllSchool() {
		// TODO Auto-generated method stub
		return schoolRepo.findAll();
	}

	@Override
	public School addSchool(School school) {
		// TODO Auto-generated method stub
		return schoolRepo.save(school);
	}

}
