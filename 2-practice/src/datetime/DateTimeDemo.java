package datetime;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Period;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class DateTimeDemo {
    public static void main(String[] args) {

        LocalDate startDate = LocalDate.of(2026, 10, 14);
        LocalDate examDate = startDate.plusDays(20);
        LocalDate reminderDate = examDate.minusDays(5);

        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy.");
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy. HH:mm");

        System.out.println("Početni datum: " + startDate.format(dateFormatter));
        System.out.println("Datum ispita: " + examDate.format(dateFormatter));
        System.out.println("Datum podsjetnika: " + reminderDate.format(dateFormatter));
        System.out.println("Podsjetnik dolazi prije ispita: " + reminderDate.isBefore(examDate));
        System.out.println("Dan ispita: " + examDate.getDayOfWeek());

        LocalTime startTime = LocalTime.of(9, 30);
        LocalDateTime examStart = LocalDateTime.of(examDate, startTime);
        LocalDateTime examEnd = examStart.plusMinutes(90);

        System.out.println("Početak ispita: " + examStart.format(dateTimeFormatter));
        System.out.println("Kraj ispita: " + examEnd.format(dateTimeFormatter));
        System.out.println("Kraj dolazi nakon početka: " + examEnd.isAfter(examStart));

        Duration examDuration = Duration.between(examStart, examEnd);
        Period preparationPeriod = Period.between(startDate, examDate);

        System.out.println("Trajanje ispita: " + examDuration.toMinutes() + " minuta");
        System.out.println("Razdoblje pripreme: " + preparationPeriod);

        String newExamDateInput = "05.11.2026.";

        try {
            LocalDate newExamDate = LocalDate.parse(newExamDateInput, dateFormatter);

            System.out.println("Novi datum ispita: " + newExamDate.format(dateFormatter));
            System.out.println("Ispit je pomaknut na kasniji datum: " + newExamDate.isAfter(examDate));
        } catch (DateTimeParseException e) {
            System.out.println("Neispravan format datuma! Koristi dd.MM.yyyy.");
        }

        Instant currentInstant = Instant.now();
        ZonedDateTime zagrebTime = currentInstant.atZone(ZoneId.of("Europe/Zagreb"));
        ZonedDateTime newYorkTime = currentInstant.atZone(ZoneId.of("America/New_York"));

        System.out.println("Trenutačni trenutak: " + currentInstant);
        System.out.println("Vrijeme u Zagrebu: " + zagrebTime);
        System.out.println("Vrijeme u New Yorku: " + newYorkTime);

        ZonedDateTime meetingInZagreb = examStart.atZone(ZoneId.of("Europe/Zagreb"));
        ZonedDateTime meetingInNewYork = meetingInZagreb.withZoneSameInstant(ZoneId.of("America/New_York"));

        System.out.println("Sastanak u Zagrebu: " + meetingInZagreb.toLocalDateTime());
        System.out.println("Sastanak u New Yorku: " + meetingInNewYork.toLocalDateTime());
        System.out.println("Isti trenutak: " + meetingInZagreb.toInstant().equals(meetingInNewYork.toInstant()));
    }
}
