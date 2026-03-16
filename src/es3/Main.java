package es3;

import java.util.Scanner;

public class Main {
    static void main(String[] args) {

        ContoCorrente contoCorrente = new ContoCorrente("Niccolò", 100.0);
        ContoOnLine contoOnLine = new ContoOnLine("Niccolò", 1000.0, 100.0);

//        try {
//            contoCorrente.preleva(150.0);
//        } catch (BancaException ex) {
//            System.out.println("Il conto è in rosso: " + contoCorrente.getSaldo());
//        }
//
//        try {
//            contoOnLine.preleva(2000.0);
//        } catch (BancaException ex) {
//            System.out.println("Il prelievo non è disponibile. Il max che puoi ritirare è: " + contoOnLine.getMaxPrelievo());
//        }

        Scanner scanner = new Scanner(System.in);

        try {

            System.out.println("Quanto vuoi prelevare dal conto corrente?");
            double prelievo = scanner.nextDouble();
            contoCorrente.preleva(prelievo);

            System.out.println("Saldo conto corrente: " + contoCorrente.restituisciSaldo());
        } catch (BancaException ex) {
            System.out.println("Errore: " + ex.getMessage());
        }

        try {
            System.out.println("\nQuanto vuoi prelevare dal conto online?");
            double prelievo = scanner.nextDouble();
            contoOnLine.preleva(prelievo);

            System.out.println("Saldo conto online: " + contoOnLine.getSaldo());
        } catch (BancaException ex) {
            System.out.println("Errore: " + ex.getMessage());
        }

    }
}
