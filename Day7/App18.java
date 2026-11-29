import java.sql.*;
import java.util.*;

class Book {
    int id, copies;
    String name, author, category;

    Book(int id, String name, String author, String category, int copies) {
        this.id = id;
        this.name = name;
        this.author = author;
        this.category = category;
        this.copies = copies;
    }

    public String toString() {
        return id + " " + name + " " + author + " " + category + " " + copies;
    }
}

public class App18 {
    public static void main(String[] args) throws Exception {
        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/library", "root", "admin@123");

        ArrayList<Book> books = new ArrayList<>();
        HashSet<String> authors = new HashSet<>();

       
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM books");

        while (rs.next()) {
            Book b = new Book(
                rs.getInt("book_id"),
                rs.getString("book_name"),
                rs.getString("author"),
                rs.getString("category"),
                rs.getInt("available_copies"));

            books.add(b);
            authors.add(b.author);
        }

      
        System.out.println("All Books:");
        for (Book b : books)
            System.out.println(b);

      
        System.out.println("Unique Authors: " + authors);

       
        int searchId = 2;
        for (Book b : books)
            if (b.id == searchId)
                System.out.println("Book Found: " + b);

       
        String category = "Java";
        System.out.println("Books in " + category + ":");
        for (Book b : books)
            if (b.category.equalsIgnoreCase(category))
                System.out.println(b);

       
        int updateId = 2;
        int newCopies = 10;

        PreparedStatement ps = con.prepareStatement(
            "UPDATE books SET available_copies=? WHERE book_id=?");
        ps.setInt(1, newCopies);
        ps.setInt(2, updateId);
        ps.executeUpdate();

        for (Book b : books)
            if (b.id == updateId)
                b.copies = newCopies;

       
        int deleteId = 3;

        ps = con.prepareStatement(
            "DELETE FROM books WHERE book_id=?");
        ps.setInt(1, deleteId);
        ps.executeUpdate();

        books.removeIf(b -> b.id == deleteId);

      
        System.out.println("Final Books:");
        for (Book b : books)
            System.out.println(b);

        System.out.println("Unique Authors: " + authors);

        con.close();
    }
}