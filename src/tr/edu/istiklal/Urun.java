package tr.edu.istiklal;

public abstract class Urun {
    public String ad;
    public double fiyat;

    public Urun(String ad, double fiyat) {
        this.ad = ad;
        this.fiyat = fiyat;
    }

    public abstract double kdvUygula();
}
