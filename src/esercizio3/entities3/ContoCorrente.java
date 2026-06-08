package esercizio3.entities3;

import esercizio3.exeption.BancaExeption;

public class ContoCorrente {
    private final int maxMovimenti = 50;
    private String titolare;
    private int nMovimenti;
    private double saldo;

    public ContoCorrente(String titolare, double saldo) {
        this.titolare = titolare;
        this.saldo = saldo;
        this.nMovimenti = 0;
    }

    public void preleva(double x) throws BancaExeption {
        // Se il saldo va in negativo lancio l'errore
        if (saldo - x < 0) {
            nMovimenti++; // incremento i movimenti
            throw new BancaExeption("Il saldo è negativo, non ho effettuato il prelievo");
        }
        // Se il saldo è sufficiente effetto il prelievo
        if (nMovimenti < maxMovimenti) saldo = saldo - x;
        else saldo = saldo - x - 0.50; // questa è una commissione
        nMovimenti++;
    }


    public double restituisciSaldo() {
        return saldo;
    }

    public int getMaxMovimenti() {
        return maxMovimenti;
    }

    public String getTitolare() {
        return titolare;
    }

    public int getnMovimenti() {
        return nMovimenti;
    }

    public double getSaldo() {
        return saldo;
    }
}
