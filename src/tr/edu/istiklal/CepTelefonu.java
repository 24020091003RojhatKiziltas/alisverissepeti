package tr.edu.istiklal;

public class CepTelefonu extends Urun {
    public String ozellik, marka;

    public CepTelefonu(String ad, double fiyat, String ozellik, String marka) {
        super(ad, fiyat);
        this.ozellik = ozellik;
        this.marka = marka;
    }

    @Override
    public double kdvUygula() {
        return fiyat * 1.18;
    }
}