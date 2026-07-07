// ============================================================
// SistemDataKendaraan.java - MAIN CLASS
// Demo semua konsep OOP dalam satu program
// ============================================================

import java.util.ArrayList;
import java.util.Scanner;

public class SistemDataKendaraan {

    // ArrayList untuk menyimpan data kendaraan (Polymorphism: tipe parent)
    private static ArrayList<Kendaraan> daftarKendaraan = new ArrayList<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Tambahkan data sample
        tambahDataSample();

        int pilihan;
        do {
            tampilkanMenu();
            System.out.print("Pilih menu: ");
            pilihan = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (pilihan) {
                case 1:
                    tampilkanSemuaKendaraan();
                    break;
                case 2:
                    tambahKendaraan(scanner);
                    break;
                case 3:
                    cariKendaraan(scanner);
                    break;
                case 4:
                    hitungTotalPajak();
                    break;
                case 5:
                    System.out.println("\nTerima kasih! Program selesai.");
                    break;
                default:
                    System.out.println("Menu tidak valid!");
            }
        } while (pilihan != 5);

        scanner.close();
    }

    // ---- Menu utama ----
    static void tampilkanMenu() {
        System.out.println("\n╔══════════════════════════════════╗");
        System.out.println("║   SISTEM DATA KENDARAAN v1.0     ║");
        System.out.println("╠══════════════════════════════════╣");
        System.out.println("║  1. Tampilkan Semua Kendaraan    ║");
        System.out.println("║  2. Tambah Kendaraan             ║");
        System.out.println("║  3. Cari Kendaraan (No. Plat)    ║");
        System.out.println("║  4. Hitung Total Pajak           ║");
        System.out.println("║  5. Keluar                       ║");
        System.out.println("╚══════════════════════════════════╝");
    }

    // ---- Data sample ----
    static void tambahDataSample() {
        // POLYMORPHISM: objek Mobil, Motor, Truk disimpan sebagai tipe Kendaraan
        daftarKendaraan.add(new Mobil("B 1234 ABC", "Toyota Avanza", 2020, "Putih", 4, "Bensin"));
        daftarKendaraan.add(new Mobil("B 5678 DEF", "Tesla Model 3", 2023, "Hitam", 4, "Listrik"));
        daftarKendaraan.add(new Motor("B 9012 GHI", "Honda Vario", 2022, "Merah", 125, "Matic"));
        daftarKendaraan.add(new Motor("D 3456 JKL", "Kawasaki Ninja", 2021, "Hijau", 250, "Manual"));
        daftarKendaraan.add(new Truk("B 7890 MNO", "Mitsubishi Colt Diesel", 2018, "Kuning", 8.0, 6));
    }

    // ---- Tampilkan semua (POLYMORPHISM in action) ----
    static void tampilkanSemuaKendaraan() {
        System.out.println("\n=== DAFTAR SEMUA KENDARAAN ===");
        if (daftarKendaraan.isEmpty()) {
            System.out.println("Belum ada data kendaraan.");
            return;
        }
        // Polymorphism: method tampilkanInfo() dipanggil sesuai tipe asli objek
        for (Kendaraan k : daftarKendaraan) {
            k.tampilkanInfo();
        }
        System.out.println("Total kendaraan: " + daftarKendaraan.size());
    }

    // ---- Tambah kendaraan baru ----
    static void tambahKendaraan(Scanner scanner) {
        System.out.println("\nJenis kendaraan:");
        System.out.println("1. Mobil");
        System.out.println("2. Motor");
        System.out.println("3. Truk");
        System.out.print("Pilih: ");
        int jenis = scanner.nextInt();
        scanner.nextLine();

        // Input data umum
        System.out.print("Nomor Plat  : ");
        String plat = scanner.nextLine();
        System.out.print("Merk        : ");
        String merk = scanner.nextLine();
        System.out.print("Tahun       : ");
        int tahun = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Warna       : ");
        String warna = scanner.nextLine();

        // Input data spesifik + buat object sesuai jenis
        switch (jenis) {
            case 1:
                System.out.print("Jumlah Pintu: ");
                int pintu = scanner.nextInt();
                scanner.nextLine();
                System.out.print("Tipe BBM (Bensin/Diesel/Listrik): ");
                String bbm = scanner.nextLine();
                daftarKendaraan.add(new Mobil(plat, merk, tahun, warna, pintu, bbm));
                break;
            case 2:
                System.out.print("CC Mesin    : ");
                int cc = scanner.nextInt();
                scanner.nextLine();
                System.out.print("Jenis (Matic/Manual/Kopling Ganda): ");
                String jenisMotor = scanner.nextLine();
                daftarKendaraan.add(new Motor(plat, merk, tahun, warna, cc, jenisMotor));
                break;
            case 3:
                System.out.print("Kapasitas Muatan (ton): ");
                double muatan = scanner.nextDouble();
                System.out.print("Jumlah Roda : ");
                int roda = scanner.nextInt();
                scanner.nextLine();
                daftarKendaraan.add(new Truk(plat, merk, tahun, warna, muatan, roda));
                break;
            default:
                System.out.println("Jenis tidak valid!");
                return;
        }
        System.out.println("Kendaraan berhasil ditambahkan!");
    }

    // ---- Cari berdasarkan nomor plat ----
    static void cariKendaraan(Scanner scanner) {
        System.out.print("\nMasukkan nomor plat: ");
        String cari = scanner.nextLine();

        for (Kendaraan k : daftarKendaraan) {
            if (k.getNomorPlat().equalsIgnoreCase(cari)) {
                System.out.println("\nKendaraan ditemukan:");
                k.tampilkanInfo(); // Polymorphism
                return;
            }
        }
        System.out.println("Kendaraan dengan plat \"" + cari + "\" tidak ditemukan.");
    }

    // ---- Hitung total pajak (POLYMORPHISM: hitungPajak() beda tiap subclass) ----
    static void hitungTotalPajak() {
        System.out.println("\n=== RINGKASAN PAJAK ===");
        double totalPajak = 0;
        for (Kendaraan k : daftarKendaraan) {
            System.out.printf("%-20s | %-12s | Pajak: Rp %,.0f%n",
                    k.getMerk(), k.getJenisKendaraan(), k.hitungPajak());
            totalPajak += k.hitungPajak();
        }
        System.out.println("----------------------------------------------");
        System.out.printf("TOTAL PAJAK SEMUA KENDARAAN: Rp %,.0f%n", totalPajak);
    }
}
