abstract class Insurance {
    String name;
    double amount;

    Insurance(String name, double amount) {
        this.name = name;
        this.amount = amount;
    }

    abstract double calculatePremium();

    void display() {
        System.out.println(name + " Premium: " +
                           calculatePremium());
    }
}

class CarInsurance extends Insurance {
    CarInsurance(String n, double a) {
        super(n, a);
    }

    double calculatePremium() {
        return amount * 0.05;
    }
}

class BikeInsurance extends Insurance {
    BikeInsurance(String n, double a) {
        super(n, a);
    }

    double calculatePremium() {
        return amount * 0.03;
    }
}

class HealthInsurance extends Insurance {
    HealthInsurance(String n, double a) {
        super(n, a);
    }

    double calculatePremium() {
        return amount * 0.08;
    }
}

class App9 {
    public static void main(String[] args) {
        Insurance i;

        i = new CarInsurance("Car", 500000);
        i.display();

        i = new BikeInsurance("Bike", 100000);
        i.display();

        i = new HealthInsurance("Health", 200000);
        i.display();
    }
}
