package Oop;

public class Student extends User{
    public Student(String name, String email) {
        super(name, email);
    }

    @Override
    public void notify(String message) {
        System.out.println("[To Students] " + getName() + ": " + message);
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Student)) return false;
        Student others = (Student) o;
        return this.getEmail().equalsIgnoreCase(others.getEmail());
    }

    @Override
    public int hashCode() {
        return getEmail().toLowerCase().hashCode();
    }
}
