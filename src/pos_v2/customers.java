
package pos_v2;


import com.mysql.jdbc.Statement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import java.sql.ResultSet;

public class customers{

    // Method to insert customer data
    public static void addCustomer(int p_id, String p_name, String p_category, String p_phone) {
       
    Connection conn = null;
    
     conn = (Connection) db.mycon();
          PreparedStatement pstmt = null;

        try {
            // Establish database connection
           
           

            // SQL Query
            String sql = "INSERT INTO customers (Customer_Id, Customer_Name, Type, Cell_Number) VALUES (?, ?, ?, ?)";
            pstmt = conn.prepareStatement(sql);
            
            pstmt.setInt(1, p_id);
            pstmt.setString(2, p_name);
            pstmt.setString(3, p_category);
            pstmt.setString(4, p_phone);

            // Execute query
            int rowsInserted = pstmt.executeUpdate();
            if (rowsInserted > 0) {
                JOptionPane.showMessageDialog(null, "Customer added!");
            } else {
                JOptionPane.showMessageDialog(null, "Insertion failed.");
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Invalid number format: " + e.getMessage());
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        } finally {
            // Close resources
            try {
                if (pstmt != null) pstmt.close();
                if (conn != null) conn.close();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, "Error closing connection: " + ex.getMessage());
            }
        }
    }
    
    
    
    
    
    




 
    public static void updateCustomer(int p_id, String p_name, String p_category, String p_phone) {
        Connection conn = null;
        PreparedStatement pstmt = null;

        JTable table = null;
        try {
         
            conn = (Connection) db.mycon();
           int selectedRow = table.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(null, "Please select a product to delete.");
                return;
            }

     
            String sql = "UPDATE customers SET Customer_Name = ?, Type = ?, Cell_Number = ? WHERE Customer_Id = ?";
            pstmt = conn.prepareStatement(sql);
            
            pstmt.setString(1, p_name);
            pstmt.setString(2, p_category);
            pstmt.setString(3, p_phone);
            pstmt.setInt(4, p_id); 

        
            int rowsUpdated = pstmt.executeUpdate();
            if (rowsUpdated > 0) {
                JOptionPane.showMessageDialog(null, "Customer details updated!");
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
    
    
    
 



 
    public static void deleteCustomer(int p_id) {
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
           
            conn = (Connection) db.mycon();
            if (conn == null) {
                JOptionPane.showMessageDialog(null, "Database connection failed.");
                return;
            }

          
            String sql = "DELETE FROM customers WHERE Customer_Id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, p_id); 

          
            int rowsDeleted = pstmt.executeUpdate();
            if (rowsDeleted > 0) {
                JOptionPane.showMessageDialog(null, "Customer deleted successfully!");
            } else {
                JOptionPane.showMessageDialog(null, "Deletion failed! Customer ID not found.");
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Invalid number format: " + e.getMessage());
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        } finally {
            // Close resources
            try {
                if (pstmt != null) pstmt.close();
                if (conn != null) conn.close();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, "Error closing connection: " + ex.getMessage());
            }
        }
    }
    
    

  
    public static void loadCustomers(JTable table) {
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
            String query = "SELECT * FROM customers";
            st = (Statement) conn.createStatement();
            rs = st.executeQuery(query);

            // Get Table Model
            DefaultTableModel model = (DefaultTableModel) table.getModel();
            model.setRowCount(0); // Clear existing data

            // Populate JTable with database records
            while (rs.next()) {
                String id = String.valueOf(rs.getInt("Customer_Id"));
                String name = rs.getString("Customer_Name");
                String userType = rs.getString("Type");
                String phone = rs.getString("Cell_Number");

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
    
    

    
    
    
