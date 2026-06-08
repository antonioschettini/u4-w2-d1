package esercizio3;

import esercizio3.entities3.ContoCorrente;
import esercizio3.entities3.ContoOnLine;
import esercizio3.exeption.BancaExeption;

public class MainEsercizio3 {
    static void main(String[] args) {
        // Creo due conti online
        ContoCorrente contoFisico = new ContoCorrente("Antonio", 200);
        ContoOnLine contoOnLine = new ContoOnLine("Riccardo", 500, 1000);
        // Stampo lo stato iniziale del conto online
        contoOnLine.stampaSaldo();

        // Test dei metodi
        // prelevo sul conto fisico un importo superiore
        try {
            System.out.println("Provo a prelevare 300 euro dal conto di Antonio");
            contoFisico.preleva(300);
            System.out.println("Prelievo riuscito! il nuovo saldo è: " + contoFisico.getSaldo());
        } catch (BancaExeption e) {
            // finirò nel catch se ho l'importo del prelievo maggiore del saldo disponibile
            System.out.println("Errore: " + e.getMessage());
        }

        // supero il limite di prelievo massimo dal conto online
        try {
            System.out.println("Provo a prelevare 2000 euro dal conto onlie, (supera il limite massimo)");
            contoOnLine.preleva(2000);
            System.out.println("Prelievo Riuscito");
        } catch (BancaExeption e) {
            System.out.println("BLoccata l'operazione: " + e.getMessage());
        }

        // Prelievo andati a buon fine
        System.out.println("Prelievi effettuati correttamente");
        try {
            System.out.println("Effettuo i prelievi");
            contoOnLine.preleva(100);
            System.out.println("Prelievo riuscito");
            contoOnLine.stampaSaldo();
            contoFisico.preleva(20.5);
            System.out.println("Prelievo riuscito");
            System.out.println(contoFisico.getSaldo());

        } catch (BancaExeption e) {
            System.out.println("Erroe: " + e.getMessage());
        }
        System.out.println("Prelievi effettuati correttamente");
    }
}
