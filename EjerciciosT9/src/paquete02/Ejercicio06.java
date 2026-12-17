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
import java.util.Scanner;

public class Ejercicio06 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        String[] cafes = {"Cafe tradicional", "Cafe frances", "Cafe aleman"};
        double[] precios = {1.5, 2.1, 2.3};
        int[] tazasCompradas = new int[3];
        double[] subtotalCafes = new double[3];

        int opcion;
        int tazas;
        int i;
        double subtotalPedido;
        double totalGeneral;
        String continuar;
        String cadenaAcumuladora;
        boolean seguirComprando;

        seguirComprando = true;
        totalGeneral = 0;

        while (seguirComprando) {
            System.out.println("\nElige tu cafe de preferencia");
            for (i = 0; i < cafes.length; i = i + 1) {
                System.out.println(String.format("%d. %s ($%.2f)",
                        i + 1, cafes[i], precios[i]));
            }

            System.out.print("Seleccione una opcion: ");
            opcion = entrada.nextInt();

            if (opcion >= 1 && opcion <= 3) {
                System.out.print("Ingrese el numero de tazas: ");
                tazas = entrada.nextInt();

                if (tazas > 0) {
                    subtotalPedido = tazas * precios[opcion - 1];
                    tazasCompradas[opcion - 1] = tazasCompradas[opcion - 1] 
                            + tazas;
                    subtotalCafes[opcion - 1] = subtotalCafes[opcion - 1] 
                            + subtotalPedido;
                    totalGeneral = totalGeneral + subtotalPedido;

                    System.out.println(String.format(
                            "Pedido registrado: %s (%d t), valor a cancelar "
                                    + "$%.2f",
                            cafes[opcion - 1], tazas, subtotalPedido));
                } else {
                    System.out.println("El numero de tazas debe ser mayor que "
                            + "cero.");
                }
            } else {
                System.out.println("Opcion no valida. Intente de nuevo.");
            }

            System.out.print("Desea realizar otro pedido? (s/n): ");
            continuar = entrada.next().trim().toLowerCase();

            if (!continuar.equals("s")) {
                seguirComprando = false;
            }
        }

        cadenaAcumuladora = "\nEl cliente ha comprado:\n\n";
        for (i = 0; i < cafes.length; i = i + 1) {
            if (tazasCompradas[i] > 0) {
                cadenaAcumuladora = cadenaAcumuladora
                        + String.format("%s (%d t), valor a cancelar $%.2f\n",
                                cafes[i],
                                tazasCompradas[i],
                                subtotalCafes[i]);
            }
        }
        cadenaAcumuladora = cadenaAcumuladora
                + String.format("\nTotal a pagar: %.2f", totalGeneral);

        System.out.println(cadenaAcumuladora);
        
    }
}