import java.util.ArrayList;

class MenuItem {
    String name;
    double price;

    MenuItem(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

class Customer {
    String name;

    Customer(String name) {
        this.name = name;
    }
}

class Order {
    ArrayList<MenuItem> items = new ArrayList<>();

    void addItem(MenuItem m) {
        items.add(m);
    }

    double total() {
        double sum = 0;

        for (MenuItem m : items)
            sum += m.price;

        if (sum >= 500)
            sum = sum - (sum * 0.10);

        return sum;
    }
}

class Restaurant {
    void display(Customer c, Order o) {
        System.out.println("Customer: " + c.name);

        for (MenuItem m : o.items)
            System.out.println(m.name + " " + m.price);

        System.out.println("Final Bill: " + o.total());
    }
}

class App8 {
    public static void main(String[] args) {
        Customer c = new Customer("Sai");

        MenuItem m1 = new MenuItem("Pizza", 300);
        MenuItem m2 = new MenuItem("Burger", 250);

        Order o = new Order();
        o.addItem(m1);
        o.addItem(m2);

        Restaurant r = new Restaurant();
        r.display(c, o);
    }
}