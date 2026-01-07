
USE exam_db;

CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL
);

CREATE TABLE questions (
    id INT AUTO_INCREMENT PRIMARY KEY,
    question TEXT NOT NULL,
    options JSON NOT NULL,  -- Stores options as JSON array
    answer INT NOT NULL     -- Index of correct answer
);

CREATE TABLE results (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT,
    score INT,
    total_questions INT,
    submitted_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id)
);

-- Insert sample data
INSERT INTO questions (question, options, answer) VALUES
('What is 2 + 2?', '["3", "4", "5"]', 1),
('Capital of France?', '["London", "Paris", "Berlin"]', 1),
('What is the color of the sky?', '["Blue", "Green", "Red"]', 0);