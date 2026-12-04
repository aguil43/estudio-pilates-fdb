/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Manager;

import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.Date;
import java.time.LocalDate;
import Utils.SqlTypes;
import javax.swing.JOptionPane;

/**
 *
 * @author aguil
 */
public class UpdateDB {
    
    private Connector con;
    
    public UpdateDB(Connector _con){
        this.con = _con;
    }
    
    public <E extends Enum<E>> void updateTable(Class<E> table, int col, String value, int colCond, int cond){
        String query = "UPDATE " + table.getSimpleName() + " SET " + table.getEnumConstants()[col] + " =?" + " WHERE " + table.getEnumConstants()[colCond] + " =?";
        int[] types = SqlTypes.tableTypes(table);
        
        try{
            con.connect();
            PreparedStatement statement = con.getCon().prepareStatement(query);
            if(value == null || value.equals("")){
                statement.setNull(1, types[col]);
            }else{
                switch(types[col]){
                    case 4 -> statement.setInt(1, Integer.parseInt(value));
                    case 12 -> statement.setString(1, value);
                    case 91 -> statement.setDate(1, Date.valueOf(LocalDate.parse(value)));
                    case 8 -> statement.setDouble(1, Double.parseDouble(value));
                }
            }
            statement.setInt(2, cond);
            statement.executeUpdate();
            System.out.println(statement.toString());
            JOptionPane.showMessageDialog(null, "Datos actualizados correctamente");
        }catch(SQLException e){
            System.out.println("Error al actualizar: " + e.getMessage());
            JOptionPane.showMessageDialog(null, "Error al actualizar: " + e.getMessage());
        }catch(Exception e){
            System.out.println("Error en los datos: " + e.getMessage());
        }finally{
            con.disconnect();
        }
    }
    
    public <E extends Enum<E>> void updateTableWithAnd(Class<E> table, int col, String value, int colCond, int cond, int colCond2, int cond2){
        String query = "UPDATE " + table.getSimpleName() + " SET " + table.getEnumConstants()[col] + " =?" + " WHERE " + table.getEnumConstants()[colCond] + " =? AND " + table.getEnumConstants()[colCond2] + " =?";
        int[] types = SqlTypes.tableTypes(table);
        
        try{
            con.connect();
            PreparedStatement statement = con.getCon().prepareStatement(query);
            if(value == null || value.equals("")){
                statement.setNull(1, types[col]);
            }else{
                switch(types[col]){
                    case 4 -> statement.setInt(1, Integer.parseInt(value));
                    case 12 -> statement.setString(1, value);
                    case 91 -> statement.setDate(1, Date.valueOf(LocalDate.parse(value)));
                    case 8 -> statement.setDouble(1, Double.parseDouble(value));
                }
            }
            statement.setInt(2, cond);
            statement.setInt(3, cond2);
            statement.executeUpdate();
            System.out.println(statement.toString());
            JOptionPane.showMessageDialog(null, "Datos actualizados correctamente");
        }catch(SQLException e){
            System.out.println("Error al actualizar " + e.getMessage());
            JOptionPane.showMessageDialog(null, "Error al actualizar " + e.getMessage());
        }catch(Exception e){
            System.out.println("Error en los datos: " + e.getMessage());
        }finally{
            con.disconnect();
        }
    }
    
}
