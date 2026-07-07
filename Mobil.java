// ============================================================
// MOBIL.java - Inheritance dari Kendaraan + Polymorphism
// ============================================================

public class Mobil extends Kendaraan {

    // Field tambahan khusus Mobil
    private int jumlahPintu;
    private String tipeBBM; // "Bensin", "Diesel", "Listrik"

    // ---- CONSTRUCTOR (memanggil constructor parent via super) ----
    public Mobil(String nomorPlat, String merk, int tahunProduksi,
                 String warna, int jumlahPintu, String tipeBBM) {
        super(nomorPlat, merk, tahunProduksi, warna); // panggil constructor Kendaraan
        this.jumlahPintu = jumlahPintu;
        this.tipeBBM = tipeBBM;
    }

    // Getter & Setter
    public int getJumlahPintu() {
        return jumlahPintu;
    }

    public void setJumlahPintu(int jumlahPintu) {
        this.jumlahPintu = jumlahPintu;
    }

    public String getTipeBBM() {
        return tipeBBM;
    }

    public void setTipeBBM(String tipeBBM) {
        this.tipeBBM = tipeBBM;
    }

    // ---- POLYMORPHISM: Override abstract method dari parent ----
    @Override
    public String getJenisKendaraan() {
        return "Mobil";
    }

    @Override
    public double hitungPajak() {
        // Pajak mobil: Rp 1.500.000 base + Rp 50.000 per tahun umur
        double pajak = 1_500_000 + (hitungUmur() * 50_000);
        // Diskon 20% untuk kendaraan listrik
        if (tipeBBM.equalsIgnoreCase("Listrik")) {
            pajak *= 0.8;
        }
        return pajak;
    }

    // ---- Override tampilkanInfo untuk tambah info Mobil ----
    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo(); // panggil method parent dulu
        System.out.println("Pintu     : " + jumlahPintu);
        System.out.println("BBM       : " + tipeBBM);
        System.out.println("================================");
    }
}
