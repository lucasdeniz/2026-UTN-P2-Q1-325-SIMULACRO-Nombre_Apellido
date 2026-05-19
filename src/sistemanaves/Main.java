
package sistemanaves;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        ArrayList<Nave> naves = new ArrayList<>();
        Hangar hangar = new Hangar();
        Nave nave = new Nave("Generica1", 5, 2022);
        Exploracion e = new Exploracion("Explora", 6, 2024,TipoMision.CONTACTO);
        Carguero c = new Carguero("Cargo", 3, 2020, 2000);
        CruceroEstelar ce = new CruceroEstelar("Crucero", 10, 2026,1500);
        
        /*
        java.util.Collections.sort(naves);
        for(Nave n : naves){
            System.out.println(n.mostrarNave());
        }
        */
        hangar.agregarnave(nave);
        hangar.agregarnave(c);
        hangar.agregarnave(e);
        hangar.agregarnave(ce);
        hangar.agregarnave(e);
        
        System.out.println(hangar.mostrarNaves());
        hangar.iniciarExploracion();

    }
}
