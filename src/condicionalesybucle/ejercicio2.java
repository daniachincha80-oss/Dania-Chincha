/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package condicionalesybucle;
import java.util.Scanner;
/**
 *
 * @author Alumno
 */
public class ejercicio2 {
    public static void main (String [] args){  
        Scanner sc= new Scanner (System.in);
        
        System.out.println("ingrese su numero para saber su valor");
        int num= sc.nextInt();
        
        if(num>0){
            System.out.println("Numero Positivo");
        }else if (num<0){
            System.out.println("Numero Negativo");
        }else{
            System.out.println("Numero Neuto");
        }
        
        
    }
          
}
