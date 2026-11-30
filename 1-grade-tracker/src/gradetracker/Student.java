package gradetracker;

import java.util.ArrayList;
import java.util.List;

public class Student extends Person implements Printable{

    private static int nextId = 1;
    private final int id;
    private final Address address;
    private final List<Integer> gradeList;
    private StudentStatus status;

    public Student(String name, String email, Address address){
        super(name, email);
        this.id = nextId;
        nextId++;
        this.address = address;
        this.gradeList = new ArrayList<>();
        this.status = StudentStatus.ACTIVE;
    }

    @Override
    public void printInfo() {
        System.out.println(this);
    }

    public int getId() {
        return this.id;
    }

    public Address getAddress() {
        return address;
    }

    public StudentStatus getStatus() {
        return status;
    }

    public void setStatus(StudentStatus status) {
        this.status = status;
    }

    public void addGrade(int grade){
        if(grade<1 || grade>5){
            throw new IllegalArgumentException("Ocjena mora biti izmedu 1 i 5.");
        }
        gradeList.add(grade);
    }

    public double calculateAverage() {

        if (gradeList.isEmpty()) return 0.0;

        int sum = 0;
        int size = gradeList.size();

        for (int grade : gradeList) {
            sum += grade;
        }

        return ((double) sum) / size;
    }

    @Override
    public String toString() {
        return "Student: " + getName() +
                ", email: " + getEmail() +
                ", adresa: " + address +
                ", status: " + status +
                ", prosjek: " + calculateAverage();
    }
}
