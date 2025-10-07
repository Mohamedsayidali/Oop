package Oop;

import java.util.*;

public class Quiz extends CourseContent implements Submittable {
    private final Set<String> keywords;

    public Quiz(String title, int points, Collection<String> keywords) {
        super(title, points);
        this.keywords = new HashSet<>();
        if (keywords != null) {
            for (String k : keywords) {
                if (k != null && !k.isBlank()) this.keywords.add(k.toLowerCase());
            }
        }
    }

    @Override
    public Submission submit(Student s, String answerText) {
        return new Submission(this, s, answerText);
    }

    // Rule: split points evenly across keywords; earn a slice for each keyword present.
    @Override
    public double grade(Submission sub) {
        if (keywords.isEmpty()) return 0.0;
        String ans = Optional.ofNullable(sub.getAnswerText()).orElse("").toLowerCase();
        int matched = 0;
        for (String k : keywords) {
            if (ans.contains(k)) matched++;
        }
        double raw = (matched / (double) keywords.size()) * getPoints();
        return Math.round(raw * 10.0) / 10.0;
    }
}

