class Employee {
    int id;
    String name, dept;

    Employee(int id, String name, String dept) {
        this.id = id;
        this.name = name;
        this.dept = dept;
    }
}

class TeachingStaff extends Employee {
    String subject;
    int hours;

    TeachingStaff(int id, String name, String dept,
                  String subject, int hours) {
        super(id, name, dept);
        this.subject = subject;
        this.hours = hours;
    }

    void display() {
        System.out.println(id + " " + name + " " + dept);
        System.out.println("Subject: " + subject);
        System.out.println("Salary: " + (hours * 500));
    }
}

class NonTeachingStaff extends Employee {
    String role;
    int hours;

    NonTeachingStaff(int id, String name, String dept,
                     String role, int hours) {
        super(id, name, dept);
        this.role = role;
        this.hours = hours;
    }

    void display() {
        System.out.println(id + " " + name + " " + dept);
        System.out.println("Role: " + role);
        System.out.println("Salary: " + (hours * 200));
    }
}

class App2 {
    public static void main(String[] args) {
        TeachingStaff t = new TeachingStaff(
            101, "Sai", "CSE", "Java", 20);

        NonTeachingStaff n = new NonTeachingStaff(
            102, "Ravi", "Admin", "Clerk", 30);

        t.display();
        n.display();
    }
}