package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.forartisians;

@Repository
public interface forartisiansrepository extends JpaRepository<forartisians, Integer>{

}
