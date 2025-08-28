/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenproject3;

import java.util.Scanner;

/**
 *
 * @author LAB_KSI
 */
public class Mavenproject3 {

    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        int angka, b;
        System.out.println ("=====PROGRAM LOOP DENGAN BREAK=====");
        b = 0;
        do
        {
            System.out.print("Masukkan bilangan");
            angka = input.nextInt();
            b += angka;
            if (b>50) break;
        }
        while (true);
        System.out.printf("Angka berhenti pada angka : %d \n", b);
    }
}
