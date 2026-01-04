import java.util.Scanner;

public class GradeManagementSystem {

    private static final int MAX_STUDENTS = 100;
    private static final int SUBJECT_COUNT = 5;

    private static StudentGrade[] students = new StudentGrade[MAX_STUDENTS];
    private static int studentCount = 0;

    private static final String[] subjects = {
        "Mathematics", "Science", "English", "History", "Computer"
    };

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            System.out.println("\n=== GRADE MANAGEMENT SYSTEM ===");
            System.out.println("1. Add Student Marks");
            System.out.println("2. View All Students");
            System.out.println("3. Calculate Averages");
            System.out.println("4. Generate Report");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = getValidInt(1, 5);

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewStudents();
                case 3 -> showAverages();
                case 4 -> ReportGenerator.generateReport(students, studentCount, subjects);
                case 5 -> {
                    running = false;
                    System.out.println("Thank you for using the system!");
                }
            }
        }
    }

    private static void addStudent() {
        if (studentCount >= MAX_STUDENTS) {
            System.out.println("Student limit reached!");
            return;
        }

        System.out.print("Enter student name: ");
        String name = scanner.nextLine();

        StudentGrade student = new StudentGrade(name, SUBJECT_COUNT);

        for (int i = 0; i < SUBJECT_COUNT; i++) {
            System.out.print(subjects[i] + ": ");
            student.setMark(i, getValidMark());
        }

        students[studentCount++] = student;
        System.out.println("✅ Student added successfully!");
    }

    private static void viewStudents() {
        if (studentCount == 0) {
            System.out.println("No students found!");
            return;
        }

        System.out.printf("%-20s", "Name");
        for (String s : subjects) System.out.printf("%-12s", s);
        System.out.printf("%-10s\n", "Average");

        System.out.println("-".repeat(100));

        for (int i = 0; i < studentCount; i++) {
            StudentGrade st = students[i];
            double avg = GradeCalculator.calculateAverage(st.getMarks());

            System.out.printf("%-20s", st.getName());
            for (double m : st.getMarks()) System.out.printf("%-12.2f", m);
            System.out.printf("%-10.2f\n", avg);
        }
    }

    private static void showAverages() {
        for (int i = 0; i < studentCount; i++) {
            double avg = GradeCalculator.calculateAverage(students[i].getMarks());
            String grade = GradeCalculator.getGrade(avg);
            System.out.printf("%s → Average: %.2f | Grade: %s\n",
                    students[i].getName(), avg, grade);
        }
    }

    private static int getValidInt(int min, int max) {
        while (true) {
            try {
                int value = Integer.parseInt(scanner.nextLine());
                if (value >= min && value <= max) return value;
            } catch (Exception ignored) {}
            System.out.print("Invalid choice, try again: ");
        }
    }

    private static double getValidMark() {
        while (true) {
            try {
                double m = Double.parseDouble(scanner.nextLine());
                if (m >= 0 && m <= 100) return m;
            } catch (Exception ignored) {}
            System.out.print("Enter marks between 0–100: ");
        }
    }
}
