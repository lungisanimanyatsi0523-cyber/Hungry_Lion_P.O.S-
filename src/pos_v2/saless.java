/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pos_v2;

import com.mysql.jdbc.PreparedStatement;
import com.mysql.jdbc.Statement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author TECH-LINK
 */
public class saless {
    
    
    
   public static void loadSuppliers(JTable table) {
    Connection conn = null;
    Statement st = null;
    ResultSet rs = null;

    try {
        Class.forName("com.mysql.jdbc.Driver");
        conn = (Connection) db.mycon();
        if (conn == null) {
            System.out.println("Database connection failed.");
            return;
        }

        String query = "SELECT Product_Name, Description, Quantity, Price FROM products WHERE Product_ID=1005";
        st = (Statement) conn.createStatement();
        rs = st.executeQuery(query);

        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0);

        while (rs.next()) {
            String name = rs.getString("Product_Name");
            String phone = rs.getString("Description");
            int currentQuantity = rs.getInt("Quantity");
            String price = rs.getString("Price");

            if (currentQuantity > 0) {
                int newQuantity = currentQuantity - 1;

                // Update the quantity in the database
                String updateQuery = "UPDATE products SET Quantity = " + newQuantity + " WHERE Product_ID = 1005";
                st.executeUpdate(updateQuery);
            }

            // Add row to the table with the updated quantity
            String tbData[] = {name, phone, String.valueOf(currentQuantity), price};
            model.addRow(tbData);
        }

    } catch (ClassNotFoundException e) {
        System.out.println("JDBC Driver not found: " + e.getMessage());
    } catch (SQLException e) {
        System.out.println("Database error: " + e.getMessage());
    } catch (Exception e) {
        System.out.println("Error: " + e.getMessage());
    }
}
   
   
     public static void loadSponsors(JTable jTable1,String name,String descr,int quant,int price) {
         
            try {
            Class.forName("com.mysql.jdbc.Driver");
            
            com.mysql.jdbc.Connection con=(com.mysql.jdbc.Connection) db.mycon();
              DefaultTableModel model  = (DefaultTableModel ) jTable1.getModel();
              
              for(int i=0;i<model.getRowCount();i++){
                  name = model.getValueAt(i, 0).toString();
                  descr=model.getValueAt(i, 1).toString();
                  quant=(int) model.getValueAt(i, 2);
                  price=(int)model.getValueAt(i, 3);
                  
                  String insert= "Insert into sales (Name,Description,Quantity,Price) values (?, ?,?,?)";
                  PreparedStatement st = (PreparedStatement) con.prepareStatement(insert);
                  st.setString(1, name);
                  st.setString(2, descr);
                  st.setInt(3, quant);
                  st.setInt(4, price);
                  
                  st.execute();
                  model.setRowCount(0);
              }
        } catch (Exception ex) {
           
            JOptionPane.showMessageDialog(null, ex);
            
        }
        
         
         
         
     }
   
}
