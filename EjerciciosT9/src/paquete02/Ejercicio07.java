/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package paquete02;

import java.util.Scanner;

/**
 *
 * @author reroes
 */
public class Ejercicio07 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int[] numeros = new int[10];
        double[] diferencias = new double[10];
        int suma = 0;

        for (int i = 0; i < numeros.length; i++) {
            System.out.printf("Ingrese el numero %d: ", i + 1);
            numeros[i] = entrada.nextInt();
            suma = suma + numeros[i];
        }

        double promedio = (double) suma / numeros.length;

        for (int i = 0; i < numeros.length; i++) {
            diferencias[i] = numeros[i] - promedio;
        }
        for (int i = 0; i < numeros.length; i++) {
            System.out.printf("Numero: %d | Diferencia: %.2f\n", numeros[i], diferencias[i]);
        }

    }
}
