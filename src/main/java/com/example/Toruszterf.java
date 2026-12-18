/*
* File: Toruszterf.java
* Author: Saryeddine Zena
* Copyright: 2026, Saryeddine Zena
* Date: 2026-12-18
* Github: https://github.com/zenasary
* Licenc: MIT
*/

package com.example;

import java.util.Locale;
import java.util.Scanner;

public class Toruszterf {

    public static void main(String[] args) {
        System.out.println("Tórusz térfogata");
        System.out.println("Készítette: Saryeddine Zena");
        System.out.println("A program egy tórusz térfogatát számítja ki.");
        System.out.println();

        Scanner sc = new Scanner(System.in);

        System.out.print("Generáló kör sugara (r): ");
        double r = Double.parseDouble(sc.nextLine().replace(",", "."));

        System.out.print("Forgástengely és középpont távolsága (R): ");
        double R = Double.parseDouble(sc.nextLine().replace(",", "."));

        double terfogat = 2 * Math.PI * Math.PI * R * r * r;

        System.out.printf(Locale.forLanguageTag("hu"), "V = %.4f egység³%n", terfogat);
    }
}
