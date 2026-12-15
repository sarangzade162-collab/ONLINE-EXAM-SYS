DROP DATABASE online_exam;
CREATE DATABASE online_exam;
USE online_exam;

CREATE TABLE students(
    student_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50),
    seat_no VARCHAR(50) UNIQUE,
    password VARCHAR(50)
);

CREATE TABLE questions(
    question_id INT AUTO_INCREMENT PRIMARY KEY,
    question VARCHAR(255),
    option1 VARCHAR(100),
    option2 VARCHAR(100),
    option3 VARCHAR(100),
    option4 VARCHAR(100),
    answer INT
);

CREATE TABLE results(
    result_id INT AUTO_INCREMENT PRIMARY KEY,
    student_id INT,
    total_questions INT,
    marks INT,
    FOREIGN KEY(student_id) REFERENCES students(student_id)
);

INSERT INTO questions(question,option1,option2,option3,option4,answer)
VALUES
('25% of 1000 = ?','100','250','520','500',2),
('Square root of 144 = ?','10','9','12','14',3),
('Konsi class mei ho tum abhi ?','Java','Web Computing','Ghar pe hn','paisa nhi diya',1),
('public ______ main{ }?','new','class','static','void',2),
('Table ka data delete krne ke liye kya use krte hn?','INSERT','UPDATE','TRUNCATE','DELETE',3);
