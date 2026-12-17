/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package paquete02;

/**
 *
 * @author reroes
 */
public class Ejercicio03 {

    public static void main(String[] args) {
        int[] arreglo = {1, 10, 11, 12, 12, 13, 16, 2, 3, 4, 9, 10, 21};
        int suma;
        int arribaMedia;
        int debajoMedia;
        String reporte = "";
        
        double media;

        suma = 0;
        arribaMedia = 0;
        debajoMedia = 0;

        for (int i = 0; i < arreglo.length; i = i + 1) {
            suma = suma + arreglo[i];
        }

        media = (double) suma / arreglo.length;

        for (int i = 0; i < arreglo.length; i = i + 1) {
            if (arreglo[i] > media) {
                arribaMedia = arribaMedia + 1;
            } else {
                if (arreglo[i] < media) {
                    debajoMedia = debajoMedia + 1;
                }
            }
        }
        reporte = String.format("%sMedia aritmetica:%.2f\nElementos "
                + "arriba de la media"
                + ": %d\nElementos por debajo de la media: %d\n"
                , reporte, media, 
                arribaMedia, debajoMedia);

        System.out.printf(reporte);
    }
}