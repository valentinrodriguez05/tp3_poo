/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp3_poo;

public class Gallina {
    int idGallina;
    int edad;
    int huevosPuestos;
    
    public void ponerHuevo(){
        huevosPuestos++;
        System.out.println("La gallina"+idGallina+" ha puesto un huevo. Total: "+huevosPuestos);
    }
    public void envejecer(){
        edad++;
        System.out.println("La gallina "+idGallina+" ha cumplido un año mas. Edad actual: "+edad);
    }
    public void mostrarEstado(){
        System.out.println("ID: "+idGallina+" | Edad: "+edad+" años | Huevos puestos: "+huevosPuestos);
    }
}
