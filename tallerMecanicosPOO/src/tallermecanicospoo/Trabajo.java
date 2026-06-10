
package tallermecanicospoo;

public class Trabajo {

    protected int id;
    protected String descripcion;
    protected int horas;
    protected boolean finalizado;

    public Trabajo(int id, String descripcion) {
        this.id = id;
        this.descripcion = descripcion;
        this.horas = 0;
        this.finalizado = false;
    }

    public double getPrecio() {
        return 0.0;
    }

    public int getPlazo() {
        return 0;
    }

    // Getters y Setters existentes...
    public int getId() {
        return id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public int getHoras() {
        return horas;
    }

    public boolean isFinalizado() {
        return finalizado;
    }

    public void finalizar() {
        this.finalizado = true;
    }

    public void aumentarHoras(int h) {
        if (!finalizado) {
            horas += h;
        } else {
            System.out.println("Trabajo finalizado, no se pueden aumentar horas.");
        }
    }

    public void mostrar() {
        System.out.println("ID: " + id);
        System.out.println("Descripcion: " + descripcion);
        System.out.println("Horas: " + horas);
        System.out.println("Finalizado: " + finalizado);

    }
}
