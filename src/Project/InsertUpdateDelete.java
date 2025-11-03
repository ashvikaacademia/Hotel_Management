/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Project;
import java.awt.HeadlessException;
import java.sql.*;
import javax.swing.JOptionPane;

/**
 *
 * @author ashvi
 */
public class InsertUpdateDelete {
    //to insert,del,update
    public static void setData(String query,String message){
        //try and catch are keywords
//        try {
//            //this tries something that is written
//            Connection con=ConnectionProvider.getCon();
//            //Connection is already type; defined in the drivers
//            Statement st=con.createStatement();
//            //changes query to object and then execution
//            st.executeUpdate(query);
//            //execute update: it enters things in database 
//            //execute query: it takes out data and gives it to us 
//            if (!message.equals("")){
//                JOptionPane.showMessageDialog(null, message);
//            }
//           
//            // it is a keyword
//        } 
//        catch (HeadlessException | SQLException e) {
//             JOptionPane.showMessageDialog(null, e);
//        }

        try (Connection con = ConnectionProvider.getCon(); 
        Statement st = con.createStatement()) {
        
        // Optional: Enable auto-commit if transactions are not needed
        con.setAutoCommit(true); 
        
        // Execute the update query
        st.executeUpdate(query);
        
        // Display message if provided
        if (!message.equals("")) {
            JOptionPane.showMessageDialog(null, message);
        }
        
    } 
           catch (SQLException e) {
        // Catch and print the exception
                  JOptionPane.showMessageDialog(null, "An error occurred: " + e.getMessage());
    }
       
    }

    
}
