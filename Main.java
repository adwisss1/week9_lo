import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<KendaraanListrik> daftarKendaraan = new ArrayList<>();
        daftarKendaraan.add(new MobilListrik("Mobil Listrik", 80.0, 20.0, 10.0));
        daftarKendaraan.add(new MotorListrik("Motor Listrik", 30.0, 10.0, 5.0));
        daftarKendaraan.add(new MobilListrik("Mobil Listrik", 60.0, 45.0, 12.0));
        daftarKendaraan.add(new MotorListrik("Motor Listrik", 25.0, 20.0, 4.0));

        double totalWaktuPengisian = 0.0;
        double totalEnergiDibutuhkan = 0.0;
        for (KendaraanListrik k : daftarKendaraan) {
            double waktu = k.hitungWaktuPengisian();
            double energi = k.hitungEnergiDibutuhkan();

            totalWaktuPengisian += waktu;
            totalEnergiDibutuhkan += energi;

            System.out.printf("%s -> waktu: %.4f jam, energi: %.1f kWh%n", 
                                k.getNama(), waktu, energi);
        }

        System.out.println("-------------------------------------------------------");
        System.out.printf("Total waktu pengisian seluruh kendaraan: %.4f jam%n", totalWaktuPengisian);
        System.out.printf("Total energi dibutuhkan: %.1f kWh%n", totalEnergiDibutuhkan);
    }
}