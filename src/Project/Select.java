/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Project;
import java.sql.*;
import javax.swing.JOptionPane;

/**
 *
 * @author ashvi
 */
public class Select {
    public static ResultSet getData(String query){
        Connection con=null;
        Statement st=null;
        ResultSet rs=null;
        try{
             con=ConnectionProvider.getCon();
            //Connection is already type; defined in the drivers
            st=con.createStatement();
            //for gettin data, it stores data, like an arraylist
            rs=st.executeQuery(query);
            return rs;
        }
        catch(Exception e){
              JOptionPane.showMessageDialog(null, e);
            JOptionPane.showMessageDialog(null, "problem in select!");
            return null;
        }
    }
}

