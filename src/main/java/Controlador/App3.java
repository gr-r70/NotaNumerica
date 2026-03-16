/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package Controlador;

import Modelo.NotModelo;
import Vista.NotVista;

public class App3 {
    
    public static void main(String[] args) {
        NotModelo modelo =new NotModelo();
        NotVista vista = new NotVista ();
        
        int nota = vista.pedirNota();   // pide la nota
        modelo.setNumero1(nota);        // guarda la nota en el modelo

        String resultado = modelo.notaEnPalabra();
        vista.mostrarNota(resultado); 

    }
}
