// RegularStudent.java
// A normal student type. Does not modify grading rules.

public class RegularStudent extends Student {

    public RegularStudent(String id, String name) {
        super(id, name);    // call Student constructor
    }

    @Override
    public double getAverageGrade() {
        // Regular students: normal average
        return getAverageGradeRaw();   // uses regular average
    }
}
