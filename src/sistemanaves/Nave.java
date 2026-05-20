package sistemanaves;

public abstract class Nave implements Comparable<Nave> {

    protected String nombre;
    protected int capacidadTripulacion;
    protected int anioLanzamiento;

    public Nave(String nombre, int capacidadTripulacion, int anioLanzamiento) {
        this.nombre = nombre;
        this.capacidadTripulacion = capacidadTripulacion;
        this.anioLanzamiento = anioLanzamiento;
    }
    
    public String mostrarNave() {
        return "nombre=" + nombre +
               ", capacidadTripulacion=" + capacidadTripulacion +
               ", anioLanzamiento=" + anioLanzamiento;
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Nave nuevaNave = (Nave) obj;

        return this.nombre.equals(nuevaNave.nombre)
                && this.anioLanzamiento == nuevaNave.anioLanzamiento;
    }

    @Override
    public int compareTo(Nave n) {
        int diferenciaAnio = n.anioLanzamiento - this.anioLanzamiento;

        if (diferenciaAnio != 0) {
            return diferenciaAnio;
        }
        return n.capacidadTripulacion - this.capacidadTripulacion;
    }

}