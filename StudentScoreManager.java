import java.util.Map;
import java.util.TreeMap;

public class StudentScoreManager {

    private TreeMap<String, Integer> studentScores;

    // Constructor
    public StudentScoreManager() {
        studentScores = new TreeMap<>();
    }

    // Add or update a student's score
    public void addOrUpdateScore(String name, int score) {
        studentScores.put(name, score);
        System.out.println("Score updated for " + name + ": " + score);
    }

    // Remove a student's record
    public void removeStudent(String name) {
        if (studentScores.remove(name) != null) {
            System.out.println(name + " removed successfully.");
        } else {
            System.out.println(name + " not found.");
        }
    }

    // Retrieve a student's score
    public Integer getScore(String name) {
        return studentScores.get(name);
    }

    // Display all students in sorted order
    public void displayAllStudents() {
        if (studentScores.isEmpty()) {
            System.out.println("No student records available.");
            return;
        }

        System.out.println("Student Records:");
        for (Map.Entry<String, Integer> entry : studentScores.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }

    // Display students within a lexicographical range
    public void displayStudentsInRange(String start, String end) {
        System.out.println("Students from \"" + start +
                "\" to \"" + end + "\":");

        TreeMap<String, Integer> rangeMap =
                new TreeMap<>(studentScores.subMap(start, true, end, true));

        if (rangeMap.isEmpty()) {
            System.out.println("No students found in this range.");
            return;
        }

        for (Map.Entry<String, Integer> entry : rangeMap.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }

    // Test the program
    public static void main(String[] args) {

        StudentScoreManager manager = new StudentScoreManager();

        manager.addOrUpdateScore("Alice", 85);
        manager.addOrUpdateScore("Bob", 92);
        manager.addOrUpdateScore("Charlie", 78);
        manager.addOrUpdateScore("David", 88);
        manager.addOrUpdateScore("Eva", 95);

        System.out.println("\nAll Students:");
        manager.displayAllStudents();

        System.out.println("\nScore of Bob:");
        System.out.println(manager.getScore("Bob"));

        System.out.println();
        manager.displayStudentsInRange("B", "D");

        System.out.println();
        manager.removeStudent("Charlie");

        System.out.println("\nUpdated Student Records:");
        manager.displayAllStudents();
    }
}