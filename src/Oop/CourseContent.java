package Oop;

import java.util.Objects;

public abstract class CourseContent implements Gradable {
    private final String title;
    private final int points;

    protected CourseContent(String title, int points) {
        if (points <= 0) throw new IllegalArgumentException("points must be > 0");
        this.title = Objects.requireNonNull(title);
        this.points = points;
    }

    public String getTitle() { return title; }
    public int getPoints() { return points; }
}
