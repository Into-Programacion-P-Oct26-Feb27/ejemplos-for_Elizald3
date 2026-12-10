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
public class Ejemplo001 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String cadenaFinal = "";
        for (int i = 1; i <= 10; i++) {
            
            cadenaFinal = String.format("%s%d\n", 
                    cadenaFinal,i);
        }
        /* no ingresa al primer for por que en la condicion dice que debe ser 
        menor o igual a 10 y en este caso le pusimos 11 entonces ahi se acaba el
        for. por que 11 es mayor a 10.
        */
        
        for (int i = 1; i < 11; i++) {
            cadenaFinal = String.format("%s%d\n", 
                    cadenaFinal,i);
        }
        
        System.out.printf("%s", cadenaFinal);

    }

}
