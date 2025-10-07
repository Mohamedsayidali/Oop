package Oop;

import java.util.Objects;

public class Submission {
    private final CourseContent content;
    private final Student student;
    private final String answerText;

    public Submission(CourseContent content, Student student, String answerText) {
        this.content = Objects.requireNonNull(content);
        this.student = Objects.requireNonNull(student);
        this.answerText = answerText; // can be null
    }

    public CourseContent getContent() { return content; }
    public Student getStudent() { return student; }
    public String getAnswerText() { return answerText; }
}

