/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pos_v2;

import com.mysql.jdbc.Statement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author TECH-LINK
 */
public class supplierss {
    public static void loadSuppliers(JTable table) {
        Connection conn = null;
        Statement st = null;
        ResultSet rs = null;

        try {
            // Load MySQL JDBC Driver (Only needed for older versions)
            Class.forName("com.mysql.jdbc.Driver");

            // Establish database connection
            conn = (Connection) db.mycon();
            if (conn == null) {
                System.out.println("Database connection failed.");
                return;
            }

            // SQL Query
            String query = "SELECT * FROM suppliers";
            st = (Statement) conn.createStatement();
            rs = st.executeQuery(query);

            // Get Table Model
            DefaultTableModel model = (DefaultTableModel) table.getModel();
            model.setRowCount(0); // Clear existing data

            // Populate JTable with database records
            while (rs.next()) {
                String id = String.valueOf(rs.getInt("supplier_id"));
                String name = rs.getString("name");
                String userType = rs.getString("contact_person");
                String phone = rs.getString("phone");
                String addr = rs.getString("address");
                String city = rs.getString("city");
                String time = rs.getString("created_at");

                String tbData[] = {id, name, userType, phone};
                model.addRow(tbData);
            }

        } catch (ClassNotFoundException e) {
            System.out.println("JDBC Driver not found: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            // Close resources
            try {
                if (rs != null) rs.close();
                if (st != null) st.close();
                if (conn != null) conn.close();
            } catch (SQLException ex) {
                System.out.println("Error closing connection: " + ex.getMessage());
            }
        }
    }
}
