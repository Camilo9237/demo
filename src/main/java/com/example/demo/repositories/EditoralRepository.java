package com.example.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.Editorial;

@Repository
public interface EditoralRepository extends JpaRepository<Editorial, Long> {
    
        
}


