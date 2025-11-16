package com.example.demo.serviceImp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Family;
import com.example.demo.repository.FamilyRepo;
import com.example.demo.service.FamilyService;

@Service
public class FamilyServiceImp implements FamilyService{
	
	@Autowired
	private FamilyRepo familyRepo;

	@Override
	public List<Family> getAllFamily() {
		// TODO Auto-generated method stub
		return familyRepo.findAll();
	}

	@Override
	public Family addFamily(Family family) {
		// TODO Auto-generated method stub
		return familyRepo.save(family);
	}

}
