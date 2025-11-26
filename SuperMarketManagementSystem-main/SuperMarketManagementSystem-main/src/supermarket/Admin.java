/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package supermarket;
//Remember to add that

import java.io.*;
import javax.swing.*;
import javax.swing.table.*;
//
import java.util.*;
import java.lang.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.HistoryDB;
import model.Product;
import model.ProductDB;
import model.User;
import model.UserDB;


public class Admin extends javax.swing.JFrame {
    
    UserDB udb ;
    ProductDB pdb;
    HistoryDB hdb;

   
    public Admin() {
        initComponents();
        udb = new UserDB();
        pdb = new ProductDB();
        hdb = new HistoryDB();
        Product.setEditable(false);
        SID.setEditable(false);
        
        load_all_seller(udb.viewAllSeller());
        load_all_product(pdb.viewAllProduct());
        load_top_sellers(hdb.getTopSellers());
        load_sell_history(hdb.getSellHistory());
        load_top_product(hdb.getTopProducts());
       
        
    }
    
    public void add_new_seller(){
        
        String s_name = SName.getText();
        String s_pass = SPassword.getText();
        String s_gender = SGender.getSelectedItem().toString();
        UserDB udb = new UserDB();
        
        if(!s_name.isEmpty() && !s_pass.isEmpty() && !s_gender.isEmpty())
        {
            udb.addNewSeller(new User(s_name,s_pass,s_gender,"seller"));
            JOptionPane.showMessageDialog(null, "Seller Added Successfully!");
            load_all_seller(udb.viewAllSeller());
        }    
        
    }
    
    
    public void add_new_product(){
        
        try{
            String p_name = Name.getText();
            int p_quantity = Integer.parseInt(Qty.getText());
            String p_cat = Cat.getText(); //changed
            double price = Double.parseDouble(Price.getText());
            ProductDB pdb = new ProductDB();

            if(!p_name.isEmpty() && p_quantity>0 && !p_cat.isEmpty() && price>0 )
            {
                pdb.addNewProduct(new Product(p_name,p_quantity,p_cat,price));
                JOptionPane.showMessageDialog(null, "Product Added Successfully!");
                load_all_product(pdb.viewAllProduct());

            }    
        }
        catch(Exception e){
            
        }
        
        
        
    }

