
package model;


public class User {
    
    private int u_id;
    private String u_name, pass, gender, u_type;
    
    public User(){
        
    }

    public User(int u_id, String u_name, String pass, String gender, String u_type) {
        this.u_id = u_id;
        this.u_name = u_name;
        this.pass = pass;
        this.gender = gender;
        this.u_type = u_type;
    }

    public User(String u_name, String pass, String gender, String u_type) {
        this.u_name = u_name;
        this.pass = pass;
        this.gender = gender;
        this.u_type = u_type;
    }
    
    

    public int getU_id() {
        return u_id;
    }

    public void setU_id(int u_id) {
        this.u_id = u_id;
    }

    public String getU_name() {
        return u_name;
    }

    public void setU_name(String u_name) {
        this.u_name = u_name;
    }

    public String getPass() {
        return pass;
    }

    public void setPass(String pass) {
        this.pass = pass;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getU_type() {
        return u_type;
    }

    public void setU_type(String u_type) {
        this.u_type = u_type;
    }
    
    
    
}
