package streams;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class StreamDemo {
    public static void main(String[] args) {


        List<ExamResult> results = List.of(
                new ExamResult("Ana", 85),
                new ExamResult("Marko", 42),
                new ExamResult("Ivan", 67),
                new ExamResult("Petra", 91),
                new ExamResult("Luka", 35)
        );

        long totalStudents = results.size();

        long passedStudents = results.stream()
                .filter(result -> result.points() >= 50)
                .count();

        long failedStudents = totalStudents - passedStudents;

        double averageAll = results.stream()
                .mapToInt(ExamResult::points)
                .average()
                .orElse(0.0);

        double averagePassed = results.stream()
                .filter(result -> result.points() >= 50)
                .mapToInt(ExamResult::points)
                .average()
                .orElse(0.0);

        Optional<ExamResult> bestStudent = results.stream()
                .max(Comparator.comparingInt(ExamResult::points));

        List<String> topTwo = results.stream()
                .sorted(Comparator.comparingInt(ExamResult::points).reversed())
                .limit(2)
                .map(ExamResult::studentName)
                .toList();

        System.out.println("Ukupno studenata: " + totalStudents);
        System.out.println("Položilo: " + passedStudents);
        System.out.println("Nije položilo: " + failedStudents);
        System.out.println("Prosjek svih studenata: " + averageAll);
        System.out.println("Prosjek prolaznih studenata: " + averagePassed);
        bestStudent.ifPresent(result ->
                System.out.println("Najbolji student: " + result.studentName() + " (" + result.points() + ")"));
        System.out.println("Top 2: " + topTwo);


        // partitioningBy

        Map<Boolean, List<ExamResult>> studentsByResult = results.stream()
                .collect(Collectors.partitioningBy(result -> result.points() >= 50));

        List<String> passedStudentNames = studentsByResult.get(true).stream()
                .map(ExamResult::studentName)
                .toList();

        List<String> failedStudentNames = studentsByResult.get(false).stream()
                .map(ExamResult::studentName)
                .toList();

        System.out.println("Položili: " + passedStudentNames);
        System.out.println("Nisu položili: " + failedStudentNames);


        // groupingBy

        Map<String, List<ExamResult>> studentsByCategory = results.stream()
                .collect(Collectors.groupingBy(result -> {
                    if (result.points() < 50) {
                        return "PAO";
                    } else if (result.points() < 80) {
                        return "DOBAR";
                    } else {
                        return "ODLICAN";
                    }
                }));

        List<String> failedNames = studentsByCategory.getOrDefault("PAO", List.of())
                .stream()
                .map(ExamResult::studentName)
                .toList();

        List<String> goodNames = studentsByCategory.getOrDefault("DOBAR", List.of())
                .stream()
                .map(ExamResult::studentName)
                .toList();

        List<String> excellentNames = studentsByCategory.getOrDefault("ODLICAN", List.of())
                .stream()
                .map(ExamResult::studentName)
                .toList();

        System.out.println("PAO: " + failedNames);
        System.out.println("DOBAR: " + goodNames);
        System.out.println("ODLICAN: " + excellentNames);


        // counting

        Map<String, Long> categoryCounts = results.stream()
                .collect(Collectors.groupingBy(result -> {
                    if (result.points() < 50) {
                        return "PAO";
                    } else if (result.points() < 80) {
                        return "DOBAR";
                    } else {
                        return "ODLICAN";
                    }
                }, Collectors.counting()));

        System.out.println("PAO: " + categoryCounts.getOrDefault("PAO", 0L));
        System.out.println("DOBAR: " + categoryCounts.getOrDefault("DOBAR", 0L));
        System.out.println("ODLICAN: " + categoryCounts.getOrDefault("ODLICAN", 0L));



        // summingInt

        Map<String, Integer> totalPointsByCategory = results.stream()
                .collect(Collectors.groupingBy(
                        StreamDemo::categorize,
                        Collectors.summingInt(ExamResult::points)
                ));

        System.out.println("PAO: " + totalPointsByCategory.getOrDefault("PAO", 0));
        System.out.println("DOBAR: " + totalPointsByCategory.getOrDefault("DOBAR", 0));
        System.out.println("ODLICAN: " + totalPointsByCategory.getOrDefault("ODLICAN", 0));


        // mapping

        Map<String, List<String>> studentNamesByCategory = results.stream()
                .collect(Collectors.groupingBy(
                        StreamDemo::categorize,
                        Collectors.mapping(ExamResult::studentName, Collectors.toList())
                ));

        System.out.println("PAO: " + studentNamesByCategory.getOrDefault("PAO", List.of()));
        System.out.println("DOBAR: " + studentNamesByCategory.getOrDefault("DOBAR", List.of()));
        System.out.println("ODLICAN: " + studentNamesByCategory.getOrDefault("ODLICAN", List.of()));


        /*

        List<String> passedStudents = results.stream()
                .filter(result -> result.points() >= 50)
                .map(ExamResult::studentName)
                .toList();

        System.out.println(passedStudents);



        List<String> topStudents = results.stream()
                .filter(result -> result.points() >= 50)
                .sorted(Comparator.comparingInt(ExamResult::points).reversed())
                .map(ExamResult::studentName)
                .toList();

        System.out.println(topStudents);




        List<String> topTwoStudents = results.stream()
                .filter(result -> result.points() >= 50)
                .sorted(Comparator.comparingInt(ExamResult::points).reversed())
                .limit(2)
                .map(result -> result.studentName() + " (" + result.points() + " bodova)")
                .toList();

        System.out.println(topTwoStudents);




        Optional<ExamResult> highestScore = results.stream()
                .max(Comparator.comparingInt(ExamResult::points));

        Optional<ExamResult> lowestScore = results.stream()
                .min(Comparator.comparingInt(ExamResult::points));

        highestScore.ifPresent(result ->
                System.out.println("Najviše bodova: " + result.studentName() + " (" + result.points() + ")"));
        lowestScore.ifPresent(result ->
                System.out.println("Najmanje bodova: " + result.studentName() + " (" + result.points() + ")"));




        double averageScore = results.stream()
                .mapToInt(ExamResult::points)
                .average()
                .orElse(0.0);

        System.out.println("Prosječan broj bodova: " + averageScore);

         */










        /*List<Integer> scores = List.of(23, 50, 76, 41, 90, 49, 76, 50, 90);

        System.out.println("filter");
        scores.stream()
                .filter(n -> n >= 50)
                .forEach(n -> System.out.println(n));

        System.out.println("\nmap");
        scores.stream()
                .filter(n -> n >= 50)
                .map(n -> n + 5)
                .forEach(System.out::println);

        System.out.println("\nsort i toList");
        List<Integer> passedScores = scores.stream()
                .filter(n -> n >= 50)
                .sorted()
                .toList();

        System.out.println(passedScores);

        System.out.println("\ndistinct");
        List<Integer> uniquePassedScores = scores.stream()

                .filter(n -> n >= 50)
                .distinct()
                .sorted()
                .toList();

        System.out.println(uniquePassedScores);

        System.out.println("\ncount");
        long count = scores.stream()
                .filter(n -> n >= 50)
                .distinct()
                .count();

        System.out.println(count);


        System.out.println("\nreduce");
        int totalPoints = scores.stream()
                .filter(n -> n >= 50)
                .distinct()
                .reduce(0, (total, n) -> total + n);
        //      .reduce(0, Integer::sum);

        System.out.println(totalPoints);

        System.out.println("\nmatch");
        boolean hasPerfectScore = scores.stream()
                                        .anyMatch(n -> n == 100);
        boolean allPassed = scores.stream()
                                    .allMatch(n -> n >= 50);
        boolean noneNegative = scores.stream()
                                        .noneMatch(n -> n < 0);

        System.out.println(hasPerfectScore);
        System.out.println(allPassed);
        System.out.println(noneNegative);

        // OPTIONAL

        System.out.println("\noptional");

        Optional<Integer> firstExcellentScore = scores.stream()
                .filter(n -> n >= 90)
                .findFirst();

        Optional<Integer> firstPerfectScore = scores.stream()
                .filter(n -> n == 100)
                .findFirst();

        System.out.println(firstExcellentScore.orElse(-1));
        System.out.println(firstPerfectScore.orElse(-1));

        firstExcellentScore.ifPresent(score ->
                System.out.println("Odlican rezultat: " + score));
        firstPerfectScore.ifPresent(score ->
                System.out.println("Savrsen rezultat: " + score));


        // orElseGet

        int excellentScore = firstExcellentScore.orElseGet(() -> {
            System.out.println("Koristim zamjensku vrijednost");
            return -1;
        });

        int perfectScore = firstPerfectScore.orElseGet(() -> {
            System.out.println("Koristim zamjensku vrijednost");
            return -1;
        });

        System.out.println(excellentScore);
        System.out.println(perfectScore);


        // orElseThrow
        System.out.println("\norElseThrow");
        System.out.println(firstExcellentScore.orElseThrow());

        try {
            int requiredPerfectScore = firstPerfectScore.orElseThrow(
                    () -> new IllegalArgumentException("Savrsen rezultat nije pronaden!"));
            System.out.println(requiredPerfectScore);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

         */
    }

    private static String categorize(ExamResult result) {
        if (result.points() < 50) {
            return "PAO";
        } else if (result.points() < 80) {
            return "DOBAR";
        } else {
            return "ODLICAN";
        }
    }
}
