import java.sql.*;
import java.util.*;
 class Admin 
{
    String db = "library_management_system";
    Connection conn;

    Admin() 
    {
        conn = DBConnect.dbConnect(db);
        System.out.println("conn=" + conn);
    }
    int i;
     public void addBook() 
     {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Book Id: ");
        int BookId = sc.nextInt();  
        sc.nextLine();
        System.out.print("Enter title: ");
        String title = sc.nextLine();
        System.out.print("Enter author: ");
        String author = sc.nextLine();
        System.out.print("Enter publisher: ");
        String publisher = sc.nextLine();
        System.out.print("Enter publication date: ");
        int publication_date = sc.nextInt();
        sc.nextLine(); 
        System.out.print("Enter ISBN: ");
        double isbn = sc.nextDouble();
        sc.nextLine();  
        System.out.print("Enter category: ");
        String category = sc.nextLine();
        System.out.print("Enter Quantity: ");
        int quantity = sc.nextInt();
        sc.nextLine(); 

        try 
        {
            Statement stmt = conn.createStatement();
            String sql = "insert into book(book_id, title, author, publisher, publication_date, isbn, quantity, category) "
                     + "values("+BookId+", '"+title+"', '"+author+"', '"+publisher+"', "+publication_date+", "+isbn+", "+quantity+", '"+category+"')";
            stmt.executeUpdate(sql);
            System.out.println("Book added successfully!");
        }
        catch (SQLException e) 
        {
            System.out.println("Error in sql query"+e);
        }
    }

    public void removeBook() 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter id of the book to remove: ");
        int id = sc.nextInt();
        try 
        {
        Statement stmt=conn.createStatement();
        String sql= "delete from book where book_id= "+id;
        stmt.executeUpdate(sql);
        System.out.println("Book removed successfully");
    }
    catch(SQLException e)
    {
        System.out.println("Error in SQL Query: "+e);
    }
    }
   public void viewDefaulterList() {
    System.out.println("Defaulter List (Students who haven't returned books on time):");
    System.out.printf("%-10s | %-20s | %-15s | %-15s | %-20s | %-20s%n", 
                      "Borrowing ID", "Student ID", "Book ID", "Borrow Date", "Due Date", "Days Overdue");
    System.out.println("----------------------------------------------------------------------------------------");

    try {
        Statement stmt = conn.createStatement();
        String sql = "SELECT b.borrowing_id, b.student_id, b.book_id, b.borrow_date, b.return_date, " +
                     "DATEDIFF(CURDATE(), b.borrow_date) AS days_overdue " +
                     "FROM borrowing b " +
                     "WHERE b.return_date IS NULL " + 
                     "AND DATEDIFF(CURDATE(), b.borrow_date) > 14"; 
        ResultSet rs = stmt.executeQuery(sql);

        // Print each defaulter in a formatted row
        while (rs.next()) {
            int borrowingId = rs.getInt("borrowing_id");
            int studentId = rs.getInt("student_id");
            int bookId = rs.getInt("book_id");
            java.sql.Date borrowDate = rs.getDate("borrow_date");
            int daysOverdue = rs.getInt("days_overdue");

            // Convert java.sql.Date to java.util.Date for date manipulation
            java.util.Date utilBorrowDate = new java.util.Date(borrowDate.getTime());

            Calendar cal = Calendar.getInstance();
            cal.setTime(utilBorrowDate); 
            cal.add(Calendar.DAY_OF_MONTH, 14);
            java.util.Date dueDate = cal.getTime(); 

            System.out.printf("%-10d | %-20d | %-15d | %-15s | %-20s | %-20d%n", 
                              borrowingId, studentId, bookId, utilBorrowDate, dueDate, daysOverdue - 14);
        }
        rs.close();
    } catch (SQLException e) {
        System.out.println("Error in SQL Query: " + e);
    }
}

    public void viewBooks() {
    System.out.println("Available Books:");
    // Print the table header
    System.out.printf("%-10s | %-30s | %-20s | %-20s | %-20s | %-15s | %-10s | %-15s%n", 
                      "Book ID", "Title", "Author", "Publisher", "Publication Date", "ISBN", "Quantity", "Category");
    System.out.println("----------------------------------------------------------------------------------------------------------------");

    try {
        Statement stmt = conn.createStatement();
        String sql = "SELECT * FROM book";
        ResultSet rs = stmt.executeQuery(sql);
        
        while (rs.next()) {
            int id = rs.getInt("book_id");
            String btitle = rs.getString("title");
            String bauthor = rs.getString("author");
            String bpublisher = rs.getString("publisher");
            java.sql.Date pubDate = rs.getDate("publication_date");
            double bisbn = rs.getDouble("isbn");
            int bquantity = rs.getInt("quantity");
            String bcategory = rs.getString("category");

            System.out.printf("%-10d | %-30s | %-20s | %-20s | %-20s | %-15.0f | %-10d | %-15s%n", 
                              id, btitle, bauthor, bpublisher, pubDate, bisbn, bquantity, bcategory);
        }
        rs.close();
    } catch (SQLException e) {
        System.out.println("Error in SQL Query: " + e);
    }
}          
        public void adminCallMe() {
    Scanner sc = new Scanner(System.in);
    int choice;
    while (true) {
        System.out.println("\nAdmin Menu:");
        System.out.println("1. Add Book");
        System.out.println("2. Remove Book");
        System.out.println("3. View Defaulter List");
        System.out.println("4. View Books");
        System.out.println("5. Exit");
        System.out.print("Enter your choice: ");
        choice = sc.nextInt();
        sc.nextLine();
        switch (choice) {
            case 1:
                this.addBook(); 
                break;
            case 2:
                this.removeBook(); 
                break;
            case 3:
                this.viewDefaulterList(); 
                break;
            case 4:
                this.viewBooks();
                break;
            case 5:
                System.out.println("Exiting Admin Menu.");
                System.exit(0);
            default:
                System.out.println("Invalid choice. Please try again.");
                break;
        }
    }
}


    public static void main(String[] args) {
        DBConnect library_management_system = new DBConnect();
        Admin admin = new Admin();

       
    }
}


