/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tallermecanicospoo;

/**
 *
 * @author Sexxxrvio
 */
public class Revision extends Trabajo {

    public Revision(int id, String descripcion) {
        super(id, descripcion);
    }

    public double getPrecio() {
        return getHoras() * 30 + 20;
    }

    public int getPlazo() {
        return 7;
    }

    public void mostrarRevision() {
        System.out.println("-- Revision --");
        mostrar(); // llama al mostrar() heredado de Trabajo
        System.out.println("Precio total: " + getPrecio());
        System.out.println("Plazo: " + getPlazo() + " dias");
    }
}
