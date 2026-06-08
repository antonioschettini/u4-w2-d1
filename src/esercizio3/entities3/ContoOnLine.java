package esercizio3.entities3;

import esercizio3.exeption.BancaExeption;

public class ContoOnLine extends ContoCorrente {
    private double maxPrelievo;

    public ContoOnLine(String titolare, double saldo, double maxP) {
        super(titolare, saldo);
        this.maxPrelievo = maxP;
    }

    public void stampaSaldo() {
        System.out.println("Titolare: " + getTitolare() + " - Saldo: " + getSaldo() +
                " - Movimenti: " + getnMovimenti() + " - Massimo Prelievo Web: " + maxPrelievo);

    }

    @Override
    public void preleva(double x) throws BancaExeption {
        if (x > maxPrelievo) {
            throw new BancaExeption("il prelievo non è disponibile supera il limite massimo" +
                    "previsto dal conto online di: " + maxPrelievo + " €");
        }
        // Se supero il controllo effettuiamo il supermetodo del padre
        super.preleva(x);
    }
}
