class Book {
    int id;
    String name;
    boolean available = true;

    Book(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

class Member {
    String name;

    Member(String name) {
        this.name = name;
    }

    void borrow(Book b) {
        if (b.available) {
            b.available = false;
            System.out.println(name + " borrowed " + b.name);
        } else {
            System.out.println("Book already issued");
        }
    }

    void returnBook(Book b) {
        b.available = true;
        System.out.println(name + " returned " + b.name);
    }
}

class Library {
    Book b;

    Library(Book b) {
        this.b = b;
    }

    void display() {
        System.out.println("Book: " + b.name);
        System.out.println(b.available ? "Available" : "Issued");
    }
}

class App6 {
    public static void main(String[] args) {
        Book b = new Book(101, "Java Programming");
        Member m = new Member("Sai");
        Library l = new Library(b);

        l.display();
        m.borrow(b);
        m.borrow(b);
        l.display();
        m.returnBook(b);
        l.display();
    }
}