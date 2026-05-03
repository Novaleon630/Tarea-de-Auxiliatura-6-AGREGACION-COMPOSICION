package ejercicio.pkg1.agregacion;
import java.util.*;
/**
 *
 * @author Nivardo Roman Leon Dueñas
 */
public class Parqueo {
    private int capacidad, cantAuto;
    private String[] parkeo; // placas
    private double precioH;

    public Parqueo() {
        this.capacidad = 100;
        this.cantAuto = 0;
        this.parkeo = new String[100];
        this.precioH = 10.0;
    }

    public Parqueo(int capacidad, int cantAuto, double precioH, String[] placas) {
        this.capacidad = capacidad;
        this.cantAuto = cantAuto;
        this.precioH = precioH;
        this.parkeo = new String[100];
        for (int i = 0; i < cantAuto && i < placas.length; i++) {
            this.parkeo[i] = placas[i];
        }
    }

    public void mostrar() {
        System.out.println("Parqueo: capacidad " + capacidad + ", autos actuales: " + cantAuto + ", precio/h: " + precioH);
        for (int i = 0; i < cantAuto; i++) {
            System.out.println("  Placa: " + parkeo[i]);
        }
    }
}