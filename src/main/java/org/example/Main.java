package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Podaj klucz: ");
        int k = sc.nextInt();
        String slowo = "Ala Ma Kota";
        String tekst = slowo.toLowerCase();

        Cezar cezar = new Cezar(tekst, k);
        String zaszyfrowany = cezar.szyfruj();

        System.out.println("Zaszyfrowany tekst: " + zaszyfrowany);
    }
}