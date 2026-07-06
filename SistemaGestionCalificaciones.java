/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.metodos_de_busqueda;


import java.util.Scanner;

public class SistemaGestionCalificaciones {

    // Mostrar arreglo
    public static void mostrar(double[] notas) {
        for (int i = 0; i < notas.length; i++) {
            System.out.print(notas[i] + " ");
        }
        System.out.println();
    }

    // Selección
    public static void seleccion(double[] a) {
        for (int i = 0; i < a.length - 1; i++) {

            int menor = i;

            for (int j = i + 1; j < a.length; j++) {

                if (a[j] < a[menor]) {
                    menor = j;
                }

            }

            double aux = a[i];
            a[i] = a[menor];
            a[menor] = aux;

        }
    }

    // Inserción
    public static void insercion(double[] a) {

        for (int i = 1; i < a.length; i++) {

            double clave = a[i];
            int j = i - 1;

            while (j >= 0 && a[j] > clave) {

                a[j + 1] = a[j];
                j--;

            }

            a[j + 1] = clave;

        }

    }

    // Burbuja
    public static void burbuja(double[] a) {

        for (int i = 0; i < a.length - 1; i++) {

            for (int j = 0; j < a.length - i - 1; j++) {

                if (a[j] > a[j + 1]) {

                    double aux = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = aux;

                }

            }

        }

    }

    // Búsqueda Secuencial
    public static int secuencial(double[] a, double x) {

        for (int i = 0; i < a.length; i++) {

            if (a[i] == x) {
                return i;
            }

        }

        return -1;

    }

    // Búsqueda Binaria
    public static int binaria(double[] a, double x) {

        int inicio = 0;
        int fin = a.length - 1;

        while (inicio <= fin) {

            int medio = (inicio + fin) / 2;

            if (a[medio] == x) {

                return medio;

            } else if (x < a[medio]) {

                fin = medio - 1;

            } else {

                inicio = medio + 1;

            }

        }

        return -1;

    }

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double[] notas = new double[10];

        System.out.println("===== SISTEMA DE GESTION DE CALIFICACIONES =====");

        for (int i = 0; i < 10; i++) {

            System.out.print("Ingrese la calificacion " + (i + 1) + ": ");
            notas[i] = teclado.nextDouble();

        }

        System.out.println("\nCalificaciones originales");

        mostrar(notas);

        double[] seleccion = notas.clone();
        double[] insercion = notas.clone();
        double[] burbuja = notas.clone();

        seleccion(seleccion);
        insercion(insercion);
        burbuja(burbuja);

        System.out.println("\nOrdenamiento por Seleccion");
        mostrar(seleccion);

        System.out.println("\nOrdenamiento por Insercion");
        mostrar(insercion);

        System.out.println("\nOrdenamiento por Burbuja");
        mostrar(burbuja);

        System.out.println("\nComparacion");
        System.out.println("Los tres algoritmos ordenan correctamente el arreglo.");
        System.out.println("Seleccion busca el menor elemento.");
        System.out.println("Insercion inserta cada elemento en su posicion.");
        System.out.println("Burbuja intercambia elementos vecinos.");

        System.out.print("\nIngrese una calificacion a buscar: ");
        double buscar = teclado.nextDouble();

        int pos = secuencial(notas, buscar);

        if (pos != -1) {

            System.out.println("Busqueda Secuencial: encontrada en posicion " + pos);

        } else {

            System.out.println("Busqueda Secuencial: No existe.");

        }

        pos = binaria(burbuja, buscar);

        if (pos != -1) {

            System.out.println("Busqueda Binaria: encontrada en posicion " + pos);

        } else {

            System.out.println("Busqueda Binaria: No existe.");

        }

        teclado.close();

    }

}
/**
 *
 * @author Snail
 */
