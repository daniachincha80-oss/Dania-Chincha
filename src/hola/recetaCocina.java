/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hola;
import java.util.Scanner;


/**
 *
 * @author Alumno
 */
public class recetaCocina {
      public static void main (String [] args){ 
       Scanner teclado = new Scanner(System.in);
       
       String nombreReceta;
       String ingredientes;
       int tiempoPreparacion;
       String dificultad;
       
          System.out.println("nombre de la receta ");
          nombreReceta= teclado.nextLine();
          
          System.out.println("ingredientes principales");
          ingredientes = teclado.nextLine();
          
          System.out.println("tiempo de preparacion");
          tiempoPreparacion = teclado.nextInt();
          
          System.out.println("dificultad (facil, mediana o alta)");
          dificultad= teclado.nextLine();
          
          System.out.println("la receta ingresada es: "+nombreReceta);
          
               
               
       
}}
