/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio2_pa4;

/**
 *
 * @author usuario
 */
public class Ejercicio2_pa4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Recorrido[] recorridos = {

            new Recorrido("Entrada ---> Cafeteria", 15),
            new Recorrido("Cafeteria ---> Servicios", 8),
            new Recorrido("Servicios --->laboratorios", 22),
            new Recorrido("laboratorios ---> Estacionamiento", 5),
            new Recorrido("Estacionamiento ---> Aula", 18),
            new Recorrido("Aula ---> Oficina", 10),
            new Recorrido("Oficina ---> Ascensores", 3),
            new Recorrido("Ascensores ---> Parte trasera", 12)

        };

        System.out.println("Tiempos");
        MergeSort.mostrar(recorridos);

        MergeSort.mergeSort(recorridos, 0, recorridos.length - 1);

        System.out.println("Tiempos ordenados");
        MergeSort.mostrar(recorridos);
    
        
    }
    
}
