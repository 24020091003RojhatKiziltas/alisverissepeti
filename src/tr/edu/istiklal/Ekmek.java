package tr.edu.istiklal;

public class Ekmek extends Urun {
    public String ekmekTuru;
    public int gramaj;

    public Ekmek(String ad, double fiyat, String ekmekTuru, int gramaj) {
        super(ad, fiyat);
        this.ekmekTuru = ekmekTuru;
        this.gramaj = gramaj;
    }

    @Override
    public double kdvUygula() {
        return fiyat;
    }
}