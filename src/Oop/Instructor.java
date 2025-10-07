package Oop;

public class Instructor extends User{
    public Instructor(String name, String email) {
        super(name, email);
    }


    @Override
    public void notify(String message) {
        System.out.println("[To Instructor] " + getEmail() + getName() + ": " + message);
    }
}
