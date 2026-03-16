/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;


public class NotModelo {
    
    private int num1;
    
    public NotModelo() {
    }
    
    public void setNumero1(int num1) {
        this.num1 = num1;
    }
    
    public String notaEnPalabra() {

        String[] palabras = {
            "cero", "uno", "dos", "tres", "cuatro",
            "cinco", "seis", "siete", "ocho", "nueve", "diez"
        };

        if (notaValida()) {
            return palabras[num1];
        }

        return "";
    }
    
    private boolean notaValida() {
        return num1 >= 0 && num1 <= 10;
    }
}
