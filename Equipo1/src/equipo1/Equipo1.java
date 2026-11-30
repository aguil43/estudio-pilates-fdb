/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package equipo1;

import Manager.Connector;
import Manager.ReadDB;
import Manager.CreateDB;
import Manager.DeleteDB;
import Manager.UpdateDB;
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
        CreateDB cr = new CreateDB(con);
        DeleteDB dl = new DeleteDB(con);
        UpdateDB up = new UpdateDB(con);
        
        int[] indexes = {0, 2, 3};
        
        // Read db test
//        rd.readTable(StrongTable.persona.class);
//        System.out.println("--------------------------");
//        rd.readTable(StrongTable.persona.class, indexes);
//        System.out.println("--------------------------");
//        rd.readTable(WeakTable.sala.class, indexes);
//        System.out.println("--------------------------");
//        rd.readTable(WeakTable.sesion.class, indexes);
//        System.out.println("--------------------------");
//        rd.readRowTable(StrongTable.persona.class, 0, "1");

        // Create db test
//        Object[] values = {"0", "Yanelli", "", "Avila", "", "2026-10-06"};
//        cr.insertAllValues(StrongTable.persona.class, values);

        // Delete db test
//        dl.deleteValue(StrongTable.persona.class, 0, 5);
        
        // Update db test
//        up.updateTable(StrongTable.persona.class, 1, "Alejandro", 0, 1);
    }
}
