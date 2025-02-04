/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pos_v2;

import com.mysql.jdbc.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;

/**
 *
 * @author TECH-LINK
 */
public class Login {
    
    private String username;
    private String password;
    Connection m=  (Connection) db.mycon();
         
                ResultSet rs = null;
    PreparedStatement pst = null;
    
    public void getDetails(String un, String ps){
        
        this.username=un;
        this.password=ps;
    
        
           try {
Class.forName("com.mysql.jdbc.Driver");
       

        

            // Query for the users table
            String userSql = "SELECT * FROM users WHERE User_Name=? AND Password=?";
            pst = m.prepareCall(userSql);
            
           
            pst.setString(1, un);
            pst.setString(2, ps);
            rs = pst.executeQuery();

            if (rs.next()) {
                JOptionPane.showMessageDialog(null, "User login successful");
                
               
//                 new see(jname.getText()).setVisible(true);
//                //                new POS().setVisible(true); // Open the user interface
//                //                this.setVisible(false);    // Close the current form
            } else {
                // If not a user, check the admin table
                String adminSql = "SELECT * FROM admin WHERE Name=? AND Code=?";
                pst = m.prepareCall(adminSql);
                pst.setString(1, un);
                pst.setString(2, ps);
                rs = pst.executeQuery();

                if (rs.next()) {
                    JOptionPane.showMessageDialog(null, "Admin login successful");
                    //                 new Admin_Dashborad().setVisible(true);
//                    new Admin_Dashborad(jname.getText()).setVisible(true);

                    //                 this.setVisible(false);
                } else {
                    JOptionPane.showMessageDialog(null, "Login failed");
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }

        
        
        
    }
    
    
   public void checkDetails(String uname, String pass){
       
       try {
          this.username=uname;
          this.password=pass;
            
             Class.forName("com.mysql.jdbc.Driver");
    
    
                 db.mycon();
            
            
            // Query for the users table
            String userSql = "SELECT * FROM users WHERE User_Name=? AND Password=?";
            pst = m.prepareCall(userSql);
            pst.setString(1, uname);
            pst.setString(2, pass);
            rs = pst.executeQuery();

            if (rs.next()) {
                JOptionPane.showMessageDialog(null, "User login successful");
//                new POS().setVisible(true); // Open the user interface
//                this.setVisible(false);    // Close the current form
            } else {
                // If not a user, check the admin table
                String adminSql = "SELECT * FROM admin WHERE Name=? AND Code=?";
                pst = m.prepareCall(adminSql);
                pst.setString(1, uname);
                pst.setString(2, pass);
                rs = pst.executeQuery();

                if (rs.next()) {
                    JOptionPane.showMessageDialog(null, "Admin login successful");
//                 new Admin_Dashborad().setVisible(true); 
//                 new Admin_Dashborad(jname.getText()).setVisible(true);

   new Terminal().setVisible(true);
        ;
                 
//                 this.setVisible(false);             
                } else {
                    JOptionPane.showMessageDialog(null, "Login failed");
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }

       
       
   }
    
}
