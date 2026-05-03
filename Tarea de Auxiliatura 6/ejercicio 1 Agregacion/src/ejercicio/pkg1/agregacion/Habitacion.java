package ejercicio.pkg1.agregacion;

/**
 *
 * @author Nivardo Roman Leon Dueñas
 */
public class Habitacion {

    private String nombre;
    private double tamanio;
    private int cantMuebles;
    private Mueble muebles[];//Agregacion.

    public Habitacion() {
        this.nombre = "sin nombre";
        this.tamanio = 0;
        this.cantMuebles = 0;
        this.muebles = new Mueble[100];
    }

    public Habitacion(String nombre, double tamanio) {
        this.nombre = nombre;
        this.tamanio = tamanio;
        //agregacion de un vector de muebles;
        this.cantMuebles = 0;
        //aca vendran los obj agregados pero en primera 
        //este vector esta vacio por defecto.
        this.muebles = new Mueble[100];

    }

    public void mostrar() {
        System.out.println("Habitacion: " + nombre + " (" + this.tamanio + " m^2)");
        if (cantMuebles == 0) {
            System.out.println("  Sin muebles");
        } else {
            System.out.println("  Muebles (" + cantMuebles + "):");
            for (int i = 0; i < cantMuebles; i++) {
                System.out.print("    ");
                muebles[i].mostrar();
            }
        }
    }

    public void agregarMueble(Mueble m) {
        if (cantMuebles < 100) {
            muebles[cantMuebles] = m;
            cantMuebles++;
        } else {
            System.out.println("No caben mas muebles en esta habitacion");
        }
    }

    public int getCantMuebles() {
        return cantMuebles;
    }

    public String getNombre() {
        return nombre;
    }

    // Para acceder a los muebles si es necesario
    public Mueble[] getMuebles() {
        return muebles;
    }

}
