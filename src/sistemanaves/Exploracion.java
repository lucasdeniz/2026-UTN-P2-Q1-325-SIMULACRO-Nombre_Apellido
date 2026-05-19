
package sistemanaves;


public class Exploracion extends Nave{
    private TipoMision mision;
    
    public Exploracion(String nombre, int capacidadTripulacion, int anioLanzamiento, TipoMision mision) {
        super(nombre, capacidadTripulacion, anioLanzamiento);
        this.mision = mision;
    }
    
    @Override
    public String mostrarNave() {
        return "Exploracion{" + "mision=" + mision + " " + super.mostrarNave() + '}';
    }
    
    
    
    
}
