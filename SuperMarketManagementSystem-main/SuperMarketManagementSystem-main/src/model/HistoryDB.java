
package model;

import com.mysql.cj.protocol.Resultset;
import connection.DBConnector;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;


public class HistoryDB {
    
    
    //~~~SQL Connection~~~//
    private static PreparedStatement pst = null;
    private static Connection con = null;    
    private static ResultSet rs = null;   
    
    public HistoryDB()
    {
        try {          
            con = DBConnector.getConnection();
        } catch (SQLException ex) {
            Logger.getLogger(HistoryDB.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public ResultSet viewAllHistory()
    {
        try {
            pst = con.prepareStatement("SELECT * FROM sell_history");
            return rs = pst.executeQuery();    
            
        } catch (SQLException ex) {
            Logger.getLogger(HistoryDB.class.getName()).log(Level.SEVERE, null, ex);
            return null;            
        }        
    }
    
    public void addNewHistory(int product_id, int seller_id){
        try {
            pst = con.prepareStatement("INSERT INTO sell_history (p_id,s_id,sell_date) VALUES (?,?,NOW())");
            pst.setInt(1, product_id);
            pst.setInt(2, seller_id);            
            pst.executeUpdate(); 
            
            
        } catch (SQLException ex) {
            Logger.getLogger(HistoryDB.class.getName()).log(Level.SEVERE, null, ex);
        }        
        
        
    }
    
    public ResultSet getTopSellers(){        
        String q = "SELECT s_id,u_name,COUNT(*) as num_of_sell from sell_history join users ON sell_history.s_id=users.u_id group by users.u_id order by num_of_sell DESC";
        try {
            pst = con.prepareStatement(q);            
            return rs = pst.executeQuery();             
            
        } catch (SQLException ex) {
            Logger.getLogger(HistoryDB.class.getName()).log(Level.SEVERE, null, ex);
            return null;            
        }                
        
    }
     
    public ResultSet getSellHistory(){        
        String q = "select sell_id,p_id,p_name,s_id,sell_date from products natural join sell_history ORDER BY sell_date DESC";
        try {
            pst = con.prepareStatement(q);            
            return rs = pst.executeQuery();             
            
        } catch (SQLException ex) {
            Logger.getLogger(HistoryDB.class.getName()).log(Level.SEVERE, null, ex);
            return null;            
        }                
        
    }
    
    
    public ResultSet getTopProducts(){        
        String q = "SELECT products.p_id,products.p_name, COUNT(*) as num_of_sold from sell_history join products ON sell_history.p_id=products.p_id group by products.p_id ORDER BY num_of_sold DESC";
        try {
            pst = con.prepareStatement(q);            
            return rs = pst.executeQuery();             
            
        } catch (SQLException ex) {
            Logger.getLogger(HistoryDB.class.getName()).log(Level.SEVERE, null, ex);
            return null;            
        }                
        
    }
     
    
}
