/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.ejercicioscasa;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;

/**
 *
 * @author david
 */
public class EjerciciosCasa {

    enum Material {
        CAMARA, CONSOLA, PROYECTOR
    }

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        ejercicio4();
    }

    public static void ejercicio3() {

        System.out.println("¿Cuantas baterias vas a llevar?");
        int batteryNumber = sc.nextInt();
        int tama = batteryNumber;
        crearBaterias(tama);
    }

    public static void crearBaterias(int tama) {
        int[] generatedBatteries = new int[tama];
        int suma = 0;

        for (int i = 0; i < generatedBatteries.length; i++) {
            if (i % 2 == 0) {
                generatedBatteries[i] = ThreadLocalRandom.current().nextInt(60, 91);
                System.out.println("Bateria de Refuerzo ---> " + generatedBatteries[i] + " %");
            } else {
                generatedBatteries[i] = ThreadLocalRandom.current().nextInt(20, 41);
                System.out.println("Bateria Normal ---> " + generatedBatteries[i] + " %");
            }
            suma += generatedBatteries[i];
        }

        System.out.println("Energia de cada una: " + Arrays.toString(generatedBatteries));
        System.out.println("Energia total: " + suma);
    }

    public static void ejercicio4() {
        pedirMaterial();
    }

    public static void pedirMaterial() {
        System.out.println("===== MATERIALES DISPONIBLES =====\nCamara, Consola, Proyector");

        Material tipo = null;

        while (tipo == null) {

            System.out.println("Seleccione su material");
            String tiposProd = sc.nextLine();

            try {
                tipo = Material.valueOf(tiposProd.toUpperCase());
            } catch (IllegalArgumentException e) {
                System.out.println("Valor incorrecto");
            }
        }

        switch (tipo) {
            case CAMARA:
                System.out.println("Has seleccionado camara");
                break;
            case CONSOLA:
                System.out.println("Has seleccionado consola");
                break;
            case PROYECTOR:
                System.out.println("Has seleccionado proyector");
                break;
            default:
                System.out.println("El producto no esta en esta tienda");
                System.out.println("Por favor, intentelo de nuevo");
        }
        pedirFecha();
    }

    public static LocalDate pedirFecha() {
        //Primero se mete la fecha en texto
        System.out.println("Introduce la fecha de hoy. (DD/MMMM/YYYY)");
        String fechaText = sc.next();

        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return LocalDate.parse(fechaText, formato);
    }

    public static void calcularDevolucion() {
    }
}
