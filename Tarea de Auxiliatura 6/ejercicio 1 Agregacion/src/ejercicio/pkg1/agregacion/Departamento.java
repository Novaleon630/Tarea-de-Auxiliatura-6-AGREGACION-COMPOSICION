package ejercicio.pkg1.agregacion;


public class Departamento {

    private int nroPuerta, nroHabitacion, nroPiso;
    private Habitacion[] hab; // composición

    public Departamento() {
        this.nroPuerta = 0;
        this.nroPiso = 0;
        this.nroHabitacion = 0;
        this.hab = new Habitacion[100];
    }

    public Departamento(int nroPuerta, int nroPiso) {
        this.nroPuerta = nroPuerta;
        this.nroPiso = nroPiso;
        this.nroHabitacion = 0;
        this.hab = new Habitacion[100];
    }

    // Agregar una habitación al departamento
    public void agregarHabitacion(Habitacion h) {
        if (nroHabitacion < 100) {
            hab[nroHabitacion] = h;
            nroHabitacion++;
        }
    }

    public void mostrar() {
        System.out.println("Departamento: Piso " + nroPiso + ", Puerta " + nroPuerta);
        System.out.println("  Cantidad de habitaciones: " + nroHabitacion);
        for (int i = 0; i < nroHabitacion; i++) {
            System.out.print("    ");
            hab[i].mostrar();
        }
    }

    // Agregar un mueble a una habitación específica (por índice)
    public void agregarMuebleAHabitacion(int indiceHabitacion, Mueble m) {
        if (indiceHabitacion >= 0 && indiceHabitacion < nroHabitacion) {
            hab[indiceHabitacion].agregarMueble(m);
        } else {
            System.out.println("indice de habitacion ivalido");
        }
    }

    // Obtener el total de muebles en todo el departamento
    public int getTotalMuebles() {
        int total = 0;
        for (int i = 0; i < nroHabitacion; i++) {
            total += hab[i].getCantMuebles();
        }
        return total;
    }

    // Getters
    public int getNroPuerta() {
        return nroPuerta;
    }

    public int getNroPiso() {
        return nroPiso;
    }

    public int getNroHabitacion() {
        return nroHabitacion;
    }

    public Habitacion[] getHabitaciones() {
        return hab;
    }
}
