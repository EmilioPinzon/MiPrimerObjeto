/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.emiliopinzon.system;
import org.emiliopinzon.mode.Perro;
import org.emiliopinzon.mode.Gato;
/**
 *
 * @author informatica
 */
public class Principal1 {
   public static void main(String[] args) {
       System.out.println("Hola mundo este es mi primer objeto (aun no esta)");
       Perro Tommy = new Perro ("Tommy","Negro");
       System.out.println("Nombre: " + Tommy.getNombre()+".");
       Tommy.setNombre("Tommy");
       System.out.println("Nombre despues del set: " + Tommy.getNombre());
       
       System.out.println("color: " + Tommy.getColor());
       Tommy.setColor("Negro");
       System.out.println("Color despues del set: " + Tommy.getColor());
       
       
       Gato Gabino = new Gato ("Gabino","gris");
       Gabino.maullar();
       
       Tommy.ladrar();
       System.out.println("esta vivo");
   } 
}
