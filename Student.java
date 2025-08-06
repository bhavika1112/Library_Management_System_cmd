import java.sql.*;
import java.util.*;

class Student {
    String db = "library_management_system";
    Connection conn;
    Scanner sc; 
    Student() {
        conn = DBConnect.dbConnect(db);
        sc = new Scanner(System.in); 
        System.out.println("Connected to the database: " + conn);
    }

    public void issueBook(int student_id) {
        System.out.print("Enter Book ID to issue: ");
        if (!sc.hasNextInt()) 
        {
            System.out.println("Invalid Book ID. Please enter a number.");
            sc.next(); 
            return;
        }
        int bookId = sc.nextInt();
        java.sql.Date borrowDate = new java.sql.Date(System.currentTimeMillis());

        // 14-day return
        Calendar cal = Calendar.getInstance();
        cal.setTime(borrowDate);
        cal.add(Calendar.DAY_OF_MONTH, 14);
        java.sql.Date returnDate = new java.sql.Date(cal.getTimeInMillis());

        try {
            String checkBookSql = "SELECT quantity FROM book WHERE book_id = " + bookId;
            Statement checkBookStmt = conn.createStatement();
            ResultSet rs = checkBookStmt.executeQuery(checkBookSql);
            if (rs.next()) {
                int quantity = rs.getInt("quantity");
                if (quantity > 0) {
                    // Issue the book
                    String issueSql = "INSERT INTO borrowing (student_id, book_id, borrow_date, return_date) VALUES (" +
                            student_id + ", " + bookId + ", '" + borrowDate + "', '" + returnDate + "')";
                    Statement issueStmt = conn.createStatement();
                    issueStmt.executeUpdate(issueSql);

                    // Decrease the quantity of the book
                    String updateQuantitySql = "UPDATE book SET quantity = quantity - 1 WHERE book_id = " + bookId;
                    Statement updateQuantityStmt = conn.createStatement();
                    updateQuantityStmt.executeUpdate(updateQuantitySql);

                    System.out.println("Book issued successfully! Return by: " + returnDate);
                } else {
                    System.out.println("Book is out of stock.");
                }
            }
        } catch (SQLException e) {
            System.out.println("Error issuing book: " + e);
        }
    }
    public void returnBook(int student_id) {
        System.out.print("Enter Book ID to return: ");
        if (!sc.hasNextInt()) {
            System.out.println("Invalid Book ID. Please enter a number.");
            sc.next(); 
            return;
        }
        int bookId = sc.nextInt();
        try {
            // if the student has borrowed this book
            String checkBorrowSql = "SELECT * FROM borrowing WHERE student_id = " + student_id + " AND book_id = " + bookId;
            Statement checkBorrowStmt = conn.createStatement();
            ResultSet rs = checkBorrowStmt.executeQuery(checkBorrowSql);

            if (rs.next()) {
                // Return the book
                String returnSql = "DELETE FROM borrowing WHERE student_id = " + student_id + " AND book_id = " + bookId;
                Statement returnStmt = conn.createStatement();
                returnStmt.executeUpdate(returnSql);

                // Increase the quantity of the book
                String updateQuantitySql = "UPDATE book SET quantity = quantity + 1 WHERE book_id = " + bookId;
                Statement updateQuantityStmt = conn.createStatement();
                updateQuantityStmt.executeUpdate(updateQuantitySql);
                System.out.println("Book returned successfully!");
            } else {
                System.out.println("No record of borrowing this book.");
            }
        } catch (SQLException e) {
            System.out.println("Error returning book: " + e);
        }
    }
   public void viewBookStatus(int student_id) {
    try {
        //concatenating student_id into the string
        String sql = "SELECT b.book_id, bk.title, b.borrow_date, b.return_date " +
                     "FROM borrowing b JOIN book bk ON b.book_id = bk.book_id " +
                     "WHERE b.student_id = " + student_id;
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);

        System.out.println("\nBorrowed Books:");
        System.out.printf("%-10s | %-30s | %-15s | %-15s%n", "Book ID", "Title", "Borrow Date", "Return Date");
        System.out.println("--------------------------------------------------------------");
        while (rs.next()) {
            int bookId = rs.getInt("book_id");
            String title = rs.getString("title");
            java.sql.Date borrowDate = rs.getDate("borrow_date");
            java.sql.Date returnDate = rs.getDate("return_date");
            System.out.printf("%-10d | %-30s | %-15s | %-15s%n", bookId, title, borrowDate, returnDate);
        }
    } catch (SQLException e) {
        System.out.println("Error retrieving book status: " + e);
    }
}
    public void studentCallMe() {
        int studentId = 1;
        int choice;

        while (true) {
            System.out.println("\nStudent Menu:");
            System.out.println("1. Issue Book");
            System.out.println("2. Return Book");
            System.out.println("3. View Book Status");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    this.issueBook(studentId);
                    break;
                case 2:
                    this.returnBook(studentId);
                    break;
                case 3:
                    this.viewBookStatus(studentId);
                    break;
                case 4:
                    System.out.println("Exiting Student Menu.");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        }
    }

    public static void main(String[] args) {
        new DBConnect();
        Student student = new Student();
        student.studentCallMe();
    }
}
