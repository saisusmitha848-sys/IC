class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

class Doctor extends Person {
    String specialization;

    Doctor(String name, int age, String specialization) {
        super(name, age);
        this.specialization = specialization;
    }
}

class Patient extends Person {
    Patient(String name, int age) {
        super(name, age);
    }
}

class Appointment {
    Doctor d;
    Patient p;
    String date;
    double fee;
    static String bookedDate = "";

    Appointment(Doctor d, Patient p, String date, double fee) {
        this.d = d;
        this.p = p;
        this.date = date;
        this.fee = fee;
    }

    void book() {
        if (bookedDate.equals(date)) {
            System.out.println("Slot Not Available");
        } else {
            bookedDate = date;
            System.out.println("Appointment Booked");
            System.out.println("Doctor: " + d.name);
            System.out.println("Patient: " + p.name);
            System.out.println("Specialization: " + d.specialization);
            System.out.println("Date: " + date);
            System.out.println("Fee: " + fee);
        }
    }
}

class App7 {
    public static void main(String[] args) {
        Doctor d = new Doctor("Ramesh", 40, "Cardiology");
        Patient p1 = new Patient("Sai", 20);
        Patient p2 = new Patient("Ravi", 25);

        Appointment a1 = new Appointment(d, p1, "10-12-2026", 500);
        Appointment a2 = new Appointment(d, p2, "10-12-2026", 500);

        a1.book();
        a2.book();
    }
}