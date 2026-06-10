/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tallermecanicospoo;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author Sexxxrvio
 */
public class Garaje {

    Scanner sc = new Scanner(System.in);

    private ArrayList<Reparacion> reparaciones;
    private ArrayList<Revision> revisiones;
    private ArrayList<Urgencia> urgencias;
    private int contadorId;

    public Garaje() {
        reparaciones = new ArrayList<>();
        revisiones = new ArrayList<>();
        urgencias = new ArrayList<>();
        contadorId = 0;

    }

    public void menu() {
        int opcion;
        do {
            System.out.println("\n=== GARAJE ===");
            System.out.println("1. Registrar trabajo");
            System.out.println("2. Aumentar horas");
            System.out.println("3. Aumentar coste de piezas");
            System.out.println("4. Finalizar trabajo");
            System.out.println("5. Mostrar trabajo");
            System.out.println("6. Consultar plazo");
            System.out.println("7. Mostrar todos");
            System.out.println("0. Salir");
            System.out.print("Opcion: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1 ->
                    registrarTrabajo();
                case 2 ->
                    aumentarHoras();
                case 3 ->
                    aumentarCosteMaterial();
                case 4 ->
                    finalizarTrabajo();
                case 5 ->
                    mostrarTrabajo();
                case 6 ->
                    consultarPlazo();
                case 7 ->
                    mostrarTodos();
                case 0 ->
                    System.out.println("Saliendo...");
                default ->
                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 0);
    }

    public void registrarTrabajo() {
        System.out.println("Tipo: 1-Rep.Mecanica  2-Chapa/Pintura  3-Revision  4-Urgencia");
        int tipo = sc.nextInt();
        sc.nextLine();
        System.out.print("Descripcion: ");
        String desc = sc.nextLine();

        switch (tipo) {
            case 1 -> {
                reparaciones.add(new Reparacion(contadorId, desc, "mecanica"));
                System.out.println("Registrada con ID: " + contadorId);
            }
            case 2 -> {
                reparaciones.add(new Reparacion(contadorId, desc, "chapa"));
                System.out.println("Registrada con ID: " + contadorId);
            }
            case 3 -> {
                revisiones.add(new Revision(contadorId, desc));
                System.out.println("Registrada con ID: " + contadorId);
            }
            case 4 -> {
                System.out.print("Codigo de prioridad (A, B o C): ");
                String codigo = sc.nextLine();
                urgencias.add(new Urgencia(contadorId, desc, codigo));
                System.out.println("Registrada con ID: " + contadorId);
            }
            default -> {
                System.out.println("Tipo no valido.");
                return;
            }
        }
        contadorId++;
    }

    public void aumentarHoras() {
        System.out.print("ID del trabajo: ");
        int id = sc.nextInt();
        System.out.print("Horas a anadir: ");
        int h = sc.nextInt();

        for (int i = 0; i < reparaciones.size(); i++) {
            if (reparaciones.get(i).getId() == id) {
                reparaciones.get(i).aumentarHoras(h);
                return;
            }
        }
        for (int i = 0; i < revisiones.size(); i++) {
            if (revisiones.get(i).getId() == id) {
                revisiones.get(i).aumentarHoras(h);
                return;
            }
        }
        for (int i = 0; i < urgencias.size(); i++) {
            if (urgencias.get(i).getId() == id) {
                urgencias.get(i).aumentarHoras(h);
                return;
            }
        }
        System.out.println("No encontrado.");
    }

    public void aumentarCosteMaterial() {
        System.out.print("ID de la reparacion: ");
        int id = sc.nextInt();
        System.out.print("Coste a anadir: ");
        double coste = sc.nextDouble();

        for (int i = 0; i < reparaciones.size(); i++) {
            if (reparaciones.get(i).getId() == id) {
                reparaciones.get(i).aumentarCosteMaterial(coste);
                return;
            }
        }
        System.out.println("No encontrado en reparaciones.");
    }

    public void finalizarTrabajo() {
        System.out.print("ID del trabajo: ");
        int id = sc.nextInt();

        for (int i = 0; i < reparaciones.size(); i++) {
            if (reparaciones.get(i).getId() == id) {
                reparaciones.get(i).finalizar();
                System.out.println("Trabajo finalizado.");
                return;
            }
        }
        for (int i = 0; i < revisiones.size(); i++) {
            if (revisiones.get(i).getId() == id) {
                revisiones.get(i).finalizar();
                System.out.println("Trabajo finalizado.");
                return;
            }
        }
        for (int i = 0; i < urgencias.size(); i++) {
            if (urgencias.get(i).getId() == id) {
                urgencias.get(i).finalizar();
                System.out.println("Trabajo finalizado.");
                return;
            }
        }
        System.out.println("No encontrado.");
    }

    public void mostrarTrabajo() {
        System.out.print("ID del trabajo: ");
        int id = sc.nextInt();

        for (int i = 0; i < reparaciones.size(); i++) {
            if (reparaciones.get(i).getId() == id) {
                reparaciones.get(i).mostrarReparacion();
                return;
            }
        }
        for (int i = 0; i < revisiones.size(); i++) {
            if (revisiones.get(i).getId() == id) {
                revisiones.get(i).mostrarRevision();
                return;
            }
        }
        for (int i = 0; i < urgencias.size(); i++) {
            if (urgencias.get(i).getId() == id) {
                urgencias.get(i).mostrarUrgencia();
                return;
            }
        }
        System.out.println("No encontrado.");
    }

    public void consultarPlazo() {
        System.out.print("ID del trabajo: ");
        int id = sc.nextInt();

        for (int i = 0; i < reparaciones.size(); i++) {
            if (reparaciones.get(i).getId() == id) {
                System.out.println("Plazo: " + reparaciones.get(i).getPlazo() + " dias");
                return;
            }
        }
        for (int i = 0; i < revisiones.size(); i++) {
            if (revisiones.get(i).getId() == id) {
                System.out.println("Plazo: " + revisiones.get(i).getPlazo() + " dias");
                return;
            }
        }
        for (int i = 0; i < urgencias.size(); i++) {
            if (urgencias.get(i).getId() == id) {
                System.out.println("Plazo: " + urgencias.get(i).getPlazo() + " dias");
                return;
            }
        }
        System.out.println("No encontrado.");
    }

    public void mostrarTodos() {
        if (reparaciones.isEmpty() && revisiones.isEmpty() && urgencias.isEmpty()) {
            System.out.println("No hay trabajos registrados.");
            return;
        }
        for (int i = 0; i < reparaciones.size(); i++) {
            reparaciones.get(i).mostrarReparacion();
            System.out.println("----------");
        }
        for (int i = 0; i < revisiones.size(); i++) {
            revisiones.get(i).mostrarRevision();
            System.out.println("----------");
        }
        for (int i = 0; i < urgencias.size(); i++) {
            urgencias.get(i).mostrarUrgencia();
            System.out.println("----------");
        }
    }
}
