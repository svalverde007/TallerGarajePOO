package tallermecanicospoo;

public class Reparacion extends Trabajo {

    private double precioMaterial;
    private String tipo;

    public Reparacion(int id, String descripcion, String tipo) {
        super(id, descripcion);
        this.precioMaterial = 0;
        this.tipo = tipo;
    }

    public double getPrecioMaterial() {
        return precioMaterial;
    }

    public String getTipo() {
        return tipo;
    }

    public void aumentarCosteMaterial(double coste) {
        if (!isFinalizado()) {
            precioMaterial += coste;
        } else {
            System.out.println("Trabajo finalizado, no se puede aumentar el coste.");
        }
    }

    public double getPrecio() {
        double precio = 0;
        if (tipo.equals("mecanica")) {
            precio = getHoras() * 30 + precioMaterial * 1.1;
        } else {
            precio = getHoras() * 30 + precioMaterial * 1.3;
        }
        return precio;
    }

    public int getPlazo() {
        int plazo = 0;
        if (tipo.equals("mecanica")) {
            plazo = 14;
        } else {
            plazo = 21;
        }
        return plazo;
    }

    public void mostrarReparacion() {
        System.out.println("-- Reparacion " + tipo + " --");
        mostrar(); 
        System.out.println("Precio material: " + precioMaterial);
        System.out.println("Precio total: " + getPrecio());
        System.out.println("Plazo: " + getPlazo() + " dias");
    }
}
