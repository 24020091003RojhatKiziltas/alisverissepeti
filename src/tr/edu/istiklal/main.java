package tr.edu.istiklal;



public class main {

    public static void main(String[] args) {


        Tekstil t1 = new Tekstil("Keten Gömlek", 800, "Keten", "L", "Mavi");

        Tekstil t2 = new Tekstil("Yün Kazak", 1200, "Yün", "M", "Lufian");




        CepTelefonu c1 = new CepTelefonu("iPhone 15 Pro", 75000, "256GB", "Apple");

        CepTelefonu c2 = new CepTelefonu("Galaxy S24", 45000, "128GB", "Samsung");




        Ekmek e1 = new Ekmek("Tam Buğday Ekmeği", 15, "Tam Buğday", 300);

        Ekmek e2 = new Ekmek("Çavdar Ekmeği", 20, "Çavdar", 350);




        Urun[] sepet = {t1, t2, c1, c2, e1, e2};



        System.out.println("--- GÜNCEL KDV HESAPLAMA SİSTEMİ ---");

        for (Urun urun : sepet) {

            System.out.printf("Ürün: %-20s | Ham Fiyat: %8.2f TL | KDV Dahil: %8.2f TL %n",

                    urun.ad, urun.fiyat, urun.kdvUygula());

        }

    }

}