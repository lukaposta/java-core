package gradetracker;

public class Teacher extends Person implements Printable{
    private final String subject;

    public Teacher(String name, String email, String subject) {
        super(name, email);
        this.subject = subject;
    }

    @Override
    public void printInfo() {
        System.out.println(
                "Profesor: " + getName() +
                ", email: " + getEmail() +
                ", predmet: " + subject
        );
    }

    public String getSubject() {
        return subject;
    }
}
