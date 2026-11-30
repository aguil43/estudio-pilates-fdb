/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Utils;

import Manager.Connector;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;

/**
 *
 * @author aguil
 */
public class SqlTypes {
    
    private static final Connector con = new Connector();
    
    public static <E extends Enum<E>> int[] tableTypes(Class<E> table){
        String query = "SELECT * FROM " + table.getSimpleName() + " LIMIT 0;";
        int[] res = new int[table.getEnumConstants().length];
        try{
            con.connect();
            PreparedStatement statement = con.getCon().prepareStatement(query);
            
            ResultSet set = statement.executeQuery();
            ResultSetMetaData meta = set.getMetaData();
            for(int i = 0; i < res.length; i++){
                res[i] = meta.getColumnType(i + 1);
            }
            con.disconnect();
        }catch(SQLException e){
            System.out.println("Error al buscar los tipos de datos de la columna: " + e.getMessage());
        }
        
        
        return res;
    }
    
}
