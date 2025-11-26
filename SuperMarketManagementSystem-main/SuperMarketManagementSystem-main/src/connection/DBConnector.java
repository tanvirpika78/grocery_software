
package connection;

import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;


public class DBConnector {
    public static Connection con = null;
    static String username="root";
    static String pass="123456";
    static String database = "supermarket";
    
    public static Connection getConnection() throws SQLException
    {        
        
        final String DATABASE_NAME = database;
        final String SERVER_URL = "jdbc:mysql://localhost:3306/";
        final String URL = SERVER_URL+DATABASE_NAME;
        final String USERNAME = username;
        final String PASSWORD = pass;     
        
       
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            con = DriverManager.getConnection(URL,USERNAME,PASSWORD);
            return con;
            
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(DBConnector.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    public static void closeCon(){
        
        try {
            con.close();
        } catch (SQLException ex) {
            Logger.getLogger(DBConnector.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    
    
    
    
}
