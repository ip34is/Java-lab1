package org.example;

import java.util.Scanner;
import java.util.Arrays;

public class Main {
    public static boolean[] sieve(int n) {
        boolean[] isPrime = new boolean[n + 1];
        Arrays.fill(isPrime, true);
        isPrime[0] = false;
        if (n >= 1) isPrime[1] = false;

        for (int i = 2; i * i <= n; i++) {
            if (isPrime[i]) {
                for (int j = i * i; j <= n; j += i) {
                    isPrime[j] = false;
                }
            }
        }
        return isPrime;
    }

    public static void main(String[] args) {
        int quit = 0;
        do {
            Scanner scan = new Scanner(System.in);
            System.out.print("Уведіть число, до якого треба знайти просте число, що складається " +
                    "з найбільшої кількості одиниць в двійковому представленні: ");
            int n = scan.nextInt();

            boolean[] primes = sieve(n);

            int bestPrime = -1;
            int maxOnes = -1;

            for (int i = 2; i <= n; i++) {
                if (primes[i]) {
                    int ones = Integer.bitCount(i);
                    if (ones > maxOnes) {
                        maxOnes = ones;
                        bestPrime = i;
                    }
                }
            }

            if (bestPrime != -1) {
                System.out.println("Просте число з максимальною кількістю '1': " + bestPrime);
                System.out.println("Його двійкове представлення: " + Integer.toBinaryString(bestPrime));
                System.out.println("Кількість '1': " + maxOnes);
            } else {
                System.out.println("Простих чисел не знайдено.");
            }
            System.out.print("Чи хочете Ви продовжувати?(так - 0, ні - 1): ");
            Scanner quitter = new Scanner(System.in);
            quit = quitter.nextInt();
            switch (quit){
                case 0:
                    System.out.println("--------------------------------------------------------------------------------");
                    break;
                case 1:
                    System.out.println("Дякую за роботу, до зустрічі!");
                    quit = 1;
                    break;
                default:
                    System.out.println("Ви ввели некоректне число! За замовчуванням - продовжуємо роботу.");
                    quit = 0;
            }
        }while(quit == 0);
    }
}