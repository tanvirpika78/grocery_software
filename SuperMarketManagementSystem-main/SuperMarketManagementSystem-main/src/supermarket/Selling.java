
package supermarket;

import java.awt.print.PrinterException;
import java.io.*;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Vector;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.RowFilter;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import model.History;
import model.HistoryDB;
import model.Product;
import model.ProductDB;


public class Selling extends javax.swing.JFrame {

    
    static int counter = 0;
    ProductDB pdb;
    int logged_seller_id;
    
    ArrayList<History> sell_product_list;
    

    public Selling() {
        initComponents();
        pdb = new ProductDB();
        load_all_product(pdb.viewAllProduct());
        Prod.setEditable(false);
        Price.setEditable(false);
        Stock.setEditable(false);
        
    }
    
    public Selling(int seller_id) {
        initComponents();
        pdb = new ProductDB();
        load_all_product(pdb.viewAllProduct());
        Prod.setEditable(false);
        Price.setEditable(false);
        Stock.setEditable(false);
        logged_seller_id = seller_id;
        sell_product_list = new ArrayList<History>();
        
    }

    public void load_all_product(ResultSet rs){
         try {                        
            ResultSetMetaData enData;
            enData = rs.getMetaData();            
            int q = enData.getColumnCount();
            DefaultTableModel recordTable = (DefaultTableModel)ProductTable.getModel();
            recordTable.setRowCount(0);         
            while(rs.next())
            {           
                Vector columData = new Vector();
                for(int i =1 ; i<=q ; i++)
                {
                    columData.add(rs.getInt("p_id"));
                    columData.add(rs.getString("p_name"));                       
                    columData.add(rs.getDouble("price"));
                    columData.add(rs.getInt("quantity"));    
                    columData.add(rs.getString("category"));        
                }
                recordTable.addRow(columData);
            }              
        } catch (SQLException ex) {
            Logger.getLogger(Selling.class.getName()).log(Level.SEVERE, null, ex);
        }        
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        Prod = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        Qty = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        ClearSelling = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        ProductTable = new javax.swing.JTable();
        jLabel8 = new javax.swing.JLabel();
        ADDTOBILL = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        BillTxt = new javax.swing.JTextArea();
        PrintButton = new javax.swing.JButton();
        Filter = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        Price = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        Stock = new javax.swing.JTextField();
        Proceed = new javax.swing.JButton();
        Log1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        jPanel1.setBackground(new java.awt.Color(102, 102, 0));

        jPanel2.setBackground(new java.awt.Color(204, 204, 204));
        jPanel2.setForeground(new java.awt.Color(255, 255, 255));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel3.setFont(new java.awt.Font("Segoe Script", 1, 26)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 51, 51));
        jLabel3.setText("BILLING POINT");
        jPanel2.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 10, 230, -1));

        jLabel4.setFont(new java.awt.Font("Century Schoolbook", 1, 15)); // NOI18N
        jLabel4.setText("NAME");
        jPanel2.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 60, -1, 36));

        Prod.setFont(new java.awt.Font("Viner Hand ITC", 1, 18)); // NOI18N
        Prod.setForeground(new java.awt.Color(0, 102, 102));
        Prod.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel2.add(Prod, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 62, 430, 30));

        jLabel5.setFont(new java.awt.Font("Century Schoolbook", 1, 15)); // NOI18N
        jLabel5.setText("QUANTITY");
        jPanel2.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 140, -1, 36));

        Qty.setFont(new java.awt.Font("Segoe Script", 1, 18)); // NOI18N
        Qty.setForeground(new java.awt.Color(0, 102, 102));
        Qty.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel2.add(Qty, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 140, 200, 32));

        jLabel7.setFont(new java.awt.Font("Segoe Print", 1, 18)); // NOI18N
        jLabel7.setText("Filter By");
        jPanel2.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 100, -1, 36));

        ClearSelling.setBackground(new java.awt.Color(204, 0, 0));
        ClearSelling.setFont(new java.awt.Font("Viner Hand ITC", 1, 20)); // NOI18N
        ClearSelling.setForeground(new java.awt.Color(255, 255, 255));
        ClearSelling.setText("Clear");
        ClearSelling.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        ClearSelling.setBorderPainted(false);
        ClearSelling.setPreferredSize(new java.awt.Dimension(78, 43));
        ClearSelling.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ClearSellingActionPerformed(evt);
            }
        });
        jPanel2.add(ClearSelling, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 190, 130, 40));

        ProductTable.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        ProductTable.setFont(new java.awt.Font("Lucida Calligraphy", 1, 18)); // NOI18N
        ProductTable.setForeground(new java.awt.Color(0, 102, 102));
        ProductTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "        ID", "NAME", "PRICE", "QUANTITY", "CATEGORY"
            }
        ));
        ProductTable.setRowHeight(25);
        ProductTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ProductTableMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(ProductTable);
        if (ProductTable.getColumnModel().getColumnCount() > 0) {
            ProductTable.getColumnModel().getColumn(0).setMaxWidth(50);
            ProductTable.getColumnModel().getColumn(2).setResizable(false);
        }

        jPanel2.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 150, 510, 500));

        jLabel8.setFont(new java.awt.Font("Century Schoolbook", 1, 20)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(0, 102, 0));
        jLabel8.setText("PRODUCTS LIST");
        jPanel2.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(800, 70, -1, 20));

        ADDTOBILL.setBackground(new java.awt.Color(0, 102, 0));
        ADDTOBILL.setFont(new java.awt.Font("Viner Hand ITC", 1, 18)); // NOI18N
        ADDTOBILL.setForeground(new java.awt.Color(255, 255, 255));
        ADDTOBILL.setText("Add to Bill");
        ADDTOBILL.setBorder(null);
        ADDTOBILL.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ADDTOBILLMouseClicked(evt);
            }
        });
        ADDTOBILL.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ADDTOBILLActionPerformed(evt);
            }
        });
        jPanel2.add(ADDTOBILL, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 190, 140, 40));

        BillTxt.setColumns(20);
        BillTxt.setFont(new java.awt.Font("Lucida Bright", 1, 13)); // NOI18N
        BillTxt.setRows(5);
        BillTxt.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jScrollPane2.setViewportView(BillTxt);

        jPanel2.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 250, 590, 310));

        PrintButton.setBackground(new java.awt.Color(0, 102, 102));
        PrintButton.setFont(new java.awt.Font("Viner Hand ITC", 1, 24)); // NOI18N
        PrintButton.setForeground(new java.awt.Color(255, 255, 255));
        PrintButton.setText("Print");
        PrintButton.setBorder(null);
        PrintButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                PrintButtonMouseClicked(evt);
            }
        });
        PrintButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PrintButtonActionPerformed(evt);
            }
        });
        jPanel2.add(PrintButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 580, 118, 35));

        Filter.setFont(new java.awt.Font("Lucida Calligraphy", 1, 18)); // NOI18N
        Filter.setForeground(new java.awt.Color(0, 51, 51));
        Filter.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        Filter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                FilterActionPerformed(evt);
            }
        });
        Filter.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                FilterKeyReleased(evt);
            }
        });
        jPanel2.add(Filter, new org.netbeans.lib.awtextra.AbsoluteConstraints(750, 101, 370, 30));

        jLabel6.setFont(new java.awt.Font("Century Schoolbook", 1, 15)); // NOI18N
        jLabel6.setText("PRICE");
        jPanel2.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 100, 65, 36));

        Price.setFont(new java.awt.Font("Segoe Script", 1, 18)); // NOI18N
        Price.setForeground(new java.awt.Color(0, 102, 102));
        Price.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel2.add(Price, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 102, 430, 30));

        jLabel9.setFont(new java.awt.Font("Century Schoolbook", 1, 17)); // NOI18N
        jLabel9.setText("Stock");
        jPanel2.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 140, 50, 30));

        Stock.setFont(new java.awt.Font("Segoe Script", 1, 18)); // NOI18N
        Stock.setForeground(new java.awt.Color(204, 0, 0));
        Stock.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        Stock.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                StockActionPerformed(evt);
            }
        });
        jPanel2.add(Stock, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 140, 150, 32));

        Proceed.setBackground(new java.awt.Color(0, 102, 153));
        Proceed.setFont(new java.awt.Font("Viner Hand ITC", 1, 22)); // NOI18N
        Proceed.setForeground(new java.awt.Color(255, 255, 255));
        Proceed.setText("Proceed");
        Proceed.setBorder(null);
        Proceed.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ProceedMouseClicked(evt);
            }
        });
        Proceed.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ProceedActionPerformed(evt);
            }
        });
        jPanel2.add(Proceed, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 580, 130, 40));

        Log1.setBackground(new java.awt.Color(204, 0, 0));
        Log1.setFont(new java.awt.Font("Segoe Script", 1, 18)); // NOI18N
        Log1.setForeground(new java.awt.Color(255, 255, 255));
        Log1.setText("Logout");
        Log1.setBorder(null);
        Log1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Log1ActionPerformed(evt);
            }
        });
        Log1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Log1KeyPressed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(Log1, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(Log1, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    
    private void ADDTOBILLActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ADDTOBILLActionPerformed
        
        Product sProduct = null;
        if(Qty.getText().isEmpty() || Prod.getText().isEmpty()){
            JOptionPane.showMessageDialog(null, "Invalid Data!");            
        }
        else{
            
            DefaultTableModel model = (DefaultTableModel) ProductTable.getModel();
            int selected_row = ProductTable.getSelectedRow();        

            int p_id = Integer.parseInt(model.getValueAt(selected_row, 0).toString());
            String p_name =  Prod.getText();
            double price = Double.parseDouble( Price.getText());
            int sell_quantity = Integer.parseInt(Qty.getText());
            String category = model.getValueAt(selected_row, 4).toString();
            int current_stock = Integer.parseInt(Stock.getText());
            
            if(sell_quantity > current_stock){
                JOptionPane.showMessageDialog(null, "Insufficient Stock!"); 
            }
            else{
                counter++;
                sProduct = new Product(p_id, p_name, sell_quantity,category,price);
                 total = sProduct.getQuantity()*sProduct.getPrice();
                   NetTotal=NetTotal+total;
                pdb.update_quantity(p_id, current_stock-sell_quantity);
                
                sell_product_list.add(new History(p_id,logged_seller_id));
                
                if(counter==1){
                    BillTxt.setText(BillTxt.getText() + "\t Welcome to SuperGroceryMarket\n\t*************YOUR BILL*************\n" + " Sl   \tNAME    \tPRICE    \tQUANTITY    \tTOTAL\n " + " " + counter + "\t" + sProduct.getP_name() + "\t" + sProduct.getPrice() + "\t" + sProduct.getQuantity() + "\t" + total + "\n");
                }
              else {
                    BillTxt.setText(BillTxt.getText() + " " + counter + "\t" + sProduct.getP_name() + "\t" + sProduct.getPrice() + "\t" + sProduct.getQuantity() + "\t" + total + "\n");
                
                }
                load_all_product(pdb.viewAllProduct());
               
                
            }   
             Qty.setText("");
                Prod.setText("");
                Price.setText("");
                Stock.setText("");
              
                
  
        }
        
        
    }//GEN-LAST:event_ADDTOBILLActionPerformed
double total;
    private void Log1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Log1ActionPerformed
        // TODO add your handling code here:
        Login log = new Login();
        log.setVisible(true);
        dispose();

    }//GEN-LAST:event_Log1ActionPerformed

    private void Log1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Log1KeyPressed
        // TODO add your handling code here:

    }//GEN-LAST:event_Log1KeyPressed
    int count = 0;
    String ID;
    double NetTotal = 0;
    private void ADDTOBILLMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ADDTOBILLMouseClicked
       
    }//GEN-LAST:event_ADDTOBILLMouseClicked

    private void ClearSellingActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ClearSellingActionPerformed
        // TODO add your handling code here:
        Qty.setText("");
        Prod.setText("");
       Price.setText("");
       Stock.setText("");
        BillTxt.setText("");
    }//GEN-LAST:event_ClearSellingActionPerformed
    Double price, Total;


    private void ProductTableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ProductTableMouseClicked
        // TODO add your handling code here:
        //To get value of Price from Table

        DefaultTableModel model = (DefaultTableModel) ProductTable.getModel();
        int selected_row = ProductTable.getSelectedRow();
        Prod.setText(model.getValueAt(selected_row, 1).toString());
        Price.setText(model.getValueAt(selected_row, 2).toString());
        ID = model.getValueAt(selected_row, 0).toString();
        Stock.setText(model.getValueAt(selected_row, 3).toString());
        

    }//GEN-LAST:event_ProductTableMouseClicked

    private void PrintButtonMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PrintButtonMouseClicked
        // TODO add your handling code here:
      
         BillTxt.setText(BillTxt.getText() + "\n\n\t\t\tYOUR TOTAL: " + NetTotal);

        try {
            BillTxt.print();
        } catch (PrinterException ex) {
            Logger.getLogger(Selling.class.getName()).log(Level.SEVERE, null, ex);
        }

    }//GEN-LAST:event_PrintButtonMouseClicked

    private void PrintButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PrintButtonActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_PrintButtonActionPerformed

    private void FilterKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_FilterKeyReleased
        // TODO add your handling code here:
        String query = Filter.getText();
        filter(query);//Method Created at line no 478 
    }//GEN-LAST:event_FilterKeyReleased

    private void FilterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_FilterActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_FilterActionPerformed

    private void ProceedMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ProceedMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_ProceedMouseClicked

    private void ProceedActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ProceedActionPerformed
      
        HistoryDB hdb = new HistoryDB();
        for (History hist: sell_product_list){
            hdb.addNewHistory(hist.getP_id(), hist.getS_id());
        }
        JOptionPane.showMessageDialog(null, "Sucessfully Sold!");
    }//GEN-LAST:event_ProceedActionPerformed

    private void StockActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_StockActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_StockActionPerformed

    

    private void filter(String query) {
        //Table row sorter for filter
        DefaultTableModel dm = (DefaultTableModel) ProductTable.getModel();
        TableRowSorter<DefaultTableModel> tr = new TableRowSorter<DefaultTableModel>(dm);
        ProductTable.setRowSorter(tr);
        tr.setRowFilter(RowFilter.regexFilter(query));
    }
// delete the specific line from the txt file
    private void DeleteMethod(String id) {
       
    
    }
// Add a line in the file
    private void AddMethod(String id, String name, String price, String qty, String cat) {
        try {
            FileWriter Writer = new FileWriter("table.txt", true);
            Writer.write(id + "/" + name + "/" + price + "/" + qty + "/" + cat);
            Writer.write(System.getProperty("line.separator"));
            Writer.close();


        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, "Error in Adding Data to Txt File(757)");
     }

    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton ADDTOBILL;
    private javax.swing.JTextArea BillTxt;
    private javax.swing.JButton ClearSelling;
    private javax.swing.JTextField Filter;
    private javax.swing.JButton Log1;
    private javax.swing.JTextField Price;
    private javax.swing.JButton PrintButton;
    private javax.swing.JButton Proceed;
    private javax.swing.JTextField Prod;
    private javax.swing.JTable ProductTable;
    private javax.swing.JTextField Qty;
    private javax.swing.JTextField Stock;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    // End of variables declaration//GEN-END:variables
}