/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dbConn;

import java.sql.*;
import javax.swing.JOptionPane;

/**
 *
 * @author TECH-LINK
 */
public class conn {
    
    
    Connection co = null;
    
    
    public Connection getConnection(){
        
        try{
            
            Class.forName("com.mysql.jdbc.Driver");
            co=DriverManager.getConnection("jdbc:mysql://localhost:3306/hungry_lion","root","");
            JOptionPane.showMessageDialog(null,"Connection success!!");
            
            
            
            
        }catch(Exception e){
 JOptionPane.showMessageDialog(null,e);

        }
        
        
        
return co;        
    }
    
}
