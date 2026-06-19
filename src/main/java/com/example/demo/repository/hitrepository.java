package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.hit;
@Repository
public interface hitrepository extends JpaRepository<hit, Integer> {

	hit findBydescription(String description);


}
