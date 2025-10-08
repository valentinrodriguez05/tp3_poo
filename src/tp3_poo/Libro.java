/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp3_poo;

public class Libro {
    private String titulo;
    private String autor;
    private int añoPublicacion;
    
    public String getTitulo(){
        return titulo;
    }
    
    public String getAutor(){
        return autor;
    }
    
    public int getAñoPublicacion(){
        return añoPublicacion;  
    }
    public void setTitulo(String nuevoTitulo) {
        titulo = nuevoTitulo;
    }
    public void setAutor(String nuevoAutor){
        autor = nuevoAutor;
    }
    
    public void setAñoPublicacion(int nuevoAño){
        if (nuevoAño >= 1450 && nuevoAño <= 2025){
            añoPublicacion = nuevoAño;
        } else {
            System.out.println("Año invalido. Debe estar entre 1450 y 2025.");
        }
    }
    public void mostrarInfo(){
        System.out.println("Libro: "+titulo+" | Autor: "+autor+" | Año de publicacion:"+añoPublicacion);
    }
}
