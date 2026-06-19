package com.example.demo.services.serviceimplementation;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.hit;
import com.example.demo.repository.hitrepository;
import com.example.demo.services.hitservices;
@Service
public class hitimplementation implements hitservices {
	@Autowired
	hitrepository repo;

	@Override
	public String add(hit h) {
		repo.save(h);
		return "successfully added";
	}

	@Override
	public String update(hit h, String description) {
		hit h1 = repo.findBydescription(description);
		h1 = repo.findBydescription(description);
		h1.setDescription(h.getDescription());
		repo.save(h1);
		return "successfully updated";
	}

	@Override
	public hit getbydescription(String description) {
		return repo.findBydescription(description);
	}

	@Override
	public List<hit> getall() {
		return (List<hit>) repo.findAll();

	}

}
