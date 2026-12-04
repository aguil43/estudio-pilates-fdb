/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Manager;

import java.sql.PreparedStatement;
import java.sql.Date;
import java.sql.SQLException;
import java.time.LocalDate;
import Utils.SqlTypes;
import javax.swing.JOptionPane;

/**
 *
 * @author aguil
 */
public class CreateDB {
    
    private Connector con;
    
    public CreateDB(Connector _con){
        this.con = _con;
    }
    
    public <E extends Enum<E>> void insertAllValues(Class<E> table, Object[] values){
        String query = "INSERT INTO " + table.getSimpleName() + " VALUES ( ?";
        E[] names = table.getEnumConstants();
        for(int i = 0; i < names.length - 1; i++){
            query += ", ?";
        }
        query += ");";
        int[] types = SqlTypes.tableTypes(table);
        try{
            con.connect();
            PreparedStatement statement = con.getCon().prepareStatement(query);
            for(int i = 0; i < types.length; i++){
                System.out.println("Column name: " +  names[i].name() + " | Type: " + types[i]);
                if(values[i] == null){
                    statement.setNull(i + 1, types[i]);
                    continue;
                }
                if(values[i].equals("")){
                    statement.setNull(i + 1, types[i]);
                    continue;
                }
                switch(types[i]){
                    case 4 -> statement.setInt(i + 1, Integer.parseInt(values[i].toString()));
                    case 12 -> statement.setString(i + 1, values[i].toString());
                    case 91 -> statement.setDate(i + 1, Date.valueOf(LocalDate.parse(values[i].toString())));
                    case 8 -> statement.setDouble(i + 1, Double.parseDouble(values[i].toString()));
                }
            }
            statement.executeUpdate();
            System.out.println("Valores registrados en " + table.getSimpleName() + " Exitosamente");
            JOptionPane.showMessageDialog(null, "Valores registrados en " + table.getSimpleName() + " Exitosamente");
            con.disconnect();
        }catch(SQLException e){
            System.out.println("Error al tratar de insertar: " + e.getMessage());
            JOptionPane.showMessageDialog(null, "Error al tratar de insertar: " + e.getMessage());
        }catch(Exception e){
            System.out.println("Error en los datos: " + e.getMessage());
        }finally{
            con.disconnect();
        }
    }
}
