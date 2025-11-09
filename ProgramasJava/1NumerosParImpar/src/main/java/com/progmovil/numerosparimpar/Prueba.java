/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.progmovil.numerosparimpar;

/**
 *
 * Soublett Martínez Erandi
 */
import java.util.Scanner;

public class Prueba {
   public static void main(String[] args) {
      NumerosParImpar npi = new NumerosParImpar();
      Scanner sc = new Scanner(System.in);
      System.out.println("Dame un numero");
      int num = sc.nextInt();
      npi.valida(num);
   }
}
