
package com.example.examapp.entity;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Result {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne @JoinColumn(name = "user_id")
    private User user;
    private int score;
    private int totalQuestions;
    private LocalDateTime submittedAt;

    // Getters and setters
}