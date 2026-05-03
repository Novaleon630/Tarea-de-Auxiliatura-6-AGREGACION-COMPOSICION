package ejercicio.pkg1.agregacion;

/**
 *
 * @author Nivardo Roman Leon Dueñas
 */
public class Ejercicio1Agregacion {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Habitacion hab1 = new Habitacion("Sala", 30);
        Habitacion hab2 = new Habitacion("Cocina", 15);
        Habitacion hab3 = new Habitacion("Dormitorio", 20);
        
        // 2. Crear departamentos y agregar habitaciones
        Departamento dep1 = new Departamento(101, 1); // piso 1, puerta 101
        dep1.agregarHabitacion(hab1);
        dep1.agregarHabitacion(hab2);
        
        Departamento dep2 = new Departamento(102, 1); // piso 1, puerta 102
        dep2.agregarHabitacion(hab3);
        
        Departamento dep3 = new Departamento(201, 2); // piso 2, puerta 201
        dep3.agregarHabitacion(new Habitacion("Estudio", 12));
        dep3.agregarHabitacion(new Habitacion("Baño", 8));
        dep3.agregarHabitacion(new Habitacion("Terraza", 25)); // 3 habitaciones (primo)
        
        // 3. Crear edificio con los departamentos
        Edificio edificio = new Edificio("Torre Central", 500, 3, new Departamento[]{dep1, dep2, dep3});
        
        // a) Agregar parqueo al edificio
        Parqueo p1 = new Parqueo(50, 2, 5.0, new String[]{"ABC123", "XYZ789"});
        edificio.agregarParqueo(p1);
        
        // b) Mostrar departamento con más habitaciones del piso Y (ejemplo piso 1)
        System.out.println("=== b) Piso 1: departamento con mas habitaciones ===");
        edificio.mostrarDepartamentoConMasHabitacionesPorPiso(1);
        
        // c) Agregar un mueble al departamento con puerta Z del piso X (piso 1, puerta 101, a la habitación índice 0)
        Mueble sillon = new Mueble("sillon", "Tela");
        edificio.agregarMuebleADepartamento(1, 101, 0, sillon);
        // agregar otro mueble a la misma habitación para probar
        edificio.agregarMuebleADepartamento(1, 101, 0, new Mueble("Mesa ratona", "Madera"));
        
        // d) Mostrar departamento(s) con más muebles
        System.out.println("\n=== d) Departamento(s) con mas muebles ===");
        edificio.mostrarDepartamentosConMasMuebles();
        
        // e) Mostrar nombre de la habitación con más muebles del piso Z (piso 1)
        System.out.println("\n=== e) habitacion con mas muebles en piso 1 ===");
        edificio.mostrarHabitacionConMasMueblesPorPiso(1);
        
        // f) Eliminar departamentos con cantidad prima de habitaciones
        System.out.println("\n=== f) Eliminar departamentos con numero primo de habitaciones ===");
        edificio.eliminarDepartamentosConCantidadPrimaDeHabitaciones();
        System.out.println("despues de eliminar, edificio queda:");
        edificio.mostrar();
                
        
        
        
    }

}
