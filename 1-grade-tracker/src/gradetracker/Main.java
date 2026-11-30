package gradetracker;

import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        CourseInfo course = new CourseInfo("PROG1", "Programiranje 1", 6);
        System.out.println(course);


        Map<Integer, Student> students = new HashMap<>();
        Scanner scanner = new Scanner(System.in);
        boolean isRunning = true;

        while (isRunning) {
            System.out.print("------GRADE TRACKER------" +
                    "\n1. Dodaj studenta" +
                    "\n2. Dodaj ocjenu studentu" +
                    "\n3. Ispisi sve studente" +
                    "\n4. Pronadi studenta po ID-u" +
                    "\n5. Promijeni status studenta" +
                    "\n0. Izlaz\n");

            int selection = readInt(scanner, "Odabir: ");

            switch (selection) {
                case 0:
                    System.out.println("Dovidenja!");
                    isRunning = false;
                    break;
                case 1:
                    addStudent(students, scanner);
                    break;
                case 2:
                    addGrade(students, scanner);
                    break;
                case 3:
                    printStudents(students);
                    break;
                case 4:
                    findAndPrintStudent(students, scanner);
                    break;
                case 5:
                    changeStudentStatus(students, scanner);
                    break;
                default:
                    System.out.println("Pogresan unos!");
                    break;
            }
        }

        scanner.close();
    }


    private static int readInt(Scanner scanner, String message) {
        while (true) {
            System.out.print(message);

            try {
                int number = scanner.nextInt();
                scanner.nextLine();
                return number;
            } catch (InputMismatchException e) {
                System.out.println("Moraš unijeti broj.");
                scanner.nextLine();
            }
        }
    }

    private static void addStudent(Map<Integer, Student> students, Scanner scanner) {
        System.out.println("\n" + (students.size() + 1) + ". STUDENT");
        System.out.print("Unesi ime: ");
        String name = scanner.nextLine();
        System.out.print("Unesi email: ");
        String email = scanner.nextLine();
        System.out.print("Unesi grad: ");
        String city = scanner.nextLine();
        System.out.print("Unesi ulicu: ");
        String street = scanner.nextLine();

        Address address = new Address(city, street);
        Student student = new Student(name, email, address);
        students.put(student.getId(), student);
    }

    private static void addGrade(Map<Integer, Student> students, Scanner scanner) {
        if (students.isEmpty()) {
            System.out.println("Nema dodanih studenata.");
            return;
        }

        printStudents(students);

        Student selectedStudent = null;

        while (selectedStudent == null) {
            int studentId = readInt(scanner, "Odaberi studenta prema ID-u: ");

            selectedStudent = students.get(studentId);

            if (selectedStudent == null) {
                System.out.println("Student s tim ID-om ne postoji.");
            }
        }

        while (true) {
            int grade = readInt(scanner, "Unesi ocjenu studentu " + selectedStudent.getName() + ": ");

            try {
                selectedStudent.addGrade(grade);
                break;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        System.out.println("Ocjena je dodana.");
    }

    private static void printStudents(Map<Integer, Student> students) {
        if (students.isEmpty()) {
            System.out.println("Nema dodanih studenata.");
            return;
        }

        System.out.println("Popis studenata:");
        for (Student student : students.values()) {
            printStudent(student);
        }
    }

    private static void findAndPrintStudent(Map<Integer, Student> students, Scanner scanner) {
        if (students.isEmpty()) {
            System.out.println("Nema dodanih studenata.");
            return;
        }

        int studentId = readInt(scanner, "Unesi ID studenta: ");

        Student student = students.get(studentId);

        if (student == null) {
            System.out.println("Student s tim ID-om ne postoji.");
            return;
        }

        printStudent(student);
    }

    private static void changeStudentStatus(Map<Integer, Student> students, Scanner scanner) {
        if (students.isEmpty()) {
            System.out.println("Nema dodanih studenata.");
            return;
        }

        printStudents(students);

        Student student = null;
        while (student == null) {
            int studentId = readInt(scanner, "Odaberi studenta prema ID-u: ");
            student = students.get(studentId);

            if (student == null) {
                System.out.println("Student s tim ID-om ne postoji.");
            }
        }

        System.out.println("1. ACTIVE");
        System.out.println("2. INACTIVE");
        System.out.println("3. GRADUATED");
        int selection = readInt(scanner, "Odaberi status: ");

        switch (selection) {
            case 1:
                student.setStatus(StudentStatus.ACTIVE);
                break;
            case 2:
                student.setStatus(StudentStatus.INACTIVE);
                break;
            case 3:
                student.setStatus(StudentStatus.GRADUATED);
                break;
            default:
                System.out.println("Neispravan status.");
                return;
        }

        System.out.println("Status je promijenjen u " + student.getStatus() + ".");
    }

    private static void printStudent(Student student) {
        System.out.println(
                "ID: " + student.getId() +
                ", ime: " + student.getName() +
                ", status: " + student.getStatus() +
                ", prosjek: " + student.calculateAverage()
        );
    }

}
