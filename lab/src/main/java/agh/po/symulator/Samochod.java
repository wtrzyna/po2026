package agh.po.symulator;

import java.util.ArrayList;
import java.util.List;

public class Samochod extends Thread {
    private boolean stanWlaczenia;
    private String nrRejestracyjny;
    private String model;
    private double predkoscMax;

    private Silnik silnik;
    private SkrzyniaBiegow skrzyniaBiegow;
    private Pozycja aktualnaPozycja;

    private final List<SamochodListener> listeners = new ArrayList<>();
    private volatile Pozycja cel;

    public Samochod(String nrRejestracyjny, String model, double predkoscMax, Silnik silnik, SkrzyniaBiegow skrzyniaBiegow, Pozycja aktualnaPozycja) {
        this.nrRejestracyjny = nrRejestracyjny;
        this.model = model;
        this.predkoscMax = predkoscMax;
        this.silnik = silnik;
        this.skrzyniaBiegow = skrzyniaBiegow;
        this.aktualnaPozycja = aktualnaPozycja;
        this.stanWlaczenia = false;

        setDaemon(true);
        start();
    }

    public void addListener(SamochodListener l) {
        listeners.add(l);
    }

    public void removeListener(SamochodListener l) {
        listeners.remove(l);
    }

    private void notifyListeners() {
        for (SamochodListener l : listeners) {
            l.update();
        }
    }

    public void wlacz () {
        stanWlaczenia = true;
        silnik.uruchom();
        notifyListeners();
    }

    public void wylacz () {
        stanWlaczenia = false;
        silnik.zatrzymaj();
        notifyListeners();
    }

    public void zwiekszBieg() throws Exception {
        skrzyniaBiegow.zwiekszBieg();
        notifyListeners();
    }

    public void zmniejszBieg() throws Exception {
        skrzyniaBiegow.zmniejszBieg();
        notifyListeners();
    }

    public void zwiekszObroty(int wartosc) {
        silnik.zwiekszObroty(wartosc);
        notifyListeners();
    }

    public void zmniejszObroty(int wartosc) {
        silnik.zmniejszObroty(wartosc);
        notifyListeners();
    }

    public void wcisnijSprzeglo() {
        skrzyniaBiegow.getSprzeglo().wcisnij();
        notifyListeners();
    }

    public void zwolnijSprzeglo() {
        skrzyniaBiegow.getSprzeglo().zwolnij();
        notifyListeners();
    }

    public void jedzDo(Pozycja nowyCel) {
        this.cel = nowyCel;
    }

    @Override
    public void run() {
        double dt = 0.1;
        while (true) {
            Pozycja docelowa = cel;
            if (docelowa != null && !aktualnaPozycja.rowna(docelowa)) {
                double v = getAktPredkosc();
                if (v > 0) {
                    aktualnaPozycja.przemiesc(dt, v, docelowa);
                    notifyListeners();
                }
            }
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                return;
            }
        }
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