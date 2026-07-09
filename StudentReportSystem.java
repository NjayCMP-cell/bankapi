interface Reportable {
    void generateReport();
}
enum Grade {
    A, B, C, D, F
}
public class StudentReportSystem {
    public static void main(String[] args) {
       Student s1 = new Student("Nelson", 85);
       Student s2 = new Student("Asagwara", 65);
       Student s3 = new Student("Ekene ", 45);

       ReportGenerator<Student> report = new ReportGenerator<>();

       report.printReport(s1);

       java.util.List<Student> students = new java.util.ArrayList<>();
       students.add(s1);
       students.add(s2);
       students.add(s3);
       report.printAll(students);

       s1.generateReport();
       s2.generateReport();
    }
}

class Student implements Reportable {
    String name;
    int score;
    Grade grade;

    Student(String name, int score) {
        this.name = name;
        this.score = score;
        this.grade = calculateGrade(score);
    }

    static Grade calculateGrade(int score) {
        if (score >= 70) {
            return Grade.A;
        } else if (score >= 60) {
            return Grade.B;
        } else if (score >= 50) {
            return Grade.C;
        } else if (score >= 40) {
            return Grade.D;
        } else {
            return Grade.F;
        }
       
    }
    public void generateReport() {
        System.out.println("Student: " + name);
        System.out.println("Score:" + score);
        System.out.println("Grade: " + grade);
    }
}

class ReportGenerator<T extends Reportable > {

    void printReport(T item) {
        item.generateReport();
    }
    void printAll(java.util.List<T> items) {
        for (T item : items) {
            item.generateReport();
        }
    }
}