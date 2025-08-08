package com.darshani.example.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.darshani.example.entities.Quiz;

public interface QuizRepository extends JpaRepository<Quiz, Long> {

	
    
}
