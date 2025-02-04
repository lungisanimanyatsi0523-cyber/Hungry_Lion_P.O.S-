/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pos_v2;

import java.sql.ResultSet;

/**
 *
 * @author TECH-LINK
 */
public class countClients {
   

    
  public int  countClients(){
        int rowCount=0;
        try{
                
            
        Class.forName("com.mysql.jdbc.Driver");
       java.sql.Connection conn=db.mycon();
       java.sql.Statement st= conn.createStatement();
       
       
       String countRows ="SELECT COUNT(*) AS rowCount FROM customers";
       ResultSet rs =st.executeQuery(countRows);
       
       if(rs.next()){
            rowCount =rs.getInt("rowCount");
         
       }
        
        rs.close();
        st.close();
       conn.close();
        
        }catch(Exception e){
            e.printStackTrace();
        }

    
    return rowCount;


}
}

    
    
    
    
    
    

