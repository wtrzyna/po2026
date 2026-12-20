package agh.po.symulator;

public class Samochod {
    private boolean stanWlaczenia;
    private String nrRejestracyjny;
    private String model;
    private double predkoscMax;

    private Silnik silnik;
    private SkrzyniaBiegow skrzyniaBiegow;
    private Pozycja aktualnaPozycja;

    public Samochod(String nrRejestracyjny, String model, double predkoscMax, Silnik silnik, SkrzyniaBiegow skrzyniaBiegow, Pozycja aktualnaPozycja) {
        this.nrRejestracyjny = nrRejestracyjny;
        this.model = model;
        this.predkoscMax = predkoscMax;
        this.silnik = silnik;
        this.skrzyniaBiegow = skrzyniaBiegow;
        this.aktualnaPozycja = aktualnaPozycja;
        this.stanWlaczenia = false;
    }

    public void wlacz () {
        stanWlaczenia = true;
        silnik.uruchom();
    }

    public void wylacz () {
        stanWlaczenia = false;
        silnik.zatrzymaj();
    }

    public double getWaga () {
        return silnik.getWaga() + skrzyniaBiegow.getWaga();
    }

    public double getAktPredkosc() {
        if (!stanWlaczenia || skrzyniaBiegow.getAktualnyBieg() == 0 || skrzyniaBiegow.getSprzeglo().isStanSprzegla()) {
            return 0.0;
        }
        double predkosc = silnik.getObroty() * Math.abs(skrzyniaBiegow.getAktualnyBieg()) * 0.01;
        return Math.min(predkoscMax, predkosc);
    }

    public boolean isStanWlaczenia() {
        return stanWlaczenia;
    }

    public String getNrRejestracyjny() {
        return nrRejestracyjny;
    }

    public String getModel() {
        return model;
    }

    public Silnik getSilnik() {
        return silnik;
    }

    public SkrzyniaBiegow getSkrzyniaBiegow() {
        return skrzyniaBiegow;
    }

    public Pozycja getAktPozycja() {
        return aktualnaPozycja;
    }

    @Override
    public String toString() {
        return model + " (" + nrRejestracyjny + ")";
    }
}