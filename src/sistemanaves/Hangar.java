
package sistemanaves;

import java.util.ArrayList;

public class Hangar {
    private ArrayList<Nave> naves;
    
    public Hangar(){
        naves = new ArrayList<>();
    }
    
    public void iniciarExploracion(){
        
        if(naves != null){
            System.out.println("Se inicio el protocolo de Mision...");
            System.out.println("Las siguientes naves iniciaran una mision: ");
            for(Nave n : naves){
                if(n != null){
                    if(n instanceof Exploracion e){
                    System.out.println(e.mostrarNave());
                    }
                    if(n instanceof Carguero c){
                        System.out.println(c.mostrarNave());
                    }
                }
            }
        }
    }
    
    public String mostrarNaves(){
        StringBuilder sb = new StringBuilder();
        if(naves != null){
            for(Nave n : naves){
                if(n != null){
                    sb.append(n.mostrarNave()).append("\n");
                }
            }
        }
        
        //java.util.Collections.sort(naves);
        return sb.toString();
    }
    
    public boolean agregarnave(Nave nave){
        boolean agregar = true;
        if(naves != null){
            for(Nave n : naves){
                if(n.equals(nave)){
                    agregar = false;
                }
            }
            
            if(agregar){
                naves.add(nave);
            }
        }
        return agregar;
    }
}
