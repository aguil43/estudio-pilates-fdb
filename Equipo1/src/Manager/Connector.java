/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Manager;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author aguil
 */
public class Connector {
    private Connection con;
    
    public Connector(){
        this.con = null;
    }
    
    public Connection getCon(){
        return this.con;
    }
    
    public void connect(){
        String url = "jdbc:mysql://localhost:3306/equipo1?useSSL=false&serverTimezone=UTC";
        String user = "root";
        String passwd = "root123.";
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            this.con = DriverManager.getConnection(url, user, passwd);
            System.out.println("Session is connected");
        }catch(ClassNotFoundException e){
            JOptionPane.showMessageDialog(null, "MySQL Driver not found: " + e.getMessage());
        }catch(SQLException e){
            JOptionPane.showMessageDialog(null, "Connection errror: " + e.getMessage());
        }
    }
    
    public void disconnect(){
        try{
            if(this.con != null && !this.con.isClosed()){
                this.con.close();
                System.out.println("Session is disconnected");
            }
        }catch(SQLException e){
            System.out.println("Session isn't disconnected because: " + e.getMessage());
        }catch(Exception e){
            System.out.println("Error:" + e.getMessage());
        }
    }
}
