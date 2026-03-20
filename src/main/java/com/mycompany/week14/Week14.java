/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.week14;
import java.util.Scanner;
/**
 *
 * @author HP
 */
public class Week14 {
//Comprobar si el numero es par o impar
    public static String esPar (int number ){
        if (number % 2 == 0){
            return "Es par";
        }else{
            return "Es impar";
        }
        }
           
    public static void main(String[] args) {
        Scanner sc= new Scanner (System.in);
        System.out.print("Ingrese un numero: ");
        int a = sc.nextInt();
        String resultado = esPar(a);
        System.out.println(resultado);
       
    }
}