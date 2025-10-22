public class MobilListrik extends KendaraanListrik {

    public MobilListrik(String nama, double kapasitasBaterai, double dayaSaatini, double kecepatanPengisian) {
        super(nama, kapasitasBaterai, dayaSaatini, kecepatanPengisian);
    }

    @Override
    public double hitungWaktuPengisian() {
        double waktuMobil = (getKapasitasBaterai() - getDayaSaatini()) / getKecepatanPengisian();
        double efisiensi = 1.1;
        return waktuMobil * efisiensi;
    }
}