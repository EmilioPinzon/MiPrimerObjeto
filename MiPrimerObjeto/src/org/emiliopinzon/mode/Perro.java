/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.emiliopinzon.mode;

/**
 *
 * @author informatica
 */
public class Perro extends Animal {
    private boolean trucos;         
    
     private String nombre;
     private String color;

     public Perro(String nombre, String color) {
        this.nombre = nombre;
        this.color = color;
     }

     public Perro (){}

     public void ladrar (){
        System.out.println("guau, guau");
     }
     public String getNombre (){
        return this.nombre;
     }
     public void setNombre (String nombre){
        this.nombre = nombre;
  
     }

     public String getColor() {
 
         return ("Negro");
 
     }

     public void setColor(String _verde) {
       
     }
}   
