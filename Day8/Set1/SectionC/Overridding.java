class Student {
    int studentId;
    String studentName;
    Student(int studentId, String studentName) {
        this.studentId = studentId;
        this.studentName = studentName;
    }
    void displayDetails() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + studentName);
    }
}
class ScholarshipStudent extends Student {
    double scholarshipAmount;
    ScholarshipStudent(int studentId, String studentName, double scholarshipAmount) {
        super(studentId, studentName);
        this.scholarshipAmount = scholarshipAmount;
    }
    @Override
    void displayDetails() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + studentName);
        System.out.println("Scholarship Amount: " + scholarshipAmount);
    }
}
public class Overridding {
    public static void main(String[] args) {

        ScholarshipStudent s1 =
            new ScholarshipStudent(1, "Sai", 35000);

        s1.displayDetails();
    }
}
