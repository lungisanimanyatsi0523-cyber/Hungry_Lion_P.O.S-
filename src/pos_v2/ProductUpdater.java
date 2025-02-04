/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pos_v2;

import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class ProductUpdater {
    
    private JTable table;
    private Connection dbConnection;
    private JTextField nameField, priceField, quantityField; // Additional input fields

    // Constructor
    public ProductUpdater(JTable table, Connection dbConnection, JTextField nameField, JTextField priceField, JTextField quantityField) {
        this.table = table;
        this.dbConnection = dbConnection;
        this.nameField = nameField;
        this.priceField = priceField;
        this.quantityField = quantityField;
    }

    // Method to update product details
    public void updateProduct() {
        try {
            int selectedRow = table.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(null, "Please select a product to update.");
                return;
            }

            Object prod = table.getValueAt(selectedRow, 0); // Get Product_ID from first column
            int id = Integer.parseInt(prod.toString());

            String newName = nameField.getText();
            double newPrice = Double.parseDouble(priceField.getText());
            int newQuantity = Integer.parseInt(quantityField.getText());

            // SQL Update Query
            String sql = "UPDATE products SET Product_Name = ?, Price = ?, Quantity = ? WHERE Product_ID = ?";
            PreparedStatement pstmt = dbConnection.prepareStatement(sql);
            pstmt.setString(1, newName);
            pstmt.setDouble(2, newPrice);
            pstmt.setInt(3, newQuantity);
            pstmt.setInt(4, id);

            int rowsUpdated = pstmt.executeUpdate();
            pstmt.close();

            if (rowsUpdated > 0) {
                JOptionPane.showMessageDialog(null, "Product updated successfully.");

                // Update JTable row
                DefaultTableModel model = (DefaultTableModel) table.getModel();
                model.setValueAt(newName, selectedRow, 1);  // Update Name column
                model.setValueAt(newPrice, selectedRow, 2); // Update Price column
                model.setValueAt(newQuantity, selectedRow, 3); // Update Quantity column
            } else {
                JOptionPane.showMessageDialog(null, "No product found with the given ID.");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}