import java.util.Scanner;
import java.util.NoSuchElementException;

/*
 * PROJECT UTS PERORANGAN - ALGORITMA PEMROGRAMAN
 * Tema   : Sistem Penilaian Kualitas Sinyal WiFi/Jaringan
 * Bahasa : Java (aplikasi console)
 *
 * Fitur sesuai spesifikasi dokumen:
 * 1. Menu utama (3 proses + 1 keluar)
 * 2. Input data dari pengguna
 * 3. Perhitungan utama (rata-rata RSSI)
 * 4. Percabangan (if-else / switch-case)
 * 5. Perulangan (for, while, do-while)
 * 6. Validasi input (negatif, bagi nol, batas data, pilihan menu)
 * 7. Output terformat dengan satuan dan keterangan
 * 8. Pesan kesalahan untuk input tidak sesuai
 */
public class PenilaianSinyalWiFi {

    // Konstanta batas nilai yang valid (sesuai ketentuan validasi)
    static final double MIN_RSSI = -100.0; // dBm, batas sinyal terlemah
    static final double MAX_RSSI = 0.0;    // dBm, batas sinyal terkuat
    static final int MIN_SAMPEL = 1;
    static final int MAX_SAMPEL = 20;      // jumlah data di luar batas ditolak

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int pilihan = 0;

