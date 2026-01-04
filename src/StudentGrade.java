public class StudentGrade {
    private String name;
    private double[] marks; // marks for subjects

    public StudentGrade(String name, int subjectCount) {
        this.name = name;
        this.marks = new double[subjectCount];
    }

    public String getName() {
        return name;
    }

    public double[] getMarks() {
        return marks;
    }

    public void setMark(int index, double value) {
        marks[index] = value;
    }
}
