import java.io.*;
import java.util.*;
import java.util.stream.*;

public class task2 {   // Must match the file name


    public static ArrayList<Student> loadStudents(String filename) {
        ArrayList<Student> students = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    String name = parts[0].trim();
                    String surname = parts[1].trim();
                    int score = Integer.parseInt(parts[2].trim());
                    students.add(new Student(name, surname, score));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return students;
    }

    public static void main(String[] args) {

        ArrayList<Student> students = loadStudents("C:\\Users\\imamh\\OneDrive\\Desktop\\studentsEN.txt");



        System.out.println("Students with grade 5:");
        students.stream()
                .filter(s -> s.getScore() == 5)
                .forEach(System.out::println);


        OptionalDouble avg = students.stream()
                .mapToInt(Student::getScore)
                .average();
        if (avg.isPresent()) {
            System.out.println("Average score: " + avg.getAsDouble());
        } else {
            System.out.println("No students to calculate average.");
        }


        long count = students.stream()
                .filter(s -> s.getScore() == 5)
                .count();
        System.out.println("Number of students with grade 5: " + count);
    }
}
