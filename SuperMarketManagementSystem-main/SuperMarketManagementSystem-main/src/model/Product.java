
package model;


public class Product {
    
    private int p_id;
    private String p_name;
    private int quantity;            
    private String category;
    private double price;
    
    
    public Product(){
        
    }

    public Product(int p_id, String p_name, int quantity, String category, double price) {
        this.p_id = p_id;
        this.p_name = p_name;
        this.quantity = quantity;
        this.category = category;
        this.price = price;
    }

    public Product(String p_name, int quantity, String category, double price) {
        this.p_name = p_name;
        this.quantity = quantity;
        this.category = category;
        this.price = price;
    }

    public int getP_id() {
        return p_id;
    }

    public void setP_id(int p_id) {
        this.p_id = p_id;
    }

    public String getP_name() {
        return p_name;
    }

    public void setP_name(String p_name) {
        this.p_name = p_name;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
    
    
    
    
    
    
    
}
