import java.sql.*;
import java.util.Scanner;

public class LibraryManagement {
    static final String URL = "jdbc:mysql://localhost:3306/librarydb";
    static final String USER = "root"; // your MySQL username
    static final String PASSWORD = "password"; // your MySQL password

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            while (true) {
                System.out.println("\n===== Library Management System =====");
                System.out.println("1. Add Book");
                System.out.println("2. View All Books");
                System.out.println("3. Issue Book");
                System.out.println("4. Return Book");
                System.out.println("5. Exit");
                System.out.print("Enter choice: ");
                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        addBook(con, sc);
                        break;
                    case 2:
                        viewBooks(con);
                        break;
                    case 3:
                        issueBook(con, sc);
                        break;
                    case 4:
                        returnBook(con, sc);
                        break;
                    case 5:
                        con.close();
                        System.out.println("Goodbye!");
                        System.exit(0);
                    default:
                        System.out.println("Invalid choice!");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void addBook(Connection con, Scanner sc) throws SQLException {
        sc.nextLine(); // consume newline
        System.out.print("Enter Book Title: ");
        String title = sc.nextLine();
        System.out.print("Enter Author: ");
        String author = sc.nextLine();

        String sql = "INSERT INTO books (title, author) VALUES (?, ?)";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, title);
        ps.setString(2, author);
        ps.executeUpdate();

        System.out.println("✅ Book added successfully!");
    }

    static void viewBooks(Connection con) throws SQLException {
        Statement stmt = con.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT * FROM books");

        System.out.println("\nID\tTitle\t\tAuthor\t\tStatus");
        System.out.println("----------------------------------------------");
        while (rs.next()) {
            String status = rs.getBoolean("isIssued") ? "Issued" : "Available";
            System.out.printf("%d\t%s\t\t%s\t\t%s\n",
                    rs.getInt("id"),
                    rs.getString("title"),
                    rs.getString("author"),
                    status);
        }
    }

    static void issueBook(Connection con, Scanner sc) throws SQLException {
        System.out.print("Enter Book ID to issue: ");
        int id = sc.nextInt();

        String checkSql = "SELECT * FROM books WHERE id=? AND isIssued=FALSE";
        PreparedStatement checkPs = con.prepareStatement(checkSql);
        checkPs.setInt(1, id);
        ResultSet rs = checkPs.executeQuery();

        if (rs.next()) {
            String sql = "UPDATE books SET isIssued=TRUE WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("✅ Book issued successfully!");
        } else {
            System.out.println("❌ Book not available or already issued!");
        }
    }

    static void returnBook(Connection con, Scanner sc) throws SQLException {
        System.out.print("Enter Book ID to return: ");
        int id = sc.nextInt();

        String sql = "UPDATE books SET isIssued=FALSE WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        int rows = ps.executeUpdate();

        if (rows > 0)
            System.out.println("✅ Book returned successfully!");
        else
            System.out.println("❌ Invalid Book ID!");
    }
}
