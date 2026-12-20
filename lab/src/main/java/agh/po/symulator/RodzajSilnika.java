package agh.po.symulator;

public enum RodzajSilnika {
    BENZYNOWY("Benzynowy 1.6", 8000, 120, "Fiat", "FIRE", 6500),
    DIESEL("Diesel 2.0 TDI", 15000, 165, "Audi", "EA288", 4500);

    private final String nazwa;
    private final double cena;
    private final double waga;
    private final String producent;
    private final String model;
    private final int maxObroty;

    RodzajSilnika(String nazwa, double cena, double waga, String producent, String model, int maxObroty) {
        this.nazwa = nazwa;
        this.cena = cena;
        this.waga = waga;
        this.producent = producent;
        this.model = model;
        this.maxObroty = maxObroty;
    }

    public Silnik utworz() {
        return new Silnik(nazwa, cena, waga, producent, model, maxObroty);
    }

    @Override
    public String toString() {
        return nazwa;
    }
}