    public void load_all_seller(ResultSet rs){
         try {                        
            ResultSetMetaData enData;
            enData = rs.getMetaData();            
            int q = enData.getColumnCount();
            DefaultTableModel recordTable = (DefaultTableModel)SellerTable.getModel();
            recordTable.setRowCount(0);         
            while(rs.next())
            {           
                Vector columData = new Vector();
                for(int i =1 ; i<=q ; i++)
                {
                    columData.add(rs.getInt("u_id"));
                    columData.add(rs.getString("pass"));                       
                    columData.add(rs.getString("u_name"));
                    columData.add(rs.getString("gender"));                                            
                }
                recordTable.addRow(columData);
            }              
        } catch (SQLException ex) {
            Logger.getLogger(Admin.class.getName()).log(Level.SEVERE, null, ex);
        }        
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
            Logger.getLogger(Admin.class.getName()).log(Level.SEVERE, null, ex);
        }        
    }
    
    public void load_top_sellers(ResultSet rs){
         try {                        
            ResultSetMetaData enData;
            enData = rs.getMetaData();            
            int q = enData.getColumnCount();
            DefaultTableModel recordTable = (DefaultTableModel)TopSellerTable.getModel();
            recordTable.setRowCount(0);         
            while(rs.next())
            {           
                Vector columData = new Vector();
                for(int i =1 ; i<=q ; i++)
                {
                    columData.add(rs.getInt("s_id"));
                    columData.add(rs.getString("u_name"));                       
                    columData.add(rs.getInt("num_of_sell"));                                                             
                }
                recordTable.addRow(columData);
            }              
        } catch (SQLException ex) {
            Logger.getLogger(Admin.class.getName()).log(Level.SEVERE, null, ex);
        }        
    }
    
    public void load_top_product(ResultSet rs){
         try {                        
            ResultSetMetaData enData;
            enData = rs.getMetaData();            
            int q = enData.getColumnCount();
            DefaultTableModel recordTable = (DefaultTableModel)TopProductTable.getModel();
            recordTable.setRowCount(0);         
            while(rs.next())
            {           
                Vector columData = new Vector();
                for(int i =1 ; i<=q ; i++)
                {
                    columData.add(rs.getInt("p_id"));
                    columData.add(rs.getString("p_name"));                       
                    columData.add(rs.getInt("num_of_sold"));                                                             
                }
                recordTable.addRow(columData);
            }              
        } catch (SQLException ex) {
            Logger.getLogger(Admin.class.getName()).log(Level.SEVERE, null, ex);
        }        
    }
    
    public void load_sell_history(ResultSet rs){
         try {                        
            ResultSetMetaData enData;
            enData = rs.getMetaData();            
            int q = enData.getColumnCount();
            DefaultTableModel recordTable = (DefaultTableModel)SellHistoryTable.getModel();
            recordTable.setRowCount(0);         
            while(rs.next())
            {           
                Vector columData = new Vector();
                for(int i =1 ; i<=q ; i++)
                {
                    columData.add(rs.getInt("sell_id"));
                    columData.add(rs.getInt("p_id"));                       
                    columData.add(rs.getString("p_name"));     
                    columData.add(rs.getInt("s_id"));  
                    columData.add(rs.getDate("sell_date"));  
                }
                recordTable.addRow(columData);
            }              
        } catch (SQLException ex) {
            Logger.getLogger(Admin.class.getName()).log(Level.SEVERE, null, ex);
        }        
    }
    
    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel4 = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        TopSellerTable = new javax.swing.JTable();
        jLabel15 = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        jLabel21 = new javax.swing.JLabel();
        jScrollPane5 = new javax.swing.JScrollPane();
        TopProductTable = new javax.swing.JTable();
        jPanel2 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        Product = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        Name = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        DELETE = new javax.swing.JButton();
        CLEAR = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        ProductTable = new javax.swing.JTable();
        jLabel8 = new javax.swing.JLabel();
        EDIT = new javax.swing.JButton();
        ADDPRODUCT = new javax.swing.JButton();
        Qty = new javax.swing.JTextField();
        Price = new javax.swing.JTextField();
        Cat = new javax.swing.JTextField();
        jLabel19 = new javax.swing.JLabel();
        Log1 = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        jLabel20 = new javax.swing.JLabel();
        jScrollPane4 = new javax.swing.JScrollPane();
        SellHistoryTable = new javax.swing.JTable();
        jPanel3 = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        SID = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        SName = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        SPassword = new javax.swing.JTextField();
        jLabel13 = new javax.swing.JLabel();
        SGender = new javax.swing.JComboBox<>();
        SellerAdd = new javax.swing.JButton();
        SellerUpdate = new javax.swing.JButton();
        SellerDelete = new javax.swing.JButton();
        SellerClear = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        SellerTable = new javax.swing.JTable();
        jLabel14 = new javax.swing.JLabel();
        Log = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(0, 153, 153));
        jPanel1.setForeground(new java.awt.Color(102, 102, 0));

        jTabbedPane1.setBackground(new java.awt.Color(255, 255, 255));
        jTabbedPane1.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jTabbedPane1.setForeground(new java.awt.Color(0, 51, 51));
        jTabbedPane1.setTabPlacement(javax.swing.JTabbedPane.LEFT);
        jTabbedPane1.setFont(new java.awt.Font("Century Schoolbook", 1, 20)); // NOI18N

        jPanel4.setBackground(new java.awt.Color(204, 204, 204));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        TopSellerTable.setFont(new java.awt.Font("Bahnschrift", 1, 24)); // NOI18N
        TopSellerTable.setForeground(new java.awt.Color(0, 51, 51));
        TopSellerTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Seller ID", "NAME", "NUM OF SELL"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        TopSellerTable.setRowHeight(50);
        TopSellerTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TopSellerTableMouseClicked(evt);
            }
        });
        jScrollPane3.setViewportView(TopSellerTable);
        if (TopSellerTable.getColumnModel().getColumnCount() > 0) {
            TopSellerTable.getColumnModel().getColumn(0).setMaxWidth(120);
        }

        jPanel4.add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 100, 850, 530));

        jLabel15.setBackground(new java.awt.Color(255, 255, 255));
        jLabel15.setFont(new java.awt.Font("Perpetua Titling MT", 1, 30)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(0, 51, 51));
        jLabel15.setText("Top Seller List");
        jPanel4.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 30, 290, 40));

        jTabbedPane1.addTab("Top Sellers", jPanel4);

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));
        jPanel6.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel21.setBackground(new java.awt.Color(255, 255, 255));
        jLabel21.setFont(new java.awt.Font("Cambria", 1, 30)); // NOI18N
        jLabel21.setForeground(new java.awt.Color(0, 51, 51));
        jLabel21.setText("Top Selling Products");
        jPanel6.add(jLabel21, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 30, -1, 40));

        TopProductTable.setFont(new java.awt.Font("Cambria Math", 1, 24)); // NOI18N
        TopProductTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Product ID", "Product Name", "Num of Sold"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        TopProductTable.setRowHeight(50);
        TopProductTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TopProductTableMouseClicked(evt);
            }
        });
        jScrollPane5.setViewportView(TopProductTable);

        jPanel6.add(jScrollPane5, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 100, 880, 530));

        jTabbedPane1.addTab("Top Products", jPanel6);

        jPanel2.setBackground(new java.awt.Color(204, 204, 204));
        jPanel2.setForeground(new java.awt.Color(255, 255, 255));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel3.setFont(new java.awt.Font("Century Schoolbook", 1, 22)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 51, 0));
        jLabel3.setText("MANAGE PRODUCTS");
        jPanel2.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 20, -1, -1));

        Product.setBackground(new java.awt.Color(204, 204, 204));
        Product.setFont(new java.awt.Font("Century", 1, 18)); // NOI18N
        Product.setForeground(new java.awt.Color(255, 0, 0));
        Product.setText("*Product ID Auto Generates");
        Product.setBorder(null);
        Product.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ProductActionPerformed(evt);
            }
        });
        jPanel2.add(Product, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 70, 270, 20));

        jLabel4.setFont(new java.awt.Font("Century Schoolbook", 1, 15)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(0, 51, 51));
        jLabel4.setText("NAME");
        jPanel2.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 110, -1, 30));

        Name.setFont(new java.awt.Font("Lucida Calligraphy", 1, 15)); // NOI18N
        Name.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel2.add(Name, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 110, 590, 30));

        jLabel5.setFont(new java.awt.Font("Century Schoolbook", 1, 15)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(0, 51, 51));
        jLabel5.setText("QUANTITY");
        jPanel2.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 150, -1, 30));

        jLabel6.setFont(new java.awt.Font("Century Schoolbook", 1, 16)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(0, 51, 51));
        jLabel6.setText("PRICE");
        jPanel2.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 196, -1, 40));

        DELETE.setBackground(new java.awt.Color(153, 0, 0));
        DELETE.setFont(new java.awt.Font("Century Schoolbook", 1, 18)); // NOI18N
        DELETE.setForeground(new java.awt.Color(255, 255, 255));
        DELETE.setText("Delete");
        DELETE.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        DELETE.setBorderPainted(false);
        DELETE.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DELETEActionPerformed(evt);
            }
        });
        jPanel2.add(DELETE, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 280, 110, 38));

        CLEAR.setBackground(new java.awt.Color(0, 102, 102));
        CLEAR.setFont(new java.awt.Font("Century Gothic", 1, 18)); // NOI18N
        CLEAR.setForeground(new java.awt.Color(255, 255, 255));
        CLEAR.setText("Clear");
        CLEAR.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        CLEAR.setBorderPainted(false);
        CLEAR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CLEARActionPerformed(evt);
            }
        });
        jPanel2.add(CLEAR, new org.netbeans.lib.awtextra.AbsoluteConstraints(690, 280, 110, 40));

        ProductTable.setFont(new java.awt.Font("Bahnschrift", 0, 18)); // NOI18N
        ProductTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Product ID", "Name", "Price", "Quantity", "Category"
            }
        ));
        ProductTable.setRowHeight(25);
        ProductTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ProductTableMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(ProductTable);

        jPanel2.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 380, 850, 260));

        jLabel8.setFont(new java.awt.Font("MV Boli", 1, 24)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(0, 51, 0));
        jLabel8.setText("PRODUCTS LIST");
        jPanel2.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 340, 220, -1));

        EDIT.setBackground(new java.awt.Color(102, 153, 255));
        EDIT.setFont(new java.awt.Font("Century Schoolbook", 1, 18)); // NOI18N
        EDIT.setForeground(new java.awt.Color(255, 255, 255));
        EDIT.setText("Update");
        EDIT.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        EDIT.setBorderPainted(false);
        EDIT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                EDITActionPerformed(evt);
            }
        });
        jPanel2.add(EDIT, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 280, 110, 40));

        ADDPRODUCT.setBackground(new java.awt.Color(51, 153, 0));
        ADDPRODUCT.setFont(new java.awt.Font("Century Schoolbook", 1, 18)); // NOI18N
        ADDPRODUCT.setForeground(new java.awt.Color(255, 255, 255));
        ADDPRODUCT.setText("Add");
        ADDPRODUCT.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        ADDPRODUCT.setBorderPainted(false);
        ADDPRODUCT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ADDPRODUCTActionPerformed(evt);
            }
        });
        jPanel2.add(ADDPRODUCT, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 280, 110, 40));

        Qty.setFont(new java.awt.Font("Lucida Calligraphy", 1, 15)); // NOI18N
        Qty.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        Qty.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                QtyActionPerformed(evt);
            }
        });
        Qty.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                QtyKeyTyped(evt);
            }
        });
        jPanel2.add(Qty, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 150, 220, 30));

        Price.setFont(new java.awt.Font("Lucida Calligraphy", 1, 15)); // NOI18N
        Price.setForeground(new java.awt.Color(0, 102, 0));
        Price.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PriceActionPerformed(evt);
            }
        });
        Price.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                PriceKeyTyped(evt);
            }
        });
        jPanel2.add(Price, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 200, 270, 30));

        Cat.setFont(new java.awt.Font("Lucida Calligraphy", 1, 15)); // NOI18N
        Cat.setForeground(new java.awt.Color(204, 102, 0));
        Cat.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        Cat.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                CatKeyTyped(evt);
            }
        });
        jPanel2.add(Cat, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 150, 200, 30));

        jLabel19.setFont(new java.awt.Font("Century Schoolbook", 1, 15)); // NOI18N
        jLabel19.setForeground(new java.awt.Color(0, 51, 51));
        jLabel19.setText("CATEGORY");
        jPanel2.add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 160, -1, 36));

        Log1.setBackground(new java.awt.Color(204, 0, 0));
        Log1.setFont(new java.awt.Font("Garamond", 1, 18)); // NOI18N
        Log1.setForeground(new java.awt.Color(255, 255, 255));
        Log1.setText("Logout");
        Log1.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        Log1.setBorderPainted(false);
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
        jPanel2.add(Log1, new org.netbeans.lib.awtextra.AbsoluteConstraints(810, 10, 79, 30));

        jTabbedPane1.addTab("Manage Products", jPanel2);

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel20.setBackground(new java.awt.Color(0, 51, 51));
        jLabel20.setFont(new java.awt.Font("Cambria", 1, 32)); // NOI18N
        jLabel20.setForeground(new java.awt.Color(0, 51, 51));
        jLabel20.setText("Most Recent Sells");
        jPanel5.add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 30, 280, 50));

        SellHistoryTable.setFont(new java.awt.Font("Lucida Calligraphy", 0, 20)); // NOI18N
        SellHistoryTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Sell ID", "Product ID", "Product Name", "Seller ID", "Sell Date"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        SellHistoryTable.setRowHeight(50);
        SellHistoryTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                SellHistoryTableMouseClicked(evt);
            }
        });
        jScrollPane4.setViewportView(SellHistoryTable);
        if (SellHistoryTable.getColumnModel().getColumnCount() > 0) {
            SellHistoryTable.getColumnModel().getColumn(0).setHeaderValue("Sell ID");
            SellHistoryTable.getColumnModel().getColumn(4).setHeaderValue("Sell Date");
        }

        jPanel5.add(jScrollPane4, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 100, 880, 530));

        jTabbedPane1.addTab("Sell History", jPanel5);

        jPanel3.setBackground(new java.awt.Color(204, 204, 204));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel9.setBackground(new java.awt.Color(255, 255, 255));
        jLabel9.setFont(new java.awt.Font("Century Schoolbook", 1, 24)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(0, 51, 51));
        jLabel9.setText("MANAGE SELLERS");
        jPanel3.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 20, -1, -1));

        SID.setBackground(new java.awt.Color(204, 204, 204));
        SID.setFont(new java.awt.Font("Century", 1, 15)); // NOI18N
        SID.setForeground(new java.awt.Color(153, 0, 0));
        SID.setText("*Seller ID Auto Generates");
        SID.setBorder(null);
        jPanel3.add(SID, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 70, 220, 20));

        jLabel11.setBackground(new java.awt.Color(255, 255, 255));
        jLabel11.setFont(new java.awt.Font("Lucida Calligraphy", 1, 20)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(0, 102, 102));
        jLabel11.setText("Name");
        jPanel3.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 120, 70, 30));

        SName.setFont(new java.awt.Font("Century", 1, 15)); // NOI18N
        jPanel3.add(SName, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 120, 610, 30));

        jLabel12.setBackground(new java.awt.Color(255, 255, 255));
        jLabel12.setFont(new java.awt.Font("Lucida Calligraphy", 1, 20)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(0, 102, 102));
        jLabel12.setText("Password");
        jPanel3.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 160, 110, -1));

        SPassword.setFont(new java.awt.Font("Century", 1, 15)); // NOI18N
        SPassword.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SPasswordActionPerformed(evt);
            }
        });
        jPanel3.add(SPassword, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 160, 260, 30));

        jLabel13.setBackground(new java.awt.Color(255, 255, 255));
        jLabel13.setFont(new java.awt.Font("Lucida Calligraphy", 1, 20)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(0, 102, 102));
        jLabel13.setText("Gender");
        jPanel3.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 160, 90, 30));

        SGender.setEditable(true);
        SGender.setFont(new java.awt.Font("Century", 1, 15)); // NOI18N
        SGender.setModel(new javax.swing.DefaultComboBoxModel(new String[] {"", "MALE", "FEMALE" }));
        SGender.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        SGender.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SGenderActionPerformed(evt);
            }
        });
        jPanel3.add(SGender, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 160, 220, 30));

        SellerAdd.setBackground(new java.awt.Color(51, 153, 0));
        SellerAdd.setFont(new java.awt.Font("Century Schoolbook", 1, 18)); // NOI18N
        SellerAdd.setForeground(new java.awt.Color(255, 255, 255));
        SellerAdd.setText("Add");
        SellerAdd.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        SellerAdd.setBorderPainted(false);
        SellerAdd.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        SellerAdd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SellerAddActionPerformed(evt);
            }
        });
        jPanel3.add(SellerAdd, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 240, 100, 40));

        SellerUpdate.setBackground(new java.awt.Color(102, 153, 255));
        SellerUpdate.setFont(new java.awt.Font("Century Schoolbook", 1, 18)); // NOI18N
        SellerUpdate.setForeground(new java.awt.Color(255, 255, 255));
        SellerUpdate.setText("Update");
        SellerUpdate.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        SellerUpdate.setBorderPainted(false);
        SellerUpdate.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        SellerUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SellerUpdateActionPerformed(evt);
            }
        });
        jPanel3.add(SellerUpdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 240, 107, 41));

        SellerDelete.setBackground(new java.awt.Color(153, 0, 0));
        SellerDelete.setFont(new java.awt.Font("Century Schoolbook", 1, 18)); // NOI18N
        SellerDelete.setForeground(new java.awt.Color(255, 255, 255));
        SellerDelete.setText("Delete");
        SellerDelete.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        SellerDelete.setBorderPainted(false);
        SellerDelete.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        SellerDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SellerDeleteActionPerformed(evt);
            }
        });
        jPanel3.add(SellerDelete, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 240, 106, 40));

        SellerClear.setBackground(new java.awt.Color(0, 102, 102));
        SellerClear.setFont(new java.awt.Font("Century", 1, 18)); // NOI18N
        SellerClear.setForeground(new java.awt.Color(255, 255, 255));
        SellerClear.setText("Clear");
        SellerClear.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        SellerClear.setBorderPainted(false);
        SellerClear.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        SellerClear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SellerClearActionPerformed(evt);
            }
        });
        jPanel3.add(SellerClear, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 240, 111, 41));

        SellerTable.setFont(new java.awt.Font("Bahnschrift", 1, 18)); // NOI18N
        SellerTable.setForeground(new java.awt.Color(0, 51, 51));
        SellerTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Seller ID", "PASSWORD", "NAME", "GENDER"
            }
        ));
        SellerTable.setRowHeight(25);
        SellerTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                SellerTableMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(SellerTable);
        if (SellerTable.getColumnModel().getColumnCount() > 0) {
            SellerTable.getColumnModel().getColumn(0).setHeaderValue("Sell ID");
            SellerTable.getColumnModel().getColumn(3).setHeaderValue("GENDER");
        }

        jPanel3.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(17, 344, 870, 300));

        jLabel14.setFont(new java.awt.Font("Century", 1, 22)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(0, 51, 51));
        jLabel14.setText("SELLERS LIST");
        jPanel3.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 300, -1, 30));

        Log.setBackground(new java.awt.Color(204, 0, 0));
        Log.setFont(new java.awt.Font("Garamond", 1, 20)); // NOI18N
        Log.setForeground(new java.awt.Color(255, 255, 255));
        Log.setText("Logout");
        Log.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        Log.setBorderPainted(false);
        Log.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LogActionPerformed(evt);
            }
        });
        jPanel3.add(Log, new org.netbeans.lib.awtextra.AbsoluteConstraints(800, 10, 90, 38));

        jTabbedPane1.addTab("Manage Sellers", jPanel3);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jTabbedPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 1109, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jTabbedPane1)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void PriceKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PriceKeyTyped

    }//GEN-LAST:event_PriceKeyTyped

    private void QtyKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_QtyKeyTyped

    }//GEN-LAST:event_QtyKeyTyped

    private void ADDPRODUCTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ADDPRODUCTActionPerformed
        add_new_product();               

        Product.setText("");
        Name.setText("");
        Price.setText("");
        Qty.setText("");
        Cat.setText("");

    }//GEN-LAST:event_ADDPRODUCTActionPerformed

    private void EDITActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EDITActionPerformed
        // TODO add your handling code here:

        try{
            int p_id = Integer.parseInt(Product.getText());
            String p_name = Name.getText();
            int p_quantity = Integer.parseInt(Qty.getText());
            String p_cat = Cat.getText(); //changed
            double price = Double.parseDouble(Price.getText());
            Product prod = new Product(p_id,p_name,p_quantity,p_cat,price);
            
            if(p_name.isEmpty() || p_quantity<=0 || p_cat.isEmpty() || price <=0){
                JOptionPane.showMessageDialog(null, "Invalid Data!");
            }
            else{
                pdb.updateProduct(prod);
                JOptionPane.showMessageDialog(null, "Product Updated Successfully!");
                load_all_product(pdb.viewAllProduct());
                Product.setText("");
                Name.setText("");
                Price.setText("");
                Qty.setText("");
                Cat.setText("");                
            }
            
            
            
            
        }
        catch (Exception e){
            
        }

        
    }//GEN-LAST:event_EDITActionPerformed

    private void ProductTableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ProductTableMouseClicked
        // TODO add your handling code here:
        //Set Data to their Text Field
        DefaultTableModel model = (DefaultTableModel) ProductTable.getModel();
        //set data to text field when row is selected
        String product = model.getValueAt(ProductTable.getSelectedRow(), 0).toString();
        String name = model.getValueAt(ProductTable.getSelectedRow(), 1).toString();
        String price = model.getValueAt(ProductTable.getSelectedRow(), 2).toString();
        String qty = model.getValueAt(ProductTable.getSelectedRow(), 3).toString();
        String cat = model.getValueAt(ProductTable.getSelectedRow(), 4).toString();

        //set to textfield
        Product.setText(product);
        Name.setText(name);
        Price.setText(price);
        Qty.setText(qty);
        Cat.setText(cat);

        Product.setEditable(false);
    }//GEN-LAST:event_ProductTableMouseClicked

    private void CLEARActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CLEARActionPerformed
        // TODO add your handling code here:
        Product.setText("");
        Name.setText("");
        Price.setText("");
        Qty.setText("");
        Cat.setText("");
        Product.setEditable(true);

    }//GEN-LAST:event_CLEARActionPerformed

    private void DELETEActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DELETEActionPerformed
        // TODO add your handling code here:
        try{
            int p_id = Integer.parseInt(Product.getText());
            pdb.deleteProduct(p_id);  
            load_all_product(pdb.viewAllProduct());


            Product.setText("");
            Name.setText("");
            Price.setText("");
            Qty.setText("");
            Cat.setText("");            
        }
        catch(Exception e){
            JOptionPane.showMessageDialog(null, "Error Occured!");
        }
        
        
    }//GEN-LAST:event_DELETEActionPerformed

    private void SellerAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SellerAddActionPerformed
        add_new_seller();        

        SID.setText("");
        SPassword.setText("");
        SName.setText("");
        SGender.setSelectedIndex(-1);
    }//GEN-LAST:event_SellerAddActionPerformed

    private void SellerUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SellerUpdateActionPerformed
        // TODO add your handling code here:
        
        try{
            int uid = Integer.parseInt(SID.getText());
            String s_name = SName.getText();
            String s_pass = SPassword.getText();
            String s_gender = SGender.getSelectedItem().toString();
            UserDB udb = new UserDB();

            if(!s_name.isEmpty() && !s_pass.isEmpty() && !s_gender.isEmpty())
            {
                udb.updateUser(new User(uid,s_name,s_pass,s_gender,"seller"));
                JOptionPane.showMessageDialog(null, "Seller Updated Successfully!");
                load_all_seller(udb.viewAllSeller());
            }    
            
            SID.setText("");
            SPassword.setText("");
            SName.setText("");
            SGender.setSelectedItem("");
            
        }
        catch(Exception e){
            
        }

        
        
    }//GEN-LAST:event_SellerUpdateActionPerformed

    private void SellerDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SellerDeleteActionPerformed
        // TODO add your handling code here:
        try{
            if(!SID.getText().isEmpty()){
                int uid = Integer.parseInt(SID.getText());
                udb.deleteUser(uid);
                JOptionPane.showMessageDialog(null, "User Removed");
                load_all_seller(udb.viewAllSeller());
                SID.setText("");
                SPassword.setText("");
                SName.setText("");
                SGender.setSelectedItem("");
            }
            
            
            
        }
        catch(Exception e){
            
        }

        
    }//GEN-LAST:event_SellerDeleteActionPerformed

    private void SellerClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SellerClearActionPerformed
        // TODO add your handling code here:
        SID.setText("");
        SName.setText("");
        SPassword.setText("");
        SGender.setSelectedItem("");        
    }//GEN-LAST:event_SellerClearActionPerformed

    private void CatKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_CatKeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_CatKeyTyped

    private void LogActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LogActionPerformed
        // TODO add your handling code here:
        Login log = new Login();
        log.setVisible(true);
        dispose();
    }//GEN-LAST:event_LogActionPerformed

    private void Log1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Log1ActionPerformed
        // TODO add your handling code here:
        Login log = new Login();
        log.setVisible(true);
        dispose();
    }//GEN-LAST:event_Log1ActionPerformed

    private void Log1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Log1KeyPressed
        // TODO add your handling code here:

    }//GEN-LAST:event_Log1KeyPressed

    private void SellerTableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SellerTableMouseClicked
        // TODO add your handling code here:
        SellerManager seller = new SellerManager();
        DefaultTableModel model = (DefaultTableModel) SellerTable.getModel();

        seller.setId(model.getValueAt(SellerTable.getSelectedRow(), 0).toString());
        seller.setSPassword(model.getValueAt(SellerTable.getSelectedRow(), 1).toString());
        seller.setName(model.getValueAt(SellerTable.getSelectedRow(), 2).toString());
        seller.setSGender(model.getValueAt(SellerTable.getSelectedRow(), 3).toString());

        SID.setText(seller.getId());
        SPassword.setText(seller.getSPassword());
        SName.setText(seller.getName());
        SGender.setSelectedItem(seller.getSGender());

        SID.setEditable(false);
    }//GEN-LAST:event_SellerTableMouseClicked

    private void PriceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PriceActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_PriceActionPerformed

    private void SPasswordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SPasswordActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_SPasswordActionPerformed

    private void SGenderActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SGenderActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_SGenderActionPerformed

    private void ProductActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ProductActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ProductActionPerformed

    private void TopSellerTableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TopSellerTableMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_TopSellerTableMouseClicked

    private void SellHistoryTableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SellHistoryTableMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_SellHistoryTableMouseClicked

    private void TopProductTableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TopProductTableMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_TopProductTableMouseClicked

    private void QtyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_QtyActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_QtyActionPerformed

    //adding the specific text fields on the file 
    private void ProductAddMethod(String id, String name, String price, String qty, String cat) {
        try {
            FileWriter Writer = new FileWriter("table.txt", true);
            Writer.write(id + "/" + name + "/" + price + "/" + qty + "/" + cat);
            Writer.write(System.getProperty("line.separator"));
            Writer.close();

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, "Error in Adding Data to Txt File(757)");
        }

    }

    private void ProductDeleteMethod(String id, String name, String price, String qty, String cat) {
        String SpecificString = id.trim() + "/" + name.trim() + "/" + price.trim() + "/" + qty.trim() + "/" + cat.trim(), currentString;
        try {
            FileReader fRead = new FileReader("table.txt");
            BufferedReader fReadBuffer = new BufferedReader(fRead);
            FileWriter fWrite = new FileWriter("temp.txt",true);
            BufferedWriter fWriteBuffer = new BufferedWriter(fWrite);
            while ((currentString = fReadBuffer.readLine()) != null) {
                if (currentString.equals(SpecificString)) {
                    continue;
                }
                fWriteBuffer.write(currentString);
                fWriteBuffer.newLine();
            }

            fReadBuffer.close();
            fWriteBuffer.close();
            File originalFile = new File("table.txt");
            File tempFile = new File("temp.txt");
            originalFile.delete();
            tempFile.renameTo(originalFile);
           
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error in Deleting Data from Txt File(757)");
        }
    }

    private void ProductEDeleteMethod(String id, String name, String price, String qty, String cat) {
        String SpecificString = id.trim() + "/" + name.trim() + "/" + price.trim() + "/" + qty.trim() + "/" + cat.trim(), currentString;
        try {
            FileReader fRead = new FileReader("table.txt");
            BufferedReader fReadBuffer = new BufferedReader(fRead);
            FileWriter fWrite = new FileWriter("temp.txt", true);
            BufferedWriter fWriteBuffer = new BufferedWriter(fWrite);

            while ((currentString = fReadBuffer.readLine()) != null) {
                String SpecificId = currentString.substring(0, 5);
                if (SpecificId.equals(id)) {
                    continue;
                }
                fWriteBuffer.write(currentString);
                fWriteBuffer.newLine();
            }
            fReadBuffer.close();
            fWriteBuffer.close();
            File originalFile = new File("table.txt");
            originalFile.delete();
            File tempFile = new File("temp.txt");
            tempFile.renameTo(originalFile);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error in Deleting Data from Txt File(757)");
        }
    }

    private void SellingAddMethod(String ID, String Password, String Name, String Gender) {
        try {
            FileWriter Writer = new FileWriter("Seller.txt", true);
            Writer.write(ID + "/" + Password + "/" + Name + "/" + Gender);
            Writer.write(System.getProperty("line.separator"));
            Writer.close();

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, "Error in Adding Data to Txt File(757)");
        }

    }

    private void SellingDeleteMethod(String Id, String Password, String Name, String Gender) {
        String SpecificString = Id + "/" + Password + "/" + Name + "/" + Gender, currentString;

        File originalFile = new File("Seller.txt");
        File tempFile = new File("Temp1.txt");
        try {
            FileReader fRead = new FileReader(originalFile);
            BufferedReader fReadBuffer = new BufferedReader(fRead);
            FileWriter fWrite = new FileWriter(tempFile,true);
            BufferedWriter fWriteBuffer = new BufferedWriter(fWrite);
            while ((currentString = fReadBuffer.readLine()) != null) {
                if ((currentString.equals(SpecificString))) {
                    continue;
                }

                fWriteBuffer.write(currentString);
                fWriteBuffer.newLine();

            }
            
            fReadBuffer.close();
            fWriteBuffer.close();
            originalFile.delete();
            tempFile.renameTo(originalFile);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error in Deleting Data from Txt File(757)");
        }
    }

    private void SellingEDeleteMethod(String Id, String Password, String Name, String Gender) {
        String SpecificString = Id.trim() + "/" + Password.trim() + "/" + Name.trim() + "/" + Gender.trim(), currentString;
        try {
            FileReader fRead = new FileReader("Seller.txt");
            BufferedReader fReadBuffer = new BufferedReader(fRead);
            FileWriter fWrite = new FileWriter("Temp1.txt", true);
            BufferedWriter fWriteBuffer = new BufferedWriter(fWrite);

            while ((currentString = fReadBuffer.readLine()) != null) {
                String SpecificId = currentString.substring(0, 5);
                if (SpecificId.equals(Id)) {
                    continue;
                }
                fWriteBuffer.write(currentString);
                fWriteBuffer.newLine();
            }
            fReadBuffer.close();
            fWriteBuffer.close();
            File originalSellerFile = new File("Seller.txt");
            originalSellerFile.delete();
            File tempSellerFile = new File("Temp1.txt");
            tempSellerFile.renameTo(originalSellerFile);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error in Deleting Data from Txt File(757)");
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton ADDPRODUCT;
    private javax.swing.JButton CLEAR;
    private javax.swing.JTextField Cat;
    private javax.swing.JButton DELETE;
    private javax.swing.JButton EDIT;
    private javax.swing.JButton Log;
    private javax.swing.JButton Log1;
    private javax.swing.JTextField Name;
    private javax.swing.JTextField Price;
    private javax.swing.JTextField Product;
    private javax.swing.JTable ProductTable;
    private javax.swing.JTextField Qty;
    private javax.swing.JComboBox<String> SGender;
    private javax.swing.JTextField SID;
    private javax.swing.JTextField SName;
    private javax.swing.JTextField SPassword;
    private javax.swing.JTable SellHistoryTable;
    private javax.swing.JButton SellerAdd;
    private javax.swing.JButton SellerClear;
    private javax.swing.JButton SellerDelete;
    private javax.swing.JTable SellerTable;
    private javax.swing.JButton SellerUpdate;
    private javax.swing.JTable TopProductTable;
    private javax.swing.JTable TopSellerTable;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JTabbedPane jTabbedPane1;
    // End of variables declaration//GEN-END:variables
}
