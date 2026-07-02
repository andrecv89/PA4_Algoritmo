/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio2_pa4;

/**
 *
 * @author usuario
 */
public class MergeSort {
    
    public static void mergeSort(Recorrido[] vector, int izquierda, int derecha) {

        if (izquierda < derecha) {

            int medio = (izquierda + derecha) / 2;

            mergeSort(vector, izquierda, medio);
            mergeSort(vector, medio + 1, derecha);

            merge(vector, izquierda, medio, derecha);
        }
    }

    private static void merge(Recorrido[] vector, int izquierda, int medio, int derecha) {

        int n1 = medio - izquierda + 1;
        int n2 = derecha - medio;

        Recorrido[] izq = new Recorrido[n1];
        Recorrido[] der = new Recorrido[n2];

        for (int i = 0; i < n1; i++) {
            izq[i] = vector[izquierda + i];
        }

        for (int j = 0; j < n2; j++) {
            der[j] = vector[medio + 1 + j];
        }

        int i = 0;
        int j = 0;
        int k = izquierda;

        while (i < n1 && j < n2) {

            if (izq[i].tiempo <= der[j].tiempo) {
                vector[k] = izq[i];
                i++;
            } else {
                vector[k] = der[j];
                j++;
            }

            k++;
        }

        while (i < n1) {
            vector[k] = izq[i];
            i++;
            k++;
        }

        while (j < n2) {
            vector[k] = der[j];
            j++;
            k++;
        }
    }

    public static void mostrar(Recorrido[] vector) {

        for (Recorrido r : vector) {
            System.out.println(r.recorrido + " -> " + r.tiempo + " minutos");
        }

        System.out.println();
    }
    
}
