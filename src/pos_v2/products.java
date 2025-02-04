/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pos_v2;

import com.mysql.jdbc.Connection;
import com.mysql.jdbc.PreparedStatement;
import javax.swing.JOptionPane;
import java.sql.*;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author TECH-LINK
 */
public class products {
    
       ResultSet rs; 
       PreparedStatement pstmt;
    

    
          Connection c = (Connection) db.mycon();


       public static void addProductsr(int p_id, String p_name, String p_category, String p_descr,String p_qua,String p_pr) {
       
    java.sql.Connection conn = null;
    
     conn = (java.sql.Connection) db.mycon();
          java.sql.PreparedStatement pstmt = null;

        try {
          
            String sql = "INSERT INTO customers (Customer_Id, Customer_Name, Type, Cell_Number) VALUES (?, ?, ?, ?)";
            pstmt = conn.prepareStatement(sql);
            
            pstmt.setInt(1, p_id);
            pstmt.setString(2, p_name);
            pstmt.setString(3, p_category);
            pstmt.setString(4, p_descr);
            pstmt.setString(5, p_qua);
            pstmt.setString(6, p_pr);

            int rowsInserted = pstmt.executeUpdate();
            if (rowsInserted > 0) {
                JOptionPane.showMessageDialog(null, "Customer added!");
            } else {
                JOptionPane.showMessageDialog(null, "Insertion failed.");
            }

        } catch(Exception e){
            JOptionPane.showMessageDialog(null, e);
        }}
         
    
    public void getUpdated( DefaultTableModel model){

            String query = "SELECT * FROM products";
            
            try(Statement st =c.createStatement();
          ResultSet rs= st.executeQuery(query)){
                    model.setRowCount(0);
                    

            while (rs.next()) {

                String id=String.valueOf(rs.getInt("Product_ID"));
                
                
                String name = rs.getString("Product_Name");
                String userName = rs.getString("Category");
                String email = rs.getString("Description");
               String qua= String.valueOf(rs.getInt("Quantity"));
               String pri= String.valueOf(rs.getInt("Price"));

                // Add row to table
               
              String[] tbData={id,name,userName,email,qua,pri};
              model.addRow(tbData);
               
            }

            // Close resources
            rs.close();
            st.close();
            c.close();

        } catch (Exception e) {
            // Print error message
            System.out.println("Error: " + e.getMessage());
        }
   
        
        
    }


    
    private JTable jTable;
    private Connection dbConnection;

    // Constructor (Removed idField if not used)
    public void ProductDeleter(JTable jTable, Connection dbConnection) {
        this.jTable = jTable;
        this.dbConnection = dbConnection;
    }

    public void deleteProduct() {
        try {
            int selectedRow = jTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(null, "Please select a product to delete.");
                return;
            }

            Object prod = jTable.getValueAt(selectedRow, 0);
            int id = Integer.parseInt(prod.toString());

            System.out.println("Deleting Product ID: " + id);

            String sql = "DELETE FROM products WHERE Product_ID = ?";
            PreparedStatement pstmt = (PreparedStatement) dbConnection.prepareStatement(sql);
            pstmt.setInt(1, id);

            int rowsDeleted = pstmt.executeUpdate();
            pstmt.close();

            if (rowsDeleted > 0) {
                JOptionPane.showMessageDialog(null, "Product deleted successfully.");
                // Remove row from JTable
                DefaultTableModel model = (DefaultTableModel) jTable.getModel();
                model.removeRow(selectedRow);
            } else {
                JOptionPane.showMessageDialog(null, "No product found with the given ID.");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void updateProducts(int p_id, String p_name, String p_category, String p_descr,String p_quan,String p_price) {
       Connection conn = null;
        PreparedStatement pstmt = null;

        try {
         
            conn = (Connection) (java.sql.Connection) db.mycon();
            String sql = "UPDATE products SET Product_Name = ?, Category = ?, Description = ?,Quantity=?,	Price=? WHERE Product_ID = ?";
            pstmt = (PreparedStatement) conn.prepareStatement(sql);
             pstmt.setString(1, p_name);
            pstmt.setString(2, p_category);
            pstmt.setString(3, p_descr);
                        pstmt.setString(4, p_quan);
                        pstmt.setString(5, p_price);
                         pstmt.setInt(6, p_id); 
                   int rowsUpdated = pstmt.executeUpdate();
            if (rowsUpdated > 0) {
                JOptionPane.showMessageDialog(null, "Product details updated!");
            } else {
                JOptionPane.showMessageDialog(null, "Update failed! Customer ID not found.");
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Invalid number format: " + e.getMessage());
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        } finally {
            
            try {
                if (pstmt != null) pstmt.close();
                if (conn != null) conn.close();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, "Error closing connection: " + ex.getMessage());
            }
        }
    }
    
    
    
    
}
    
    
    

