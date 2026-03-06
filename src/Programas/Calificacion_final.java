/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Programas;

import java.util.Scanner;

/**
 *
 * @author cesar
 */
public class Calificacion_final {
public static void main(String[] args){
    String alumno;
    double nota1, nota2, nota3, pf;
    Scanner lectura = new Scanner(System.in);
    System.out.print("Ingrese nombre del alumno: ");
    alumno = lectura.next();
    System.out.print("Ingrese nota 1: ");
    nota1 = lectura.nextDouble();
    System.out.print("Ingresa nota 2: ");
    nota2 = lectura.nextDouble();
    System.out.print("Ingresa nota 3: ");
    nota3 = lectura.nextDouble();
    pf = (nota1 + nota2 + nota3) / 3;
    System.out.println("El promedio final es: " + pf);
}   
}
