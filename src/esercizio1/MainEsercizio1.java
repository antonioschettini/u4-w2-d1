package esercizio1;

import esercizio1.exeption.PosizioneNonValidaException;

import java.util.Random;
import java.util.Scanner;

public class MainEsercizio1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Istanzio un array di 5 elementi
        int[] numeri = new int[5];

        System.out.println("---Inizio programma stato dell'array di numeri random");
        riempiArrayCasuale(numeri);
        stampaArray(numeri);

        int posizione = -1;
        while (posizione != 0) {
            System.out.println("Scegli una posizione da modificare da 1 a 5, oppure 0 per terminare");
            try {
                posizione = scanner.nextInt();
                if (posizione == 0) {
                    System.out.println("Uscita in corso");
                    break; // esco immediatamente!.
                }
                if (posizione < 1 || posizione > 5) {
                    throw new PosizioneNonValidaException("La posizione " + posizione + " non eisiste nell'array");
                }
                // Se supero i controlli!.
                System.out.println("Inserisci il numero da inserire nella posizione " + posizione + ":");
                int nuovoNumero = scanner.nextInt();
                // Inserisco il nuovo numero nella posizione dell'Array
                numeri[posizione - 1] = nuovoNumero;
                // Se è tutto ok ristampo il nuovo array
                System.out.println("Modifica effettuata correttamente");
                stampaArray(numeri);
            } catch (PosizioneNonValidaException ex) {
                //Catturo l'errore personalizzato
                System.out.println("Attenzione è presente un errore");
                System.out.println(ex.getMessage());
            } catch (Exception e) {
                System.out.println("Devi inserire un numero intero valido");
                scanner.nextLine(); // pulisco per evitare cicli infiniti.
            }
        }
        System.out.println("Programma terminato con successo");
        scanner.close();
    }

    // Metodi
    public static void stampaArray(int[] arr) {
        System.out.print("[ ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println("]");
    }

    public static void riempiArrayCasuale(int[] arr) {
        Random random = new Random();
        for (int i = 0; i < arr.length; i++) {
            arr[i] = random.nextInt(10) + 1;
        }
    }
}
