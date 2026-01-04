public class ReportGenerator {

    public static void generateReport(StudentGrade[] students, int count, String[] subjects) {
        System.out.println("\n=== PERFORMANCE REPORT ===");
        System.out.println("Total Students: " + count);

        if (count == 0) {
            System.out.println("No data available!");
            return;
        }

        // Subject Averages
        System.out.println("\n📊 SUBJECT AVERAGES:");
        for (int s = 0; s < subjects.length; s++) {
            double sum = 0;
            for (int i = 0; i < count; i++) {
                sum += students[i].getMarks()[s];
            }
            System.out.printf("• %s: %.2f\n", subjects[s], sum / count);
        }

        // Grade Distribution
        int a=0,b=0,c=0,d=0,f=0;
        for (int i = 0; i < count; i++) {
            double avg = GradeCalculator.calculateAverage(students[i].getMarks());
            String g = GradeCalculator.getGrade(avg);
            switch (g) {
                case "A+": case "A": a++; break;
                case "B": b++; break;
                case "C": c++; break;
                case "D": d++; break;
                default: f++;
            }
        }

        System.out.println("\n📈 GRADE DISTRIBUTION:");
        System.out.println("• A Grade: " + a);
        System.out.println("• B Grade: " + b);
        System.out.println("• C Grade: " + c);
        System.out.println("• D Grade: " + d);
        System.out.println("• F Grade: " + f);
    }
}
