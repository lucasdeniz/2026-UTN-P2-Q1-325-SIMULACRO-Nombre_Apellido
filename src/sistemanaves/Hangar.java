
package sistemanaves;

import java.util.ArrayList;
import java.util.Scanner;

public class Hangar {
    private ArrayList<Nave> naves;
    Scanner entrada = new Scanner(System.in);
    
    public static int validaPesoCarga(int valor){
        if(valor > 100 && valor < 500){
            return valor;
        }
        else if(valor < 100){
            return 100;
        }
        else{
            return 500;
        }
    }
    
    public Hangar(){
        naves = new ArrayList<>();
    }
    
    public int mostrarMenu(){
        System.out.println("=== MENU DE GESTION DE EXPEDICIONES ESPACIALES ===");
        System.out.println("1. Agregar Nave");
        System.out.println("2. Mostrar todas las naves");
        System.out.println("3. Iniciar Exploracion");
        System.out.println("4. Mostrar naves ordenadas por nombre");
        System.out.println("5. Mostrar naves ordenadas por Lanzamiento");
        System.out.println("6. Mostrar naves ordenadas por tripulacion");
        System.out.println("7. Salir");
        System.out.print("Seleccione una opcion : ");
        return entrada.nextInt();
    }
    
    public void iniciarExploracion(){
        
        if(naves != null){
            System.out.println("\n\nSe inicio el protocolo de Mision...");
            System.out.println("Los cruceros NO tienen misiones...");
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
            System.out.println();
        }
    }
    
    public String mostrarNaves(){
        StringBuilder sb = new StringBuilder();
        if(naves != null){
            sb.append("\n").append("Naves Disponibles: ").append("\n");
            for(Nave n : naves){
                if(n != null){
                    sb.append(n.mostrarNave()).append("\n");
                }
            }
            sb.append("\n");
        }
        
        //java.util.Collections.sort(naves);
        return sb.toString();
    }
    
    private boolean agregarNave(Nave nave){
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
    
    public void subMenuCrearNave(){
        int tipoNave;
        int tipoMision;
        String nombre;
        int capacidadTripulacion;
        int anioLanzamiento;
        TipoMision mision;
        int capacidadCarga;
        int cantidadPasajeros;
        Nave nave;

        do{
            System.out.println("--- Tipo de nave ---");
            System.out.println("1. Nave de exploracion");
            System.out.println("2. Carguero");
            System.out.println("3. Crucero Estelar");
            System.out.print("Seleccione tipo de nave: ");
            tipoNave = entrada.nextInt();
        }while(tipoNave < 1 || tipoNave > 3);
        entrada.nextLine();
        if(tipoNave == 1){
            System.out.println("Ingrese nombre de la nave: ");
            nombre = entrada.nextLine();
            System.out.println("Ingrese capacidad de tripulacion de la nave: ");
            capacidadTripulacion = entrada.nextInt();
            entrada.nextLine();
            System.out.println("Ingrese anio lanzamiento de la nave: ");
            anioLanzamiento = entrada.nextInt();
            entrada.nextLine();
            System.out.println("Ingrese mision de la nave: ");
            
            do{
            System.out.println("--- Tipo de Mision ---");
            System.out.println("1. CARTOGRAFIA");
            System.out.println("2. INVESTIGACION");
            System.out.println("3. CONTACTO");
            System.out.print("Seleccione tipo de mision: ");
            tipoMision = entrada.nextInt();
            }while(tipoMision < 1 || tipoMision > 3);
            
            entrada.nextLine();
            if(tipoMision == 1) mision = TipoMision.CARTOGRAFIA;
            else if(tipoMision == 2) mision = TipoMision.INVESTIGACION;
            else mision = TipoMision.CONTACTO;
            
            nave = new Exploracion(nombre, capacidadTripulacion, anioLanzamiento, mision);
        }
        else if(tipoNave == 2){
            System.out.println("Ingrese nombre de la nave: ");
            nombre = entrada.nextLine();
            System.out.println("Ingrese capacidad de tripulacion de la nave: ");
            capacidadTripulacion = entrada.nextInt();
            entrada.nextLine();
            System.out.println("Ingrese anio lanzamiento de la nave: ");
            anioLanzamiento = entrada.nextInt();
            entrada.nextLine();
            do{
                System.out.println("Ingrese capacidad de carga de la nave: ");
                capacidadCarga = validaPesoCarga(entrada.nextInt());
                entrada.nextLine();
            }
            while(capacidadCarga < 100 || capacidadCarga > 500);
            
            nave = new Carguero(nombre, capacidadTripulacion, anioLanzamiento, capacidadCarga);
        }
        else{
            System.out.println("Ingrese nombre de la nave: ");
            nombre = entrada.nextLine();
            System.out.println("Ingrese capacidad de tripulacion de la nave: ");
            capacidadTripulacion = entrada.nextInt();
            entrada.nextLine();
            System.out.println("Ingrese anio lanzamiento de la nave: ");
            anioLanzamiento = entrada.nextInt();
            entrada.nextLine();
            System.out.println("Ingrese cantidad de pasajeros de la nave: ");
            cantidadPasajeros = entrada.nextInt();
            entrada.nextLine();
            
            nave = new CruceroEstelar(nombre, capacidadTripulacion, anioLanzamiento, cantidadPasajeros);
        }
        if(agregarNave(nave)){
            System.out.println("La nave se agrego.");
        }
        else{
            System.out.println("No se pudo agregar la nave");
        }

    }
}
