package com.example.demo.services;

import java.util.List;

import com.example.demo.models.hit;

public interface hitservices {
	public String add(hit h);

	public String update(hit h, String description);

	public hit getbydescription(String description);

	public List<hit> getall();
}
