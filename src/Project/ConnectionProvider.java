/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Project;
import java.sql.*;
import java.util.Properties;
import javax.swing.JOptionPane;

/**
 *
 * @author ashvi
 */
public class ConnectionProvider {
    public static Connection getCon(){
        try {
            Class.forName("org.apache.derby.jdbc.EmbeddedDriver");
//               Connection con=DriverManager.getConnection("jdbc:derby://localhost:1527/hoteldb","root","Hacker@007");
//                Connection con=DriverManager.getConnection("jdbc:derby:D:\\hoteldb","root","Hacker@007");
                Connection con=DriverManager.getConnection("jdbc:derby:C:\\Program Files (x86)\\Hotel Management\\hoteldata","root","12345");
               return con;
        } catch (Exception e) {
            return null;
        }
        
    }
}

//  Adjust the connection URL as needed for your environment
//tring url = "jdbc:derby:C:\\hoteldbc";
        
//getConnection to build connection

//drivermanager is a driver which helps in building connection
          
//forName: to call class, double quotes for its path
      

