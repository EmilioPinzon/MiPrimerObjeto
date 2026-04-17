/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.emiliopinzon.mode;

/**
 *
 * @author informatica
 */
public class Gato {
     private String nombre;
     private String color;

    public Gato(String nombre, String color) {
        this.nombre = nombre;
        this.color = color;
    }

    public Gato(){} 

    public void maullar (){
        System.out.println("miau, miau");
    }
}
