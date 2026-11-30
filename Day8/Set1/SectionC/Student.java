class Student {
    private int studentId;
    private String studentName;
    private double marks;

    Student(int studentId, String studentName, double marks) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.marks = marks;
    }
    public int getStudentId() {
        return studentId;
    }
    public String getStudentName() {
        return studentName;
    }
    public double getMarks() {
        return marks;
    }
    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }
    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }
    public void setMarks(double marks) {
        this.marks = marks;
    }
    public void displayDetails() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + studentName);
        System.out.println("Marks: " + marks);
    }
    public static void main(String[] args) {

        Student s1 = new Student(01, "Susmitha", 92.5);

        s1.displayDetails();
    }
}