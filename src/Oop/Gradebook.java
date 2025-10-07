package Oop;

import java.util.*;

public class Gradebook<T extends Gradable> {
    private final Map<Student, List<Double>> scores = new HashMap<>();

    public void recordScore(Student student, T content, double score) {
        scores.computeIfAbsent(student, k -> new ArrayList<>()).add(score);
    }

    public List<Double> getScores(Student student) {
        return Collections.unmodifiableList(scores.getOrDefault(student, List.of()));
    }

    public double average(Student student) {
        List<Double> list = scores.get(student);
        if (list == null || list.isEmpty()) return 0.0;
        double sum = 0.0;
        for (double d : list) sum += d;
        double avg = sum / list.size();
        return Math.round(avg * 10.0) / 10.0;
    }
}

