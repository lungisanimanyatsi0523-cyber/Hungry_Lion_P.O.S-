/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pos_v2;

import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.swing.JOptionPane;

/**
 *
 * @author TECH-LINK
 */
public class users {
    
    
    private String userId;
    private String name;
    private String username;
    private String email;
    private String phone;
    private String pass;

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPass() {
        return pass;
    }

    public void setPass(String pass) {
        this.pass = pass;
    }
    
    
    
    public void addUsers(String id,String nm,String unmae,String em,String ph,String pa){
        
        this.userId=id;
        this.name=nm;
        this.username=unmae;
        this.email=em;
        this.phone=ph;
        this.pass=pa;
        
          try {

            Connection conn = db.mycon(); 
            String sql = "INSERT INTO users (Id, Name, User_Name, Email, Phone, Password) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);

            pstmt.setString(1, id);
            pstmt.setString(2, nm);
            pstmt.setString(3, unmae);
            pstmt.setString(4, em);
            pstmt.setString(5, ph);
            pstmt.setString(6, pa);

            int rowsInserted = pstmt.executeUpdate();
            if (rowsInserted > 0) {
                JOptionPane.showMessageDialog(null, "User account created!");
            }

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
        }

        
    }
    
    
        public void updateUsers(String id,String nm,String unmae,String em,String ph,String pa){
        
        this.userId=id;
        this.name=nm;
        this.username=unmae;
        this.email=em;
        this.phone=ph;
        this.pass=pa;
      try {
         

         
            Connection conn = db.mycon(); 
            String sql = "UPDATE users SET Name = ?, User_Name = ?, Email = ?, Phone = ?, Password = ? WHERE Id = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);

  
            pstmt.setString(1, id);   // Name
            pstmt.setString(2, nm);   // User_Name
            pstmt.setString(3, unmae);  // Email
            pstmt.setString(4, em);  // Phone
            pstmt.setString(5, ph);   // Password
            pstmt.setString(6, pa);     

            // Execute the update query
            int rowsUpdated = pstmt.executeUpdate();
            if (rowsUpdated > 0) {
                JOptionPane.showMessageDialog(null, "User account updated!");
            } else {
                JOptionPane.showMessageDialog(null, "No user found with the given ID.");
            }

            // Close resources
            pstmt.close();
            conn.close();

        } catch (Exception e) {
            // Print the error for debugging purposes
            System.out.println("Error: " + e.getMessage());
        }

    
        }  
        
        
        
          public void delUsers(String id,String nm,String unmae,String em,String ph,String pa){
        
        this.userId=id;
      
        
         try {
            // Retrieve input value
      

            // Ensure the database connection is established
            Connection conn = db.mycon(); // Ensure your `db.mycon()` method works correctly
            String sql = "DELETE FROM users WHERE Id = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);

            // Set the value for the placeholder
            pstmt.setString(1, id); // Id (used in WHERE clause)

            // Execute the delete query
            int rowsDeleted = pstmt.executeUpdate();
            if (rowsDeleted > 0) {
                JOptionPane.showMessageDialog( null,"User account deleted!");
            } else {
                JOptionPane.showMessageDialog(null, "No user found with the given ID.");
            }

            // Close resources
            pstmt.close();
            conn.close();

        } catch (Exception e) {
            // Print the error for debugging purposes
            System.out.println("Error: " + e.getMessage());
        }
        
        
          }
    
    
}
