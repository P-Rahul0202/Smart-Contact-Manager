package com.scm.entities;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Feedback {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "feedback_id")
    private Long feedbackId;

    private String subject;

    @Column(length = 2000)
    private String message;

    private Integer rating;

    private LocalDateTime createdAt;

    @ManyToOne
    private User user;
}