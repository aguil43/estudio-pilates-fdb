/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Manager;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author aguil
 */
public class DeleteDB {
    
    private Connector con;
    
    public DeleteDB(Connector _con){
        this.con = _con;
    }
    
    public <E extends Enum<E>> void deleteValue(Class<E> table, int col, int cond){
        String query = "DELETE FROM " + table.getSimpleName() + " WHERE " + table.getEnumConstants()[col] + "=?;";
        try{
            con.connect();
            PreparedStatement statement = con.getCon().prepareStatement(query);
            statement.setInt(1, cond);
            statement.executeUpdate();
            System.out.println("Registro eliminado de " + table.getSimpleName() + "con " + table.getEnumConstants()[col] + " = " + cond);
            JOptionPane.showMessageDialog(null, "Registro eliminado de " + table.getSimpleName() + "con " + table.getEnumConstants()[col] + " = " + cond);
        }catch(SQLException e){
            System.out.println("Error al eliminar registro: " + e.getMessage());
            JOptionPane.showMessageDialog(null, "Error al eliminar registro: " + e.getMessage());
        }catch(Exception e){
            System.out.println("Error en los datos: " + e.getMessage());
        }finally{
            con.disconnect();
        }
    }
    
    public <E extends Enum<E>> void deleteValueWithAnd(Class<E> table, int col, int cond, int col2, int cond2){
        String query = "DELETE FROM " + table.getSimpleName() + " WHERE " + table.getEnumConstants()[col] + "=? AND " + table.getEnumConstants()[col2] + "=?;";
        try{
            con.connect();
            PreparedStatement statement = con.getCon().prepareStatement(query);
            statement.setInt(1, cond);
            statement.setInt(2, cond2);
            statement.executeUpdate();
            System.out.println("Registro eliminado de " + table.getSimpleName() + "con " + table.getEnumConstants()[col] + " = " + cond + " y " + table.getEnumConstants()[col2] + " = " + cond2);
            JOptionPane.showMessageDialog(null, "Registro eliminado de " + table.getSimpleName() + "con " + table.getEnumConstants()[col] + " = " + cond + " y " + table.getEnumConstants()[col2] + " = " + cond2);
        }catch(SQLException e){
            System.out.println("Error al eliminar registro: " + e.getMessage());
            JOptionPane.showMessageDialog(null, "Error al eliminar registro: " + e.getMessage());
        }catch(Exception e){
            System.out.println("Error en los datos: " + e.getMessage());
        }finally{
            con.disconnect();
        }
    }
    
    public <E extends Enum<E>> void deleteValueWithAnd(Class<E> table, int col, int cond, int col2, int cond2, int col3, int cond3){
        String query = "DELETE FROM " + table.getSimpleName() + " WHERE " + table.getEnumConstants()[col] + "=? AND " + table.getEnumConstants()[col2] + "=? AND " + table.getEnumConstants()[col3] + "=?;";
        try{
            con.connect();
            PreparedStatement statement = con.getCon().prepareStatement(query);
            statement.setInt(1, cond);
            statement.setInt(2, cond2);
            statement.setInt(3, cond3);
            statement.executeUpdate();
            System.out.println("Registro eliminado de " + table.getSimpleName());
            JOptionPane.showMessageDialog(null, "Registro eliminado de " + table.getSimpleName());
        }catch(SQLException e){
            System.out.println("Error al eliminar registro: " + e.getMessage());
            JOptionPane.showMessageDialog(null, "Error al eliminar registro: " + e.getMessage());
        }catch(Exception e){
            System.out.println("Error en los datos: " + e.getMessage());
        }finally{
            con.disconnect();
        }
    }
    
}
