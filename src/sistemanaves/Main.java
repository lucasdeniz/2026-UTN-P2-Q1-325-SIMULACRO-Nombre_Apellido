
package sistemanaves;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        int opcion;
        ArrayList<Nave> naves = new ArrayList<>();
        Hangar hangar = new Hangar();

        Exploracion e = new Exploracion("Explora", 6, 2024,TipoMision.CONTACTO);
        Carguero c = new Carguero("Cargo", 3, 2020, 2000);
        CruceroEstelar ce = new CruceroEstelar("Crucero", 10, 2026,1500);
        
        do{
            opcion = hangar.mostrarMenu();
            switch(opcion){
                case 1: hangar.subMenuCrearNave();break;
                case 2: System.out.println(hangar.mostrarNaves());break;
                case 3: hangar.iniciarExploracion();break;
                default : break;
            }
        }while(opcion != 7);
        
        
        //hangar.subMenuCrearNave();
        //System.out.println(hangar.mostrarNaves());
        
    }
}
