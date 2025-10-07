package Oop;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        Course course = new Course("Intro to Java");
        System.out.println("=== Course: " + course.getName() + " ===");


        Instructor instr = new Instructor("Dr. Rivera", "rivera@school.edu");
        Student alice = new Student("Alice", "alice@school.edu");
        Student bob   = new Student("Bob",   "bob@school.edu");
        course.enroll(instr);
        course.enroll(alice);
        course.enroll(bob);

        System.out.println("Roster:");
        for (User u : course.getUsers()) {
            System.out.println(" - " + u.getClass().getSimpleName() + ": " + u.getName());
        }


        Assignment a1 = new Assignment("A1: Classes & Objects", 100);
        Quiz q1 = new Quiz("Q1: OOP Basics", 50, List.of("class", "inheritance", "interface", "polymorphism"));
        course.addContent(a1);
        course.addContent(q1);

        System.out.println("\nContents:");
        for (CourseContent c : course.getContents()) {
            System.out.println(" - " + c.getClass().getSimpleName() + " \"" + c.getTitle() + "\" (" + c.getPoints() + " pts)");
        }


        Submission sA1_Alice = a1.submit(alice,
                "In this assignment I created classes with fields, constructors, and methods. " +
                        "I also practiced encapsulation and basic unit tests.");
        Submission sQ1_Alice = q1.submit(alice,
                "OOP pillars include encapsulation, inheritance, polymorphism, and abstraction. " +
                        "A class defines state/behavior; interfaces define contracts.");

        Submission sA1_Bob = a1.submit(bob,
                "Did the work. Implemented an object and tried some inheritance.");
        Submission sQ1_Bob = q1.submit(bob,
                "class and interface are key. polymorphism is calling the right method at runtime.");


        double gA1_Alice = a1.grade(sA1_Alice);
        double gQ1_Alice = q1.grade(sQ1_Alice);
        double gA1_Bob   = a1.grade(sA1_Bob);
        double gQ1_Bob   = q1.grade(sQ1_Bob);

        System.out.println("\nGrading:");
        System.out.println(" Alice - " + a1.getTitle() + ": " + gA1_Alice + "/" + a1.getPoints());
        System.out.println(" Alice - " + q1.getTitle() + ": " + gQ1_Alice + "/" + q1.getPoints());
        System.out.println(" Bob   - " + a1.getTitle() + ": " + gA1_Bob   + "/" + a1.getPoints());
        System.out.println(" Bob   - " + q1.getTitle() + ": " + gQ1_Bob   + "/" + q1.getPoints());


        Gradebook<CourseContent> gb = new Gradebook<>();
        gb.recordScore(alice, a1, gA1_Alice);
        gb.recordScore(alice, q1, gQ1_Alice);
        gb.recordScore(bob,   a1, gA1_Bob);
        gb.recordScore(bob,   q1, gQ1_Bob);


        reportStudent(alice, gb);
        reportStudent(bob, gb);


        instr.notify("All grades for " + course.getName() + " have been posted.");
    }

    private static void reportStudent(Student s, Gradebook<CourseContent> gb) {
        System.out.println("\nScores for " + s.getName() + ": " + gb.getScores(s));
        double avg = gb.average(s);
        System.out.println("Average for " + s.getName() + ": " + avg);
        s.notify("Your average is " + avg);
    }
}

