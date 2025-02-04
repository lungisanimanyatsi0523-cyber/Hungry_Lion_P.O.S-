/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pos_v2;

import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class ProductDeleter {
    private JTable table;
    private Connection dbConnection;

    // Constructor
    public ProductDeleter(JTable table, Connection dbConnection) {
        this.table = table;
        this.dbConnection = dbConnection;
    }

    // Method to delete product
    public void deleteProduct() {
        try {
            // Check if the table has rows
            if (table.getRowCount() == 0) {
                JOptionPane.showMessageDialog(null, "No products available to delete.");
                return;
            }

            int selectedRow = table.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(null, "Please select a product to delete.");
                return;
            }

            // Get Product_ID from selected row (Assuming ID is in the first column)
            Object prod = table.getValueAt(selectedRow, 0);
            int id = Integer.parseInt(prod.toString());

            System.out.println("Deleting Product ID: " + id);

            String sql = "DELETE FROM products WHERE Product_ID = ?";
            PreparedStatement pstmt = dbConnection.prepareStatement(sql);
            pstmt.setInt(1, id);

            int rowsDeleted = pstmt.executeUpdate();
            pstmt.close();

            if (rowsDeleted > 0) {
                JOptionPane.showMessageDialog(null, "Product deleted successfully.");
                
                // Remove row from JTable
                DefaultTableModel model = (DefaultTableModel) table.getModel();
                model.removeRow(selectedRow);
            } else {
                JOptionPane.showMessageDialog(null, "No product found with the given ID.");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
            System.out.println("Error: " + e.getMessage());
        }
    }
}