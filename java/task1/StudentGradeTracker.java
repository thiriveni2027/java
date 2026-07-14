import java.util.ArrayList;
import java.util.Scanner;

// ---------- Student class ----------
class Student {
    String name;
    ArrayList<Double> grades;

    Student(String name) {
        this.name = name;
        this.grades = new ArrayList<>();
    }

    void addGrade(double grade) {
        grades.add(grade);
    }

    double getAverage() {
        if (grades.isEmpty()) return 0;
        double sum = 0;
        for (double g : grades) sum += g;
        return sum / grades.size();
    }

    double getHighest() {
        double max = grades.get(0);
        for (double g : grades) if (g > max) max = g;
        return max;
    }

    double getLowest() {
        double min = grades.get(0);
        for (double g : grades) if (g < min) min = g;
        return min;
    }

    void printSummary() {
        System.out.printf("Name: %-15s Average: %-6.2f Highest: %-6.2f Lowest: %-6.2f%n",
                name, getAverage(), getHighest(), getLowest());
    }
}

// ---------- Main Program ----------
public class StudentGradeTracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.print("Enter number of students: ");
        int n = Integer.parseInt(sc.nextLine().trim());

        for (int i = 0; i < n; i++) {
            System.out.print("\nEnter name of student " + (i + 1) + ": ");
            String name = sc.nextLine();
            Student s = new Student(name);

            System.out.print("Enter number of subjects/grades for " + name + ": ");
            int g = Integer.parseInt(sc.nextLine().trim());

            for (int j = 0; j < g; j++) {
                System.out.print("  Enter grade " + (j + 1) + ": ");
                double grade = Double.parseDouble(sc.nextLine().trim());
                s.addGrade(grade);
            }
            students.add(s);
        }

        System.out.println("\n===== STUDENT SUMMARY REPORT =====");
        for (Student s : students) {
            s.printSummary();
        }

        // Overall class stats
        double classTotal = 0;
        int gradeCount = 0;
        for (Student s : students) {
            for (double g : s.grades) {
                classTotal += g;
                gradeCount++;
            }
        }
        if (gradeCount > 0) {
            System.out.printf("%nClass Average (all grades): %.2f%n", classTotal / gradeCount);
        }

        sc.close();
    }
}
