
package com.example.examapp.entity;

import javax.persistence.*;
import java.util.List;

@Entity
public class Question {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String question;
    @Column(columnDefinition = "JSON")
    private String options;  // JSON string
    private int answer;

    // Getters and setters
    public List<String> getOptionsList() {
        // Use Jackson to parse JSON if needed
        return List.of(options.replace("[", "").replace("]", "").split(","));
    }
}
