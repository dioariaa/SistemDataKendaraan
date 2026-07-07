// ============================================================
// TRUK.java - Inheritance dari Kendaraan + Polymorphism
// ============================================================

public class Truk extends Kendaraan {

    // Field tambahan khusus Truk
    private double kapasitasMuatan; // dalam ton
    private int jumlahRoda;

    // ---- CONSTRUCTOR ----
    public Truk(String nomorPlat, String merk, int tahunProduksi,
                String warna, double kapasitasMuatan, int jumlahRoda) {
        super(nomorPlat, merk, tahunProduksi, warna);
        this.kapasitasMuatan = kapasitasMuatan;
        this.jumlahRoda = jumlahRoda;
    }

    // Getter & Setter
    public double getKapasitasMuatan() {
        return kapasitasMuatan;
    }

    public void setKapasitasMuatan(double kapasitasMuatan) {
        this.kapasitasMuatan = kapasitasMuatan;
    }

    public int getJumlahRoda() {
        return jumlahRoda;
    }

    public void setJumlahRoda(int jumlahRoda) {
        this.jumlahRoda = jumlahRoda;
    }

    // ---- POLYMORPHISM: Override abstract method ----
    @Override
    public String getJenisKendaraan() {
        return "Truk";
    }

    @Override
    public double hitungPajak() {
        // Pajak truk: lebih mahal, berdasarkan kapasitas muatan
        double pajak = 2_000_000;
        pajak += kapasitasMuatan * 500_000; // per ton kapasitas
        pajak += hitungUmur() * 75_000;
        return pajak;
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.printf("Muatan    : %.1f ton%n", kapasitasMuatan);
        System.out.println("Roda      : " + jumlahRoda);
        System.out.println("================================");
    }
}
