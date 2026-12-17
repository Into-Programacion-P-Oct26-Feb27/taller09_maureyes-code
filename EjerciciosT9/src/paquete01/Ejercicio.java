/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package paquete01;



import java.util.Scanner;

public class Ejercicio {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int cantidad;
        int contador = 0;
        String marca;
        String inicial;

        System.out.print("Ingrese la cantidad de marcas: ");
        cantidad = entrada.nextInt();

        String[] marcas = new String[cantidad];

        while (contador < cantidad) {

            System.out.print("Ingrese una marca: ");
            marca = entrada.next();

            inicial = String.valueOf(marca.charAt(0));

            if (inicial.equals("A") || inicial.equals("a")
                    || inicial.equals("C") || inicial.equals("c")
                    || inicial.equals("T") || inicial.equals("t")) {

                System.out.println("Marca no permitida");

            } else {

                marcas[contador] = marca;
                contador++;

            }
        }

        System.out.println("\nLISTA DE MARCAS");

        for (int i = 0; i < cantidad; i++) {
            System.out.printf("%s\n", marcas[i]);
        }
    }
}
