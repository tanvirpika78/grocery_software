
package model;

import connection.DBConnector;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;


public class UserDB {
    
    //~~~SQL Connection~~~//
    private static PreparedStatement pst = null;
    private static Connection con = null;    
    private static ResultSet rs = null;   
    
    
    //~~~SQL QUERY~~~//
    private static final String SELECT_PASS = "SELECT pass FROM users WHERE u_id=? AND u_type=?";     
    private static final String SELECT_ALL_SELLER = "SELECT * FROM users WHERE u_type='seller'"; 
    private static final String INSERT_SELLER = "INSERT INTO users (u_name,pass, gender, u_type) VALUES (?,?,?,'seller')";
    
      
    public UserDB()
    {
        try {          
            con = DBConnector.getConnection();
        } catch (SQLException ex) {
            Logger.getLogger(UserDB.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public String getUserPassword(int u_id, String u_type){
        try {
            pst = con.prepareStatement(SELECT_PASS);
            pst.setInt(1, u_id);
            pst.setString(2, u_type);
            rs = pst.executeQuery(); 
            
            if(rs.next()){
                return rs.getString("pass");                
            }
            else{
                return null;
            }
        } catch (SQLException ex) {
            Logger.getLogger(UserDB.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }
    
    
    public ResultSet viewAllSeller()
    {
        try {
            pst = con.prepareStatement(SELECT_ALL_SELLER);
            return rs = pst.executeQuery();    
            
        } catch (SQLException ex) {
            Logger.getLogger(UserDB.class.getName()).log(Level.SEVERE, null, ex);
            return null;            
        }
        
    }
    
    public void addNewSeller(User seller){
        try {
            pst = con.prepareStatement(INSERT_SELLER);
            pst.setString(1, seller.getU_name());
            pst.setString(2, seller.getPass());
            pst.setString(3, seller.getGender());
            pst.executeUpdate(); 
            
            
        } catch (SQLException ex) {
            Logger.getLogger(UserDB.class.getName()).log(Level.SEVERE, null, ex);
        }        
        
        
    }
    
    public void updateUser(User user){
        try {
            pst = con.prepareStatement("UPDATE users SET u_name=?, pass=?,gender=?,u_type=? WHERE u_id=?");
            pst.setString(1, user.getU_name());
            pst.setString(2, user.getPass());
            pst.setString(3, user.getGender());
            pst.setString(4, user.getU_type());
            pst.setInt(5,    user.getU_id() );
            pst.executeUpdate(); 
            
            
        } catch (SQLException ex) {
            Logger.getLogger(UserDB.class.getName()).log(Level.SEVERE, null, ex);
        }      
        
        
    }
    
    public void deleteUser(int u_id)
    {
        try {
            pst = con.prepareStatement("DELETE FROM users WHERE u_id=?");
            pst.setInt(1, u_id);
            pst.executeUpdate();
            
        } catch (SQLException ex) {
            Logger.getLogger(UserDB.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    
    
    
}
