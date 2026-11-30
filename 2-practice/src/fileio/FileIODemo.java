package fileio;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class FileIODemo {
    public static void main(String[] args) {

        Path path = Path.of("exam-results.txt");

        String results = """
                Ana Horvat - 85
                Marko Novak - 92
                Ivan Marić - 76
                Petra Kovač - 95
                """;

        try {
            if (!Files.exists(path)) {
                Files.writeString(path, results);
                System.out.println("Datoteka uspješno spremljena!");
            }
            System.out.println("Putanja: " + path.toAbsolutePath());

            String content = Files.readString(path);
            boolean found = content.lines()
                    .anyMatch(line -> line.equals("Luka Horvat - 88"));

            if (!found) {
                String lineBreak = content.isEmpty() || content.endsWith("\n") || content.endsWith("\r")
                        ? ""
                        : "\n";
                Files.writeString(path, lineBreak + "Luka Horvat - 88\n", StandardOpenOption.APPEND);
            }

            String loadedResults = Files.readString(path);
            System.out.println("Učitani rezultati:");
            System.out.println(loadedResults);

            List<String> studentLines = Files.readAllLines(path);
            List<ExamEntry> students = new ArrayList<>();

            for (String line : studentLines) {
                String[] parts = line.split(" - ", -1);

                if (parts.length != 2 || parts[0].isBlank()) {
                    System.out.println("Upozorenje: preskačem neispravan redak: " + line);
                    continue;
                }

                try {
                    String name = parts[0].trim();
                    int points = Integer.parseInt(parts[1].trim());

                    if (points < 0 || points > 100) {
                        System.out.println("Upozorenje: preskačem redak s bodovima izvan raspona 0–100: " + line);
                        continue;
                    }

                    students.add(new ExamEntry(name, points));
                } catch (NumberFormatException e) {
                    System.out.println("Upozorenje: preskačem redak s neispravnim bodovima: " + line);
                }
            }

            System.out.println("Ukupno studenata: " + students.size());

            boolean ivanExists = students.stream()
                    .anyMatch(student -> student.name().equals("Ivan Marić"));
            System.out.println("Ivan postoji: " + ivanExists);

            students.stream()
                    .filter(student -> student.points() >= 80)
                    .forEach(student -> System.out.println(
                            student.name() + " ima " + student.points() + " bodova"));

            try (Stream<String> lines = Files.lines(path)) {
                long lineCount = lines.count();
                System.out.println("Broj redaka u datoteci: " + lineCount);
            }
        } catch (IOException e) {
            System.out.println("Greška: " + e.getMessage());
        }
    }
}
