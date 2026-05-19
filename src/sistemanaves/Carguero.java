
package sistemanaves;


public class Carguero extends Nave{
    private int capacidadCarga;
    
    public Carguero(String nombre, int capacidadTripulacion, int anioLanzamiento, int capacidadCarga) {
        super(nombre, capacidadTripulacion, anioLanzamiento);
        this.capacidadCarga = capacidadCarga;
    }

    
    
    @Override
    public String mostrarNave() {
        return "Carguero{" + "capacidadCarga=" + capacidadCarga + " " + super.mostrarNave() + '}';
    }
}
