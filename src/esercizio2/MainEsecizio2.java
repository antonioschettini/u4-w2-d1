package esercizio2;

import java.util.Scanner;

public class MainEsecizio2 {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Primo test utilizzando due num int
        System.out.println("Test dei km per litro con i numeri interi");
        try {
            System.out.println("Inserisci i km percorsi:");
            int km = scanner.nextInt();
            System.out.println("Insarisci i litri consumati:");
            int litri = scanner.nextInt();
            // Se litri è 0, avrò un errore aritmetico
            int consumoTotale = km / litri;
            System.out.println("Hai percorso: " + km + " km ed il tuo consumo è: " + consumoTotale + "km/litro");
        } catch (ArithmeticException e) {
            System.out.println("Errore è impossibile dividere per zero un numero intero, e non puoi aver consumato 0 litri");
        } catch (Exception e) {
            System.out.println("Hai inserito una lettera o un simbolo o carattere non valido");
            scanner.nextLine(); // pulisco lo scanner
        }
        // Test con i double
        try {
            System.out.println("Inserisci i km percorsi in decimali:");
            double kmDouble = scanner.nextDouble();
            System.out.println("Insarisci i litri consumati il decimale:");
            double litriDouble = scanner.nextDouble();
            // Se litri è 0, avrò un errore di infinito e lo gestisco con un condizionale
            double consumoTotaleDouble = kmDouble / litriDouble;
            if (Double.isInfinite(consumoTotaleDouble)) {
                System.out.println("Errore dividere un decimale per 0 da risultato infinito");
            } else {
                System.out.println("Hai percorso: " + kmDouble + " km ed il tuo consumo è: " + consumoTotaleDouble + "km/litro");
            }
        } catch (Exception e) {
            System.out.println("Hai inserito una lettera o un simbolo o carattere non valido");
            scanner.nextLine(); // pulisco lo scanner
        }
        scanner.close();
    }
}
