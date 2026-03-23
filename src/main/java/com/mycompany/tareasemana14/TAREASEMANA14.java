/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tareasemana14;
import java.util.Scanner;
/**
 *
 * @author JANETH
 */
public class TAREASEMANA14 {
    
    public static double calcularPromedio (double nota1, double nota2, double nota3){
      double suma = nota1 + nota2 + nota3;
      double promedio = suma / 3;
      return promedio;
    }

    public static void main(String[] args) {
        double calificación1 = 9.50;
        double calificación2 = 8.00;
        double calificación3 = 9.80;
        double resultadoPromedio = calcularPromedio(calificación1, calificación2, calificación3);
        System.out.println("Las calificaciones son: " + calificación1 + "," +calificación2 +"," + calificación3);
        System.out.println("El promedio de las calificaciones es:" + resultadoPromedio);
        
    }
}
