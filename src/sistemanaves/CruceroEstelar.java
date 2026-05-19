
package sistemanaves;


public class CruceroEstelar extends Nave{
    private int cantidadPasajeros;
    
    public CruceroEstelar(String nombre, int capacidadTripulacion, int anioLanzamiento, int cantidadPasajeros) {
        super(nombre, capacidadTripulacion, anioLanzamiento);
        this.cantidadPasajeros = cantidadPasajeros;
    }
    
    @Override
    public String mostrarNave() {
        return "Crucero Estelar{" + "cantidadPasajeros=" + cantidadPasajeros + " " + super.mostrarNave() + '}';
    }
}