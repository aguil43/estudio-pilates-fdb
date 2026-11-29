/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package equipo1;

import Manager.Connector;
import Manager.ReadDB;
import Tables.StrongTable;

/**
 *
 * @author orteg
 */
public class Equipo1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Connector con = new Connector();
        ReadDB rd = new ReadDB(con);
        
        int[] indexes = {0, 2, 3};
        
        rd.readTable(StrongTable.persona.class, indexes);
        System.out.println("--------------------------");
        //rd.readTable(WeakTable.sesion.class);
//        System.out.println("--------------------------");
//        rd.readTable(WeakTable.sala.class, indexes);
//        System.out.println("--------------------------");
//        rd.readTable(WeakTable.sesion.class, indexes);
//        System.out.println("--------------------------");
//        rd.readRowTable(WeakTable.sesion.class, 0, "0");
    }
}
