package tr.edu.istiklal;

import javax.swing.*;
import java.util.ArrayList;

public class SepetArayuzu extends JFrame {
    private JPanel mainPanel;
    private JComboBox<String> comboKategori;
    private JComboBox<String> comboUrunler;
    private JButton btnEkle;
    private JList<String> listSepet;
    private JLabel lblSonuc;
    private DefaultListModel<String> sepetModeli;
    private ArrayList<Urun> sepetListesi = new ArrayList<>();

    public SepetArayuzu() {
        setTitle("Gelişmiş Alışveriş Sepeti");
        setContentPane(mainPanel);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        sepetModeli = new DefaultListModel<>();
        listSepet.setModel(sepetModeli);

        comboKategori.addItem("Tekstil");
        comboKategori.addItem("Cep Telefonu");
        comboKategori.addItem("Ekmek");

        comboKategori.addActionListener(e -> urunleriYukle());

        btnEkle.addActionListener(e -> sepeteEkle());

        urunleriYukle(); // Başlangıç verileri
        pack();
        setSize(500, 500);
    }

    private void urunleriYukle() {
        comboUrunler.removeAllItems();
        String kat = (String) comboKategori.getSelectedItem();
        if (kat.equals("Tekstil")) {
            comboUrunler.addItem("Keten Gömlek - 800 TL");
            comboUrunler.addItem("Yün Kazak - 1200 TL");
        } else if (kat.equals("Cep Telefonu")) {
            comboUrunler.addItem("iPhone 15 Pro - 75000 TL");
            comboUrunler.addItem("Galaxy S24 - 45000 TL");
        } else if (kat.equals("Ekmek")) {
            comboUrunler.addItem("Tam Buğday - 15 TL");
            comboUrunler.addItem("Çavdar Ekmeği - 20 TL");
        }
    }

    private void sepeteEkle() {
        String kat = (String) comboKategori.getSelectedItem();
        String urunText = (String) comboUrunler.getSelectedItem();
        Urun u = null;

        if (kat.equals("Tekstil")) {
            if (urunText.contains("Gömlek")) u = new Tekstil("Keten Gömlek", 800, "Keten", "L", "Mavi");
            else u = new Tekstil("Yün Kazak", 1200, "Yün", "M", "Lufian");
        } else if (kat.equals("Cep Telefonu")) {
            if (urunText.contains("iPhone")) u = new CepTelefonu("iPhone 15 Pro", 75000, "256GB", "Apple");
            else u = new CepTelefonu("Galaxy S24", 45000, "128GB", "Samsung");
        } else if (kat.equals("Ekmek")) {
            if (urunText.contains("Tam")) u = new Ekmek("Tam Buğday", 15, "Buğday", 300);
            else u = new Ekmek("Çavdar", 20, "Çavdar", 350);
        }

        if (u != null) {
            sepetListesi.add(u);
            sepetModeli.addElement(u.ad + " - " + u.fiyat + " TL");
            toplamGuncelle();
        }
    }

    private void toplamGuncelle() {
        double toplam = 0;
        for (Urun u : sepetListesi) {
            toplam += u.kdvUygula();
        }
        lblSonuc.setText("Toplam (KDV Dahil): " + String.format("%.2f", toplam) + " TL");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SepetArayuzu().setVisible(true));
    }
}