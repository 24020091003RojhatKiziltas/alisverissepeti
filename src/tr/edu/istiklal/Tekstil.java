package tr.edu.istiklal;

public class Tekstil extends Urun {
    public String kumasTuru, beden, ureticiFirma;

    public Tekstil(String ad, double fiyat, String kumasTuru, String beden, String ureticiFirma) {
        super(ad, fiyat);
        this.kumasTuru = kumasTuru;
        this.beden = beden;
        this.ureticiFirma = ureticiFirma;
    }

    @Override
    public double kdvUygula() {
        return fiyat * 1.10;
    }
}