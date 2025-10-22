public abstract class KendaraanListrik implements KonsumsiEnergi {
    private final String nama;
    private final double kapasitasBaterai; 
    private final double dayaSaatini;     
    private final double kecepatanPengisian; 

    public KendaraanListrik(String nama, double kapasitasBaterai, double dayaSaatini, double kecepatanPengisian) {
        this.nama = nama;
        this.kapasitasBaterai = kapasitasBaterai;
        this.dayaSaatini = dayaSaatini;
        this.kecepatanPengisian = kecepatanPengisian;
    }
    public String getNama() {
        return nama;
    }
    public abstract double hitungWaktuPengisian();

    @Override
    public double hitungEnergiDibutuhkan() {
        return kapasitasBaterai - dayaSaatini;
    }
    protected double getKapasitasBaterai() {
        return kapasitasBaterai;
    }

    protected double getDayaSaatini() {
        return dayaSaatini;
    }

    protected double getKecepatanPengisian() {
        return kecepatanPengisian;
    }
}