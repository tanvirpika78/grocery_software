
package model;


public class History {
    
    private int sell_id,p_id, s_id;

    public History(){
        
    }
    
    public History(int sell_id, int p_id, int s_id) {
        this.sell_id = sell_id;
        this.p_id = p_id;
        this.s_id = s_id;
    }

    public History(int p_id, int s_id) {
        this.p_id = p_id;
        this.s_id = s_id;
    }

    public int getSell_id() {
        return sell_id;
    }

    public void setSell_id(int sell_id) {
        this.sell_id = sell_id;
    }

    public int getP_id() {
        return p_id;
    }

    public void setP_id(int p_id) {
        this.p_id = p_id;
    }

    public int getS_id() {
        return s_id;
    }

    public void setS_id(int s_id) {
        this.s_id = s_id;
    }
    
    
    
    
    
    
    
    
}
