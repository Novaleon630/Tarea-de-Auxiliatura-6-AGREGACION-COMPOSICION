package ejercicio.pkg1.agregacion;
/**
 *
 * @author Nivardo Roman Leon Dueñas
 */
public class Edificio {
    private String nombre;
    private double superficie;
    private int cantDep;
    private Departamento[] deps;
    private Parqueo parqueo; // agregación

    public Edificio(String nombre, double superficie, int cantDep, Departamento[] departamentos) {
        this.nombre = nombre;
        this.superficie = superficie;
        this.cantDep = cantDep;
        this.deps = new Departamento[100];
        for (int i = 0; i < cantDep && i < departamentos.length; i++) {
            this.deps[i] = departamentos[i];
        }
        this.parqueo = null;
    }

    public void agregarParqueo(Parqueo p) {
        this.parqueo = p;
    }

    public void mostrar() {
        System.out.println("=== EDIFICIO: " + nombre + " ===");
        System.out.println("Superficie: " + superficie + " m^2, Cantidad de departamentos: " + cantDep);
        for (int i = 0; i < cantDep; i++) {
            System.out.println("\n--- Departamento " + (i+1) + " ---");
            deps[i].mostrar();
        }
        if (parqueo != null) {
            System.out.println("\n--- PARQUEO ---");
            parqueo.mostrar();
        }
    }

    // ----- Métodos para los puntos del ejercicio -----

    // b) Mostrar el departamento que tenga más habitaciones del piso Y
    public void mostrarDepartamentoConMasHabitacionesPorPiso(int pisoY) {
        Departamento mejor = null;
        int maxHab = -1;
        for (int i = 0; i < cantDep; i++) {
            if (deps[i].getNroPiso() == pisoY) {
                int habs = deps[i].getNroHabitacion();
                if (habs > maxHab) {
                    maxHab = habs;
                    mejor = deps[i];
                }
            }
        }
        if (mejor == null) {
            System.out.println("No hay departamentos en el piso " + pisoY);
        } else {
            System.out.println("Departamento con mas habitaciones del piso " + pisoY + ":");
            mejor.mostrar();
        }
    }

    // c) Agregar un Mueble al Departamento con número de puerta Z del piso X
    public boolean agregarMuebleADepartamento(int pisoX, int puertaZ, int indiceHabitacion, Mueble mueble) {
        for (int i = 0; i < cantDep; i++) {
            if (deps[i].getNroPiso() == pisoX && deps[i].getNroPuerta() == puertaZ) {
                deps[i].agregarMuebleAHabitacion(indiceHabitacion, mueble);
                return true;
            }
        }
        System.out.println("No se encontro el departamento con piso " + pisoX + " y puerta " + puertaZ);
        return false;
    }

    // d) Mostrar el/los departamentos con más muebles (total de muebles en todas sus habitaciones)
    public void mostrarDepartamentosConMasMuebles() {
        if (cantDep == 0) return;
        int maxMuebles = -1;
        // Primero encontrar el máximo
        for (int i = 0; i < cantDep; i++) {
            int total = deps[i].getTotalMuebles();
            if (total > maxMuebles) maxMuebles = total;
        }
        if (maxMuebles == 0) {
            System.out.println("ningun departamento tiene muebles.");
            return;
        }
        System.out.println("Departamento(s) con " + maxMuebles + " muebles:");
        for (int i = 0; i < cantDep; i++) {
            if (deps[i].getTotalMuebles() == maxMuebles) {
                deps[i].mostrar();
            }
        }
    }

    // e) Mostrar el nombre de la habitación con más muebles del piso Z
    public void mostrarHabitacionConMasMueblesPorPiso(int pisoZ) {
        String nombreHabitacion = null;
        int maxMuebles = -1;
        for (int i = 0; i < cantDep; i++) {
            if (deps[i].getNroPiso() == pisoZ) {
                Habitacion[] habs = deps[i].getHabitaciones();
                for (int j = 0; j < deps[i].getNroHabitacion(); j++) {
                    int cant = habs[j].getCantMuebles();
                    if (cant > maxMuebles) {
                        maxMuebles = cant;
                        nombreHabitacion = habs[j].getNombre();
                    }
                }
            }
        }
        if (nombreHabitacion == null) {
            System.out.println("No hay habitaciones en el piso " + pisoZ);
        } else {
            System.out.println("La habitacion con mas muebles (" + maxMuebles + ") en el piso " + pisoZ + " es: " + nombreHabitacion);
        }
    }

    // f) Eliminar los departamentos que tengan una cantidad prima de habitaciones
    public void eliminarDepartamentosConCantidadPrimaDeHabitaciones() {
        int nuevosCant = 0;
        Departamento[] nuevosDeps = new Departamento[100];
        for (int i = 0; i < cantDep; i++) {
            int numHab = deps[i].getNroHabitacion();
            if (!esPrimo(numHab)) {
                nuevosDeps[nuevosCant] = deps[i];
                nuevosCant++;
            }
        }
        this.deps = nuevosDeps;
        this.cantDep = nuevosCant;
        System.out.println("Se eliminaron los departamentos con numero primo de habitaciones.");
    }

    private boolean esPrimo(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }
}