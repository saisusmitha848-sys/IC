import java.util.ArrayList;

class Employee {
    int id;
    String name;

    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

class Project {
    String name, duration, status;

    Project(String name, String duration, String status) {
        this.name = name;
        this.duration = duration;
        this.status = status;
    }
}

class Team {
    ArrayList<Employee> members = new ArrayList<>();

    void addEmployee(Employee e) {
        for (Employee x : members) {
            if (x.id == e.id) {
                System.out.println("Already Allocated");
                return;
            }
        }

        members.add(e);
        System.out.println(e.name + " Allocated");
    }
}

class ProjectManager extends Employee {
    Project p;
    Team t;

    ProjectManager(int id, String name, Project p, Team t) {
        super(id, name);
        this.p = p;
        this.t = t;
    }

    void display() {
        System.out.println("Manager: " + name);
        System.out.println("Project: " + p.name);
        System.out.println("Duration: " + p.duration);
        System.out.println("Status: " + p.status);

        for (Employee e : t.members)
            System.out.println(e.id + " " + e.name);
    }
}

class App10 {
    public static void main(String[] args) {
        Project p = new Project("Student System", "3 Months", "Running");

        Team t = new Team();

        Employee e1 = new Employee(101, "Sai");
        Employee e2 = new Employee(102, "Ravi");

        t.addEmployee(e1);
        t.addEmployee(e2);
        t.addEmployee(e1);

        ProjectManager pm = new ProjectManager(1, "Manager", p, t);
        pm.display();
    }
}