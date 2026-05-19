
package sistemanaves;

public class Nave implements Comparable<Nave>{
    protected String nombre;
    protected int capacidadTripulacion;
    protected int anioLanzamiento;

    public Nave(String nombre, int capacidadTripulacion, int anioLanzamiento) {
        this.nombre = nombre;
        this.capacidadTripulacion = capacidadTripulacion;
        this.anioLanzamiento = anioLanzamiento;
    }

    public String mostrarNave() {
        return "Nave{" + "nombre=" + nombre + ", capacidadTripulacion=" + capacidadTripulacion + ", anioLanzamiento=" + anioLanzamiento + '}';
    }
    
    @Override
    public boolean equals(Object obj){
        if(this == obj){
            return true;
        }
        if(obj == null || getClass() != obj.getClass()){
            return false;
        } 
        Nave nuevaNave = (Nave)obj;
        return this.nombre.equals(nuevaNave) && this.anioLanzamiento == nuevaNave.anioLanzamiento;
    }
    
    @Override
    public int compareTo(Nave n) {
        int anioLanzamiento = n.anioLanzamiento - this.anioLanzamiento;
        
        if(anioLanzamiento != 0){
            return anioLanzamiento;
        }
        
        return n.capacidadTripulacion - this.capacidadTripulacion;
    }
    
}
