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
public class ususario {
   public static void main (String [] args){ 
       Scanner teclado = new Scanner(System.in);
       
     String nombreEmpleado;
     int edad;
     int salario; 
     
       System.out.println("ingrese el nombre del empleado ");
       nombreEmpleado= teclado.nextLine();
       
       System.out.println("ingrese su edad");
       edad = teclado.nextInt();
       
       System.out.println("ingrese su salario");
       salario= teclado.nextInt();
       
       System.out.println("*** SU SALARIO ES ***A"); 
       
       System.out.println("nombre: "+nombreEmpleado);
       System.out.println("edad:"+edad);
       System.out.println("su salario"+salario);
       
}}
