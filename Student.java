import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Represents a student with an id, name and a map of course -> score.
 * Fields are private (encapsulation); scores are validated to be 0-100.
 */
public class Student {
    private final int id;
    private String name;
    private final Map<String, Double> grades = new LinkedHashMap<>();

    public Student(int id, String name) {
        this.id = id;
        setName(name);
    }

    // ---------- Getters / Setters ----------
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        this.name = name.trim();
    }

    public Map<String, Double> getGrades() {
        return new LinkedHashMap<>(grades); // copy, so outside code can't modify it
    }

    // ---------- Grade operations ----------
    /** Adds or updates a score for a course. Score must be between 0 and 100. */
    public void addGrade(String course, double score) {
        if (course == null || course.trim().isEmpty()) {
            throw new IllegalArgumentException("Course name cannot be empty.");
        }
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("Score must be between 0 and 100.");
        }
        grades.put(course.trim(), score);
    }

    public boolean hasGrades() {
        return !grades.isEmpty();
    }

    /** Average percentage across all courses (0 if no grades yet). */
    public double getAverage() {
        if (grades.isEmpty()) return 0.0;
        double sum = 0;
        for (double score : grades.values()) {
            sum += score;
        }
        return sum / grades.size();
    }

    /** Converts the average percentage to a 4.0 scale GPA. */
    public double getGpa() {
        double avg = getAverage();
        if (avg >= 90) return 4.0;
        if (avg >= 80) return 3.0;
        if (avg >= 70) return 2.0;
        if (avg >= 60) return 1.0;
        return 0.0;
    }

    public String getLetterGrade() {
        double avg = getAverage();
        if (avg >= 90) return "A";
        if (avg >= 80) return "B";
        if (avg >= 70) return "C";
        if (avg >= 60) return "D";
        return "F";
    }
}
