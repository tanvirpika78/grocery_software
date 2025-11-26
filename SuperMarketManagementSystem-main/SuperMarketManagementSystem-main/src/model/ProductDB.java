
package model;

import connection.DBConnector;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;


public class ProductDB {
    
    //~~~SQL Connection~~~//
    private static PreparedStatement pst = null;
    private static Connection con = null;    
    private static ResultSet rs = null;   
    
    
    //~~~SQL QUERY~~~//    
    private static final String SELECT_ALL_PRODUCT = "SELECT * FROM products"; 
    private static final String INSERT = "INSERT INTO products (p_name,quantity, category,price ) VALUES (?,?,?,?)";
    
    
    public ProductDB(){
        try {          
            con = DBConnector.getConnection();
        } catch (SQLException ex) {
            Logger.getLogger(ProductDB.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    
    public ResultSet viewAllProduct()
    {
        try {
            pst = con.prepareStatement(SELECT_ALL_PRODUCT);
            return rs = pst.executeQuery();    
            
        } catch (SQLException ex) {
            Logger.getLogger(ProductDB.class.getName()).log(Level.SEVERE, null, ex);
            return null;            
        }
        
    }
    
    public void addNewProduct(Product product){
        try {
            pst = con.prepareStatement(INSERT);
            pst.setString(1, product.getP_name());
            pst.setInt(2, product.getQuantity());
            pst.setString(3, product.getCategory());
            pst.setDouble(4, product.getPrice());            
            pst.executeUpdate(); 
            
            
        } catch (SQLException ex) {
            Logger.getLogger(ProductDB.class.getName()).log(Level.SEVERE, null, ex);
        }   

    }
    public void updateProduct(Product product){
        try {
            pst = con.prepareStatement("UPDATE products SET p_name=?, quantity=?,category=?,price=? WHERE p_id=?");
            pst.setString(1, product.getP_name());
            pst.setInt(2, product.getQuantity());
            pst.setString(3, product.getCategory());
            pst.setDouble(4, product.getPrice());
            pst.setInt(5, product.getP_id());
            pst.executeUpdate(); 
            
            
        } catch (SQLException ex) {
            Logger.getLogger(ProductDB.class.getName()).log(Level.SEVERE, null, ex);
        }      
        
        
    }
    
    
    
    public void update_quantity(int p_id, int quantity){
        try {
            pst = con.prepareStatement("UPDATE products SET quantity=? WHERE p_id = ?");
            pst.setInt(1, quantity);
            pst.setInt(2, p_id);           
            pst.executeUpdate();             
            
        } catch (SQLException ex) {
            Logger.getLogger(ProductDB.class.getName()).log(Level.SEVERE, null, ex);
        }      
    }
    
    public void deleteProduct(int p_id)
    {
        try {
            pst = con.prepareStatement("DELETE FROM products WHERE p_id=?");
            pst.setInt(1, p_id);
            pst.executeUpdate();
            
        } catch (SQLException ex) {
            Logger.getLogger(ProductDB.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    
    
}
