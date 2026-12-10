/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package paquete01;

/**
 *
 * @author reroes
 */
public class Ejemplo012 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
       System.out.println("Ciclo con incremente de contador de 5 en 5");

    int suma1 = 0; 

    for (int i = 0; i < 10; i += 5) {
        System.out.printf("%d\n", i);
        suma1 = suma1 + i;
    }

    System.out.printf("La suma total es: %d\n", suma1);

    System.out.println("Ciclo con incremente de contador de 3 en 3");

    int suma2 = 0; 

    for (int i = 0; i < 10; i += 3) {
        System.out.printf("%d\n", i);
        suma2 = suma2 + i;
    }

    System.out.printf("La suma total es: %d\n", suma2);
        }
        
        
    }
    

