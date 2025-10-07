package Oop;

import java.util.*;

public class Course {
    private final String name;
    private final List<User> users = new ArrayList<>();
    private final List<CourseContent> contents = new ArrayList<>();

    public Course(String name) {
        this.name = Objects.requireNonNull(name);
    }

    public String getName() { return name; }

    public void enroll(User u) {
        if (!users.contains(u)) users.add(u);
    }

    public void remove(User u) { users.remove(u); }

    public void addContent(CourseContent c) { contents.add(Objects.requireNonNull(c)); }

    public List<User> getUsers() { return Collections.unmodifiableList(users); }
    public List<CourseContent> getContents() { return Collections.unmodifiableList(contents); }
}

