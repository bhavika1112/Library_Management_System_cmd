//STEP 1. Import required packages
import java.sql.*;
class DBConnect {
   static Connection dbConnect(String db)
   {
   // JDBC driver name and database URL
   String JDBC_DRIVER = "com.mysql.jdbc.Driver";  
   String DB_URL = "jdbc:mysql://localhost/"+db;
  
   //  Database credentials
   String USER = "root";
   String PASS = "";
   
   Connection conn = null;
   try{
      //STEP 2: Register JDBC driver
      Class.forName("com.mysql.jdbc.Driver"); //JDBC_DRIVER);
      //STEP 3: Open a connection
      System.out.println("MySQL Driver Loaded Successfully ....");
      conn = DriverManager.getConnection(DB_URL, USER, PASS);
      System.out.println("Connected established successfully..."); 
   }catch(SQLException se){
      //Handle errors for JDBC
      se.printStackTrace();
   }catch(Exception e){
      //Handle errors for Class.forName
      e.printStackTrace();
   }
   
   return conn;
}   

}//end DBconnect class