
package pos_v2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;







public class db {
    
 public static Connection mycon(){

Connection con = null;


try{
    
   Class.forName("com.mysql.jdbc.Driver");
    
    
   con = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/pos","root","");
    
    if (con == null) {
  
    JOptionPane.showMessageDialog(null, "Database failed");
    
}}
    catch(ClassNotFoundException | SQLException e){
    System.out.print(e);
}


return con;


}   
 
 
 public void getDetails(){
     
     
 }
 
 
}



//try {
//    Class.forName("com.mysql.cj.jdbc.Driver");
//    con = DriverManager.getConnection("jdbc:mysql://localhost:3306/your_database", "your_username", "your_password");
//} catch (Exception e) {
////    JOptionPane.showMessageDialog(this, "Database connection failed:");
// 
//JOptionPane.showMessageDialog(null, "couldnt connect");
//
//
//}
//  return con;   
// 
// }}


