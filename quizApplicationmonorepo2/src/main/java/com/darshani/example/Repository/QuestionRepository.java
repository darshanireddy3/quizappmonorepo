package com.darshani.example.Repository;



import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.darshani.example.entities.Question;

@Repository
public interface QuestionRepository extends JpaRepository<Question, Long> {

    @Query(value = "SELECT * FROM question WHERE category = :category AND difficulty_level = :level ORDER BY RAND() LIMIT 5", nativeQuery = true)
    List<Question> findRandomQuestionsByCategoryAndLevel(@Param("category") String category, @Param("level") String level);
}