        try {
            // Perulangan utama: do-while, program kembali ke menu sampai user pilih keluar
            do {
                tampilkanMenu();
                pilihan = bacaPilihanMenu(sc);

                // Percabangan menu utama memakai switch-case
                switch (pilihan) {
                    case 1:
                        hitungRataRataRSSI(sc);
                        break;
                    case 2:
                        analisisKondisiJaringan(sc);
                        break;
                    case 3:
                        tampilkanInfoProgram();
                        break;
                    case 4:
                        System.out.println("\nProgram selesai. Terima kasih.");
                        break;
                    default:
                        // Validasi: pilihan menu di luar opsi
                        System.out.println("\n[ERROR] Pilihan menu tidak tersedia. Pilih 1-4.");
                }

                if (pilihan != 4) {
                    System.out.println("Tekan Enter untuk kembali ke menu utama...\n");
                }

            } while (pilihan != 4);
        } catch (NoSuchElementException e) {
            // Jaga-jaga jika input habis di tengah jalan, program berhenti rapi tanpa error
            System.out.println("\nInput berakhir. Program dihentikan.");
        } finally {
            sc.close();
        }
    }

    // Menampilkan tampilan menu utama
    static void tampilkanMenu() {
        System.out.println("\n====================================");
        System.out.println("  PENILAIAN KUALITAS SINYAL WIFI/JARINGAN");
        System.out.println("====================================");
        System.out.println("1. Hitung rata-rata kekuatan sinyal (RSSI)");
        System.out.println("2. Analisis kondisi/stabilitas jaringan");
        System.out.println("3. Tampilkan informasi program");
        System.out.println("4. Keluar");
        System.out.print("Pilih menu: ");
    }

    // Membaca pilihan menu, validasi input harus berupa angka
    static int bacaPilihanMenu(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.println("[ERROR] Masukkan hanya berupa angka.");
            sc.next(); // buang input tidak valid
            System.out.print("Pilih menu: ");
        }
        int pilihan = sc.nextInt();
        if (sc.hasNextLine()) sc.nextLine(); // bersihkan newline sisa
        return pilihan;
    }

    // Fitur 1: hitung rata-rata RSSI dari beberapa sampel data
    static void hitungRataRataRSSI(Scanner sc) {
        int n;

        // Validasi: jumlah data di luar batas ditolak
        while (true) {
            System.out.print("Masukkan jumlah data sampel (" + MIN_SAMPEL + "-" + MAX_SAMPEL + "): ");
            while (!sc.hasNextInt()) {
                System.out.println("[ERROR] Jumlah data harus berupa angka bulat.");
                sc.next();
                System.out.print("Masukkan jumlah data sampel (" + MIN_SAMPEL + "-" + MAX_SAMPEL + "): ");
            }
            n = sc.nextInt();
            if (sc.hasNextLine()) sc.nextLine();
            if (n < MIN_SAMPEL || n > MAX_SAMPEL) {
                System.out.println("[ERROR] Jumlah data di luar batas (" + MIN_SAMPEL + "-" + MAX_SAMPEL + ").");
            } else {
                break;
            }
        }

        double total = 0;

        // Perulangan for: baca n sampel data RSSI
        for (int i = 1; i <= n; i++) {
            double rssi = bacaRSSIValid(sc, i);
            total += rssi; // operator aritmatika (penjumlahan)
        }

        // Validasi: hindari pembagian dengan nol (n sudah dipastikan > 0, tetap dijaga)
        if (n == 0) {
            System.out.println("[ERROR] Tidak ada data untuk dihitung.");
            return;
        }

        double rataRata = total / n; // perhitungan utama
        String kategori = kategoriSinyal(rataRata);

        // Output terformat dengan satuan dan keterangan
        System.out.printf("%nHasil rata-rata kekuatan sinyal : %.2f dBm%n", rataRata);
        System.out.println("Kategori kualitas sinyal         : " + kategori);
    }

    // Membaca satu nilai RSSI dengan validasi rentang
    static double bacaRSSIValid(Scanner sc, int index) {
        double rssi;
        while (true) {
            System.out.print("Data ke-" + index + " - RSSI (dBm, antara " + MIN_RSSI + " s.d. " + MAX_RSSI + "): ");
            while (!sc.hasNextDouble()) {
                System.out.println("[ERROR] Nilai RSSI harus berupa angka.");
                sc.next();
                System.out.print("Data ke-" + index + " - RSSI (dBm, antara " + MIN_RSSI + " s.d. " + MAX_RSSI + "): ");
            }
            rssi = sc.nextDouble();
            if (sc.hasNextLine()) sc.nextLine();
            if (rssi < MIN_RSSI || rssi > MAX_RSSI) {
                System.out.println("[ERROR] Nilai RSSI tidak valid (di luar rentang " + MIN_RSSI + " s.d. " + MAX_RSSI + " dBm).");
            } else {
                break;
            }
        }
        return rssi;
    }

    // Percabangan if-else untuk menentukan kategori kualitas sinyal
    static String kategoriSinyal(double rssi) {
        String kategori;
        if (rssi >= -50) {
            kategori = "Sangat baik (Excellent)";
        } else if (rssi >= -60) {
            kategori = "Baik (Good)";
        } else if (rssi >= -70) {
            kategori = "Cukup (Fair)";
        } else {
            kategori = "Buruk (Poor)";
        }
        return kategori;
    }

    // Fitur 2: analisis kondisi/stabilitas jaringan berdasarkan RSSI dan packet loss
    static void analisisKondisiJaringan(Scanner sc) {
        double rssi = bacaRSSIValid(sc, 1);
        double packetLoss = bacaPacketLossValid(sc);

        String status;

        // Percabangan if-else dengan operator logika (&&)
        if (rssi >= -60 && packetLoss <= 5) {
            status = "Stabil";
        } else if (rssi >= -70 && packetLoss <= 15) {
            status = "Cukup stabil";
        } else {
            status = "Tidak stabil";
        }

        System.out.printf("%nRSSI         : %.2f dBm%n", rssi);
        System.out.printf("Packet loss  : %.2f %%%n", packetLoss);
        System.out.println("Status jaringan : " + status);
    }

    // Validasi input packet loss (negatif tidak diperbolehkan, maksimal 100%)
    static double bacaPacketLossValid(Scanner sc) {
        double pl;
        while (true) {
            System.out.print("Masukkan packet loss (%, 0-100): ");
            while (!sc.hasNextDouble()) {
                System.out.println("[ERROR] Packet loss harus berupa angka.");
                sc.next();
                System.out.print("Masukkan packet loss (%, 0-100): ");
            }
            pl = sc.nextDouble();
            if (sc.hasNextLine()) sc.nextLine();
            if (pl < 0) {
                // Validasi: angka negatif tidak diperbolehkan
                System.out.println("[ERROR] Packet loss tidak boleh negatif.");
            } else if (pl > 100) {
                System.out.println("[ERROR] Packet loss tidak boleh lebih dari 100%.");
            } else {
                break;
            }
        }
        return pl;
    }

    // Fitur 3: menampilkan informasi program
    static void tampilkanInfoProgram() {
        System.out.println("\n--- INFORMASI PROGRAM ---");
        System.out.println("Nama program : Sistem Penilaian Kualitas Sinyal WiFi/Jaringan");
        System.out.println("Tema         : Teknik Elektro - Analisis Sinyal");
        System.out.println("Bahasa       : Java");
        System.out.println("Fungsi       : Menghitung rata-rata RSSI, menentukan");
        System.out.println("               kategori sinyal, dan status stabilitas jaringan.");
        System.out.println("Dibuat oleh  : [Nama Mahasiswa] - [NIM]");
    }
}