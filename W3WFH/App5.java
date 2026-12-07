abstract class Attendance {

    abstract int calculateWorkingHours();

    void displayAttendance() {
        System.out.println("Working Hours: " +
                           calculateWorkingHours());
    }
}

class OfficeAttendance extends Attendance {
    int login, logout;

    OfficeAttendance(int login, int logout) {
        this.login = login;
        this.logout = logout;
    }

    int calculateWorkingHours() {
        return logout - login;
    }
}

class RemoteAttendance extends Attendance {
    int hours;

    RemoteAttendance(int hours) {
        this.hours = hours;
    }

    int calculateWorkingHours() {
        return hours;
    }
}

class App5 {
    public static void main(String[] args) {
        Attendance a = new OfficeAttendance(9, 17);
        Attendance b = new RemoteAttendance(6);

        System.out.println("Office Attendance:");
        a.displayAttendance();

        System.out.println("Remote Attendance:");
        b.displayAttendance();
    }
}
