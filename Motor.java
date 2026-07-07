// ============================================================
// MOTOR.java - Inheritance dari Kendaraan + Polymorphism
// ============================================================

public class Motor extends Kendaraan {

    // Field tambahan khusus Motor
    private int ccMesin;
    private String jenisMotor; // "Matic", "Manual", "Kopling Ganda"

    // ---- CONSTRUCTOR ----
    public Motor(String nomorPlat, String merk, int tahunProduksi,
                 String warna, int ccMesin, String jenisMotor) {
        super(nomorPlat, merk, tahunProduksi, warna);
        this.ccMesin = ccMesin;
        this.jenisMotor = jenisMotor;
    }

    // Getter & Setter
    public int getCcMesin() {
        return ccMesin;
    }

    public void setCcMesin(int ccMesin) {
        this.ccMesin = ccMesin;
    }

    public String getJenisMotor() {
        return jenisMotor;
    }

    public void setJenisMotor(String jenisMotor) {
        this.jenisMotor = jenisMotor;
    }

    // ---- POLYMORPHISM: Override abstract method ----
    @Override
    public String getJenisKendaraan() {
        return "Motor";
    }

    @Override
    public double hitungPajak() {
        // Pajak motor: Rp 250.000 base
        // Tambahan berdasarkan CC mesin
        double pajak = 250_000;
        if (ccMesin <= 150) {
            pajak += 100_000;
        } else if (ccMesin <= 250) {
            pajak += 250_000;
        } else {
            pajak += 500_000; // motor gede
        }
        pajak += hitungUmur() * 25_000;
        return pajak;
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("CC Mesin  : " + ccMesin + " cc");
        System.out.println("Jenis     : " + jenisMotor);
        System.out.println("================================");
    }
}
