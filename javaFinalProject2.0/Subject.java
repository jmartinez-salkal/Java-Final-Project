// Subject.java
// This class stores a single subject and the grade for that subject.

public class Subject {
    private String name;  // name of the subject (ex: Math)
    private double grade; // 0 - 100

    public Subject(String name, double grade) {
        this.name = name;
        this.grade = grade; // simple constructor
    }

    public String getName() {
        return name;        // returns the subject name
    }

    public double getGrade() {
        return grade;       // returns the grade
    }

    public void setGrade(double grade) {
        this.grade = grade;
    }

    @Override
    public String toString() {
        return name + ": " + grade;  // used when printing subjects
    }
}
