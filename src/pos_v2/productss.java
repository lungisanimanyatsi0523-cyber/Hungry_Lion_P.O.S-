/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pos_v2;

/**
 *
 * @author TECH-LINK
 */
import com.mysql.jdbc.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class productss {

    // You likely have a DBConnection class like this (or similar)
    private  String DBConnection; 

    public productss() {
     
    }

    public void addProduct(int p_id, String p_name, String p_category, String p_descr, int p_qua, int p_price) throws SQLException {

        Connection conn = null;
        PreparedStatement pstmt = null;

       try{
            db.mycon();

            String sql = "INSERT INTO products (Product_ID, Product_Name, Category, Description, Quantity, Price) VALUES (?, ?, ?, ?, ?, ?)";
            pstmt = conn.prepareStatement(sql);

         
            pstmt.setString(1, p_name);
            pstmt.setString(2, p_category);
            pstmt.setString(3, p_descr);
            pstmt.setInt(4, p_qua);
            pstmt.setInt(5, p_price);

            int rowsInserted = pstmt.executeUpdate();

            if (rowsInserted > 0) {
                JOptionPane.showMessageDialog(null, "Product added!");
            } else {
                JOptionPane.showMessageDialog(null, "Product insertion failed.");
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Invalid number format: " + e.getMessage());
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        } finally {
            // Close resources in a finally block to ensure they are always closed
            try {
                if (pstmt != null) pstmt.close();
                if (conn != null) conn.close();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, "Error closing connection: " + ex.getMessage());
            }
        }
    }
}