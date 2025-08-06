import java.sql.*;
import java.util.Scanner;
class Login 
{
    String db = "library_management_systbem"; 
    Connection conn = DBConnect.dbConnect(db);
    Scanner sc = new Scanner(System.in);
    Statement stmt = null;
    ResultSet rs = null;
    protected String username, password, name, email, phone;
    boolean flag = false;
    boolean checkAdminExists(String username, String password) 
    {
        try {
            stmt = conn.createStatement();
            String sql = "SELECT * FROM admin WHERE username='" + username + "' AND password='" + password + "'";
            rs = stmt.executeQuery(sql);
            if (rs.next()) {
                flag = true;
                name = rs.getString("name");
                System.out.println("Admin login successful. Welcome, " + name + "!");
            } else {
                System.out.println("Incorrect admin username or password.");
            }
        } catch (SQLException se) {
            se.printStackTrace();
        }return flag;
    }

    boolean checkStudentExists(String student_id, String password) 
    {
        try{
            stmt = conn.createStatement();
            String sql = "SELECT * FROM student WHERE student_id='" + student_id + "' AND password='" + password + "'";
            rs = stmt.executeQuery(sql);
            if (rs.next()) 
            {flag = true;
                name = rs.getString("name");
                System.out.println("Student login successful. Welcome, " + name + "!");}
             else 
            { System.out.println("Incorrect student ID or password.");}
        } catch (SQLException se) 
        {se.printStackTrace();
        }return flag;
    }
    boolean enterAdminLogin() 
    {System.out.println("Admin Login:");
        System.out.print("Username: ");
        username = sc.next();
        System.out.print("Password: ");
        password = sc.next();
        return checkAdminExists(username, password);
    }
    boolean enterStudentLogin() 
    {
        System.out.println("Student Login");
        System.out.print("Student ID: ");
        String student_id = sc.next();
        System.out.print("Password: ");
        password = sc.next();
        return checkStudentExists(student_id, password);
    }
}
class Input extends Login 
{
    String roll_number, department, student_id;
    void newStudent() 
    {Scanner sc = new Scanner(System.in);
        System.out.print("Enter Student ID: ");
        student_id = sc.nextLine();
        System.out.print("Enter Name: ");
        name = sc.nextLine();
        System.out.print("Enter Roll Number: ");
        roll_number = sc.nextLine();
        System.out.print("Enter Email: ");
        email = sc.nextLine();
        System.out.print("Enter Phone Number: ");
        phone = sc.nextLine();
        System.out.print("Enter Department: ");
        department = sc.nextLine();
        System.out.print("Enter Password: ");
        password = sc.nextLine();
        if (student_id.isEmpty() || name.isEmpty() || roll_number.isEmpty() || email.isEmpty() || phone.isEmpty() || department.isEmpty() || password.isEmpty()) 
        {System.out.println("Invalid input. All fields are required.");
        } 
        else 
        {signUpStudent(student_id, name, roll_number, email, phone, department, password); // Register the new student in the database
        }
    }
    void signUpStudent(String student_id, String name, String roll_number, String email, String phone, String department, String password) 
    {
        try {
            stmt = conn.createStatement();
            String sql = "INSERT INTO student (student_id, name, roll_number, email, phone, department, password) VALUES ('" + student_id + "', '" + name + "', '" + roll_number + "', '" + email + "', '" + phone + "', '" + department + "', '" + password + "')";
            stmt.executeUpdate(sql);
            System.out.println("Student signed up successfully!");
        } catch (SQLException se) {
            se.printStackTrace();
        }
    }
    void getNewStudent() 
    {
        System.out.println("Please check your details:");
        System.out.println("Student ID: " + student_id);
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + roll_number);
        System.out.println("Email: " + email);
        System.out.println("Phone Number: " + phone);
        System.out.println("Department: " + department);
    }
    void newAdmin() 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Admin ID: ");
        String admin_id = sc.nextLine();
        System.out.print("Enter Username: ");
        String username = sc.nextLine();
        System.out.print("Enter Password: ");
        String password = sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Email: ");
        String email = sc.nextLine();
        System.out.print("Enter Phone Number: ");
        String phone = sc.nextLine();
        if (admin_id.isEmpty() || username.isEmpty() || password.isEmpty() || name.isEmpty() || email.isEmpty() || phone.isEmpty()) 
        {System.out.println("Invalid input. All fields are required.");
        } else 
        {signUpAdmin(admin_id, username, password, name, email, phone);  // Register the new admin in the database
        }
    }
void signUpAdmin(String admin_id, String username, String password, String name, String email, String phone) 
{
    try 
    { stmt = conn.createStatement();
        String sql = "INSERT INTO admin (admin_id, username, password, name, email, phone) " +
                     "VALUES ('" + admin_id + "', '" + username + "', '" + password + "', '" + name + "', '" + email + "', '" + phone + "')";
        stmt.executeUpdate(sql);
        System.out.println("Admin signed up successfully!");
    } 
    catch (SQLException se) 
    {
        se.printStackTrace();
    }
}
void getNewAdmin(String admin_id, String username, String password, String name, String email, String phone) 
{ System.out.println("Please check your details:");
    System.out.println("Admin ID: " + admin_id);
    System.out.println("Username: " + username);
    System.out.println("Password: " + password);
    System.out.println("Name: " + name);
    System.out.println("Email: " + email);
    System.out.println("Phone Number: " + phone);
}}
public class MainLMS {
public static void main(String[] args) {
    Input obj = new Input();
    Scanner sc = new Scanner(System.in);
    Admin admin = new Admin(); 
    Student student = new Student();
    System.out.println("Welcome to the Library Management System!");
    System.out.println("Enter as a:");
    System.out.println("1. Student");
    System.out.println("2. Admin");
    int user = sc.nextInt();
    sc.nextLine(); 
    if (user == 1) 
    {  
        System.out.println("1. Login");
        System.out.println("2. New Student");
        int action = sc.nextInt();
        sc.nextLine();
        if (action == 1) 
        {
            if (obj.enterStudentLogin()) 
            {System.out.println(""); //successful
                student.studentCallMe(); // This is where the menu appears
            } else 
            {System.out.println("Student login failed.");
            }             
        }   
        else if (action == 2) 
        {   obj.newStudent();
            obj.getNewStudent();
            System.out.println("1. Save");
            System.out.println("2. Reset");
            int choice = sc.nextInt();
            if (choice == 1) 
            {System.out.println("Details saved.");
                student.studentCallMe();
            }  else if (choice == 2) 
            {System.out.println("Details reset.");
                obj.newStudent();
            } else 
            {System.out.println("Invalid Input.");}
        } else 
        { System.out.println("Invalid Input.");}
    }
    if (user == 2) {
        System.out.println("1. Login");
        System.out.println("2. New Admin");
        int action = sc.nextInt();
        sc.nextLine(); 
        if (action == 1) {
            if (obj.enterAdminLogin()) {
                admin.adminCallMe();
            } else {
                System.out.println("Admin login failed.");
            }
        } 
        else if (action == 2) {
            obj.newAdmin();
        } else {
            System.out.println("Invalid action.");}
    } else {
        System.out.println("Invalid Input.");
    }}}