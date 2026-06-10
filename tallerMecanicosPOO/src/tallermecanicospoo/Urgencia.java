/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tallermecanicospoo;

/**
 *
 * @author Sexxxrvio
 */
public class Urgencia extends Trabajo {

    static String[] codigosPrioridad = {"A", "B", "C"};

    private String codigo;

    public Urgencia(int id, String descripcion, String codigo) {
        super(id, descripcion);
        this.codigo = codigo;
    }

    public String getCodigo() {
        return codigo;
    }

    public double getPrecio() {
        if (codigo.equals("A")) {
            return getHoras() * 30 * 1.5;
        } else {
            return getHoras() * 30;
        }
    }

    public int getPlazo() {
        return 3; // urgencias tienen plazo corto
    }

    public void mostrarUrgencia() {
        System.out.println("-- Urgencia --");
        mostrar(); // llama al mostrar() heredado de Trabajo
        System.out.println("Codigo prioridad: " + codigo);
        System.out.println("Precio total: " + getPrecio());
        System.out.println("Plazo: " + getPlazo() + " dias");
        System.out.println("Codigos disponibles: " + codigosPrioridad[0] + ", " + codigosPrioridad[1] + ", " + codigosPrioridad[2]);
    }
}
