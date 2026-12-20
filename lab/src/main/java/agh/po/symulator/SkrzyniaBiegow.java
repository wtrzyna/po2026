package agh.po.symulator;

public class SkrzyniaBiegow extends Komponent {
    private int aktualnyBieg;
    private int iloscBiegow;
    private int aktualnePrzelozenie;
    private Sprzeglo sprzeglo;

    public SkrzyniaBiegow (String nazwa, double cena, double waga, String producent, String model, int aktualnyBieg, int iloscBiegow, int aktualnePrzelozenie, Sprzeglo sprzeglo) {
        super(nazwa, cena, waga, producent, model);
        this.iloscBiegow = iloscBiegow;
        this.aktualnyBieg = aktualnyBieg;
        this.aktualnePrzelozenie = aktualnePrzelozenie;
        this.sprzeglo = sprzeglo;
    }

    public void zwiekszBieg () throws Exception {
        if (!sprzeglo.isStanSprzegla()) {
            throw new Exception("Nie można zmienić biegu bez wciśniętego sprzęgła!");
        }
        if (aktualnyBieg < iloscBiegow) {
            aktualnyBieg ++;
        }
    }

    public void zmniejszBieg() throws Exception {
        if (!sprzeglo.isStanSprzegla()) {
            throw new Exception("Nie można zmienić biegu bez wciśniętego sprzęgła!");
        }
        if (aktualnyBieg > -1) {
            aktualnyBieg --;
        }
    }

    public int getAktualnyBieg () {
        return aktualnyBieg;
    }

    public int getAktualnePrzelozenie () {
        return aktualnePrzelozenie;
    }

    public Sprzeglo getSprzeglo() {
        return sprzeglo;
    }

    @Override
    public double getWaga() {
        return super.getWaga() + sprzeglo.getWaga();
    }
}