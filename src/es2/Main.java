package es2;

import java.util.Scanner;

public class Main {
    static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        try {
            System.out.println("Inserire il numero di km percorsi: ");
            double kmPercorsi = scanner.nextInt();

            System.out.println("Inserire il numero di litri consumati: ");
            double litriCarburante = scanner.nextInt();

            System.out.println("I km/litro percorsi sono: " + kmPercorsi / litriCarburante);
        } catch (ArithmeticException ex) {
            System.out.println("Errore! Divisione per zero");
        }


    }
}
