// ============================================================
// KENDARAAN.java - Abstract Class (Abstraction + Encapsulation)
// ============================================================

public abstract class Kendaraan {

    // ---- ENCAPSULATION: field private, akses via getter/setter ----
    private String nomorPlat;
    private String merk;
    private int tahunProduksi;
    private String warna;
    private boolean statusAktif;

    // ---- CONSTRUCTOR ----
    public Kendaraan(String nomorPlat, String merk, int tahunProduksi, String warna) {
        this.nomorPlat = nomorPlat;
        this.merk = merk;
        this.tahunProduksi = tahunProduksi;
        this.warna = warna;
        this.statusAktif = true; // default aktif
    }

    // ---- GETTER & SETTER (Encapsulation) ----
    public String getNomorPlat() {
        return nomorPlat;
    }

    public void setNomorPlat(String nomorPlat) {
        this.nomorPlat = nomorPlat;
    }

    public String getMerk() {
        return merk;
    }

    public void setMerk(String merk) {
        this.merk = merk;
    }

    public int getTahunProduksi() {
        return tahunProduksi;
    }

    public void setTahunProduksi(int tahunProduksi) {
        if (tahunProduksi > 1900 && tahunProduksi <= 2026) {
            this.tahunProduksi = tahunProduksi;
        } else {
            System.out.println("Tahun produksi tidak valid!");
        }
    }

    public String getWarna() {
        return warna;
    }

    public void setWarna(String warna) {
        this.warna = warna;
    }

    public boolean isStatusAktif() {
        return statusAktif;
    }

    public void setStatusAktif(boolean statusAktif) {
        this.statusAktif = statusAktif;
    }

    // ---- METHOD biasa ----
    public String getStatus() {
        return statusAktif ? "Aktif" : "Tidak Aktif";
    }

    public int hitungUmur() {
        return 2026 - tahunProduksi;
    }

    // ---- ABSTRACT METHOD (wajib di-override oleh subclass) ----
    public abstract String getJenisKendaraan();

    public abstract double hitungPajak();

    // ---- METHOD untuk tampilkan info ----
    public void tampilkanInfo() {
        System.out.println("================================");
        System.out.println("Jenis     : " + getJenisKendaraan());
        System.out.println("No. Plat  : " + nomorPlat);
        System.out.println("Merk      : " + merk);
        System.out.println("Tahun     : " + tahunProduksi);
        System.out.println("Warna     : " + warna);
        System.out.println("Umur      : " + hitungUmur() + " tahun");
        System.out.println("Status    : " + getStatus());
        System.out.printf("Pajak     : Rp %,.0f%n", hitungPajak());
    }
}
