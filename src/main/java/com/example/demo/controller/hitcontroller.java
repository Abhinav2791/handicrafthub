package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.hit;
import com.example.demo.services.hitservices;

@RestController
@RequestMapping("/api/v1")
@Controller
public class hitcontroller {
@Autowired
hitservices service;

@PostMapping("/hit")
public String add(@RequestBody hit h) {
	return service.add(h);
}

@GetMapping("/hitdatas")
public List<hit>getall(){
	return service.getall();
}

@PutMapping("/hitupdate{description}")
public String update(@RequestBody hit h,@PathVariable String description) {
	return service.update(h, description);
}

@GetMapping("/hitdata/{description}")
public hit getbydescription(@PathVariable String description) {
	return service.getbydescription(description);
}
}
