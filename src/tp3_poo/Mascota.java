/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp3_poo;

public class Mascota {
    String nombre;
    String especie;
    int edad;
    
    public void mostrarInfo(){
        System.out.println("Mascota: " + nombre + " | Especie: "
                + especie + " | Edad " + edad + " años");
    }
    public void cumplirAnios(){
        edad++;
        System.out.println(nombre + " ha cumplido años. Nueva edad: "+ edad);
    }
}
