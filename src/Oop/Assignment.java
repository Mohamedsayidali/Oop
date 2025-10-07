package Oop;

public class Assignment extends CourseContent implements Submittable {
    public Assignment(String title, int points) {
        super(title, points);
    }

    @Override
    public Submission submit(Student s, String answerText) {
        return new Submission(this, s, answerText);
    }


    @Override
    public double grade(Submission sub) {
        String a = sub.getAnswerText();
        int len = (a == null) ? 0 : a.trim().length();
        double ratio = Math.min(1.0, len / 100.0);
        double raw = ratio * getPoints();
        return Math.round(raw * 10.0) / 10.0;
    }
}
