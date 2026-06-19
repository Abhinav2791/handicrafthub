package com.example.demo.services;

import java.util.List;

import com.example.demo.models.forartisians;

public interface forartisiansservices {
	public String add(forartisians f); //to add single data
	public List<forartisians>getall(); //to fetch multiple data
	public List<forartisians>adddatas(List<forartisians>f); //to add multiple data
}
