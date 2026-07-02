package com.scm.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.scm.entities.Feedback;

public interface FeedbackRepo extends JpaRepository<Feedback, Long>{

}