/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Manager;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 *
 * @author aguil
 */
public class ReadDB {
    
    private Connector con;
    
    public ReadDB(){}
    
    public ReadDB(Connector _con){
        this.con = _con;
    }
    
    // Read all the columns of a table
    public <E extends Enum<E>> void readTable(Class<E> table){
        String query = "SELECT * FROM " + table.getSimpleName() + ";";
        E[] columns = table.getEnumConstants();
//        System.out.println("Tabla: " + table.getSimpleName());
//        for(E col: columns){
//            System.out.println("Columna: " + col.name() + " | Pos: " + col.ordinal());
//        }
        System.out.println(query);
        makeQuery(table, query);
    }
    
    public <E extends Enum<E>> void readTable(Class<E> table, int[] cols){
        String query = "SELECT ";
        E[] columns = table.getEnumConstants();
        int i = 0;
        for(E col: columns){
            if(col.ordinal() == cols[i]){
                if(cols[cols.length - 1] == col.ordinal()){
                    query += col.name() + " ";
                    break;
                }else if(col.ordinal() == cols[i]){
                    query += col.name() + ", ";
                    i++;
                }
            }
        }
        query += "FROM " + table.getSimpleName() + ";";
        System.out.println(query);
        makeQuery(table, query);
    }
    
    public <E extends Enum<E>> void readRowTable(Class<E> table, int col,String cond){
        String query = "SELECT * FROM " + table.getSimpleName() + " WHERE " + table.getEnumConstants()[col] + "=?;";
        System.out.println(query);
        makeQuery(table, query, cond);
    }
    
    public <E extends Enum<E>> ArrayList makeQuery(Class<E> table, String query){
        ArrayList<Object[]> result = new ArrayList();
        try{
            con.connect();
            PreparedStatement statement = con.getCon().prepareStatement(query);
            
            ResultSet set = statement.executeQuery();
            int rowLen = set.getMetaData().getColumnCount();
            
            while(set.next()){
                Object[] row = new Object[rowLen];
                for(int i = 0; i < rowLen; i++){
                    row[i] = set.getObject(i + 1);
                }
                result.add(row);
            }
            
            con.disconnect();
                
//            E[] columns = table.getEnumConstants();
//            for(int i = 0; i < result.size(); i++){
//                for(int j = 0; j < rowLen; j++){
//                    System.out.println(columns[j].name() + " : " + result.get(i)[j]);
//                }
//            }
        }catch(SQLException e){
            System.out.println("Error was occurred at execution time: " + e.getMessage());
        }
        return result;
    }
    
    public <E extends Enum<E>> ArrayList makeQuery(Class<E> table, String query, String cond){
        ArrayList<Object[]> result = new ArrayList();
        try{
            con.connect();
            PreparedStatement statement = con.getCon().prepareStatement(query);
            statement.setInt(1, Integer.parseInt(cond));
            
            ResultSet set = statement.executeQuery();
            int rowLen = set.getMetaData().getColumnCount();
            
            while(set.next()){
                Object[] row = new Object[rowLen];
                for(int i = 0; i < rowLen; i++){
                    row[i] = set.getObject(i + 1);
                }
                result.add(row);
            }
            
            con.disconnect();
//            E[] columns = table.getEnumConstants();
//            for(int i = 0; i < result.size(); i++){
//                for(int j = 0; j < columns.length; j++){
//                    System.out.println(columns[j].name() + " : " + result.get(i)[j]);
//                }
//            }
                
        }catch(SQLException e){
            System.out.println("Error was occurred at execution time 2: " + e.getMessage());
        }
        return result;
    }
}