package com.example.demo.services.serviceimplementation;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.forartisians;
import com.example.demo.repository.forartisiansrepository;
import com.example.demo.services.forartisiansservices;


@Service
public class forartisiansimplementation implements forartisiansservices {
	@Autowired
	forartisiansrepository frepo;

	@Override
	public String add(forartisians f) {
		frepo.save(f);
		return "successfully added";
	}

	@Override
	public List<forartisians> getall() {
		return (List<forartisians>) frepo.findAll();
	}

	@Override
	public List<forartisians> adddatas(List<forartisians> f) {
		return (List<forartisians>) 
			frepo.saveAll(f);
	}

}
