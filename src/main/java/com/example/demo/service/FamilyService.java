package com.example.demo.service;

import java.util.List;

import com.example.demo.entity.Family;

public interface FamilyService {
	public List<Family> getAllFamily();
	public Family addFamily(Family family);
}
