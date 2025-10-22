public class MotorListrik extends KendaraanListrik {

    public MotorListrik(String nama, double kapasitasBaterai, double dayaSaatini, double kecepatanPengisian) {
        super(nama, kapasitasBaterai, dayaSaatini, kecepatanPengisian);
    }

    @Override
    public double hitungWaktuPengisian() {
        double waktuMotor = (getKapasitasBaterai() - getDayaSaatini()) / getKecepatanPengisian();
        double efisiensi = 1.05;
        
        return waktuMotor * efisiensi;
    }
}