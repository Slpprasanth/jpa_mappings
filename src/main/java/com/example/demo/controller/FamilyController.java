package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Family;
import com.example.demo.service.FamilyService;

@RestController
@RequestMapping("/api/family")
public class FamilyController {
	
	@Autowired
	private FamilyService familyService;
	
	@GetMapping
	public List<Family> getFamily(){
		return familyService.getAllFamily();
	}
	
	@PostMapping
	public Family addFam(@RequestBody Family family) {
		return familyService.addFamily(family);
	}

}
