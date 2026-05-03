package ejercicio.pkg1.agregacion;

/**
 *
 * @author Nivardo Roman Leon Dueñas
 */
public class Mueble {

    private String tipo, material;

    public Mueble() {
        tipo = "sofa";
        material = "cuero";
    }

    public Mueble(String tipo, String material) {
        this.tipo = tipo;
        this.material = material;
    }

    public void mostrar() {
        System.out.println("tipo: " + tipo + " " + "de: " + material);
        
    }

    public String getTipo() {
        return tipo;
    }

    public String getMaterial() {
        return material;
    }
    

}
