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
public class Ejemplo011 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
         int suma = 0; 

        for (int i = 10; i >= 0; i--) {
            System.out.printf("%d\n", i);
            suma = suma + i; 
        }

        System.out.printf("La suma total es: %d\n", suma);

        
    }
    
}
