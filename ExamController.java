
package com.example.examapp.controller;

import com.example.examapp.entity.*;
import com.example.examapp.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:8080")  // Allow frontend
public class ExamController {

    @Autowired private UserRepository userRepo;
    @Autowired private QuestionRepository questionRepo;
    @Autowired private ResultRepository resultRepo;

    @PostMapping("/login")
    public User login(@RequestBody Map<String, String> body) {
        String username = body.get("username");
        User user = userRepo.findByUsername(username);
        if (user == null) {
            user = new User();
            user.setUsername(username);
            userRepo.save(user);
        }
        return user;
    }

    @GetMapping("/questions")
    public List<Question> getQuestions() {
        return questionRepo.findAll();
    }

    @PostMapping("/submit")
    public String submit(@RequestBody Map<String, Object> body) {
        Long userId = Long.valueOf(body.get("userId").toString());
        List<Integer> answers = (List<Integer>) body.get("answers");
        User user = userRepo.findById(userId).orElse(null);
        List<Question> questions = questionRepo.findAll();
        int score = 0;
        for (int i = 0; i < answers.size(); i++) {
            if (answers.get(i) != null && answers.get(i) == questions.get(i).getAnswer()) {
                score++;
            }
        }
        Result result = new Result();
        result.setUser(user);
        result.setScore(score);
        result.setTotalQuestions(questions.size());
        resultRepo.save(result);
        return "Submitted! Score: " + score + "/" + questions.size();
    }
}