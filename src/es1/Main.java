package es1;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Main {
    static void main(String[] args) {

        System.out.println("ESERCIZIO 1");
        Random random = new Random();

        int[] array = new int[5];

        for (int i = 0; i < array.length; i++) {
            array[i] = random.nextInt(1, 10);
        }

        System.out.println(Arrays.toString(array));

        Scanner scanner = new Scanner(System.in);

        int valore;

        do {
            System.out.println("Inserisci un numero (0 per uscire)");
            valore = scanner.nextInt();

            if (valore != 0) {
                System.out.println("Inserisci una posizione tra 0 e 4: ");
                int posizione = scanner.nextInt();

                try {
                    array[posizione] = valore;

                    System.out.println(Arrays.toString(array));
                    System.out.println("Il valore: " + valore + " è stato inserito in posizione: " + posizione);
                    break;
                } catch (ArrayIndexOutOfBoundsException e) {
                    System.out.println("Posizione non valida");
                }
            }

        } while (valore != 0);

    }
}
