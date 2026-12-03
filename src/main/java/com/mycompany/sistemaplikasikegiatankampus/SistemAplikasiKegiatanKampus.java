package com.mycompany.sistemaplikasikegiatankampus;

import java.util.ArrayList;
import java.util.Scanner;

// Main class untuk menjalankan aplikasi kegiatan kampus
public class SistemAplikasiKegiatanKampus {

    // Scanner untuk menerima input pengguna
    static Scanner input = new Scanner(System.in);

    // ArrayList untuk menyimpan seluruh objek kegiatan
    static ArrayList<KegiatanKampus> daftarKegiatan =
            new ArrayList<>();

    // =====================================
    // 1. MENAMBAHKAN KEGIATAN
    // =====================================

    public static void tambahKegiatan() {

        System.out.println("\n=== TAMBAH KEGIATAN ===");
        System.out.println("1. Seminar");
        System.out.println("2. Workshop");
        System.out.println("3. Lomba");

        System.out.print("Pilih jenis kegiatan: ");
        int pilihan = input.nextInt();
        input.nextLine();

        // Menginput data umum kegiatan
        System.out.print("Nama Kegiatan: ");
        String nama = input.nextLine();

        System.out.print("Tanggal: ");
        String tanggal = input.nextLine();

        System.out.print("Lokasi: ");
        String lokasi = input.nextLine();

        System.out.print("Jumlah Peserta: ");
        int peserta = input.nextInt();
        input.nextLine();

        // Variabel untuk menampung objek kegiatan
        KegiatanKampus kegiatan = null;

        // Membuat objek berdasarkan jenis kegiatan
        switch (pilihan) {

            case 1:

                System.out.print("Nama Pemateri: ");
                String pemateri = input.nextLine();

                kegiatan = new Seminar(
                    nama, tanggal, lokasi,
                    peserta, pemateri
                );

                break;

            case 2:

                System.out.print("Materi Workshop: ");
                String materi = input.nextLine();

                kegiatan = new Workshop(
                    nama, tanggal, lokasi,
                    peserta, materi
                );

                break;

            case 3:

                System.out.print("Kategori Lomba: ");
                String kategori = input.nextLine();

                kegiatan = new Lomba(
                    nama, tanggal, lokasi,
                    peserta, kategori
                );

                break;

            default:

                System.out.println(
                    "Jenis kegiatan tidak tersedia!"
                );

                return;
        }

        // Menambahkan objek ke ArrayList
        daftarKegiatan.add(kegiatan);

        System.out.println(
            "Kegiatan berhasil ditambahkan!"
        );

        // Menyimpan aktivitas ke file log
        PengelolaFile.tulisLog(
            "Menambahkan kegiatan: " + nama
        );
    }

    // =====================================
    // 2. MENAMPILKAN KEGIATAN
    // =====================================

    public static void tampilkanKegiatan() {

        System.out.println("\n=== DAFTAR KEGIATAN KAMPUS ===");

        // Memeriksa apakah daftar kegiatan kosong
        if (daftarKegiatan.isEmpty()) {

            System.out.println(
                "Belum ada kegiatan yang tersedia."
            );

            return;
        }

        // Menampilkan seluruh kegiatan
        for (int i = 0;
             i < daftarKegiatan.size(); i++) {

            System.out.println(
                "\nKegiatan ke-" + (i + 1)
            );

            daftarKegiatan.get(i).tampilkanInfo();
        }

        System.out.println(
            "\nTotal kegiatan: " + daftarKegiatan.size()
        );
    }

    // =====================================
    // 3. MENCARI KEGIATAN
    // =====================================

    public static void cariKegiatan()
            throws KegiatanTidakDitemukanException {

        System.out.print(
            "Masukkan nama kegiatan yang dicari: "
        );

        String nama = input.nextLine();

        // Melakukan pencarian berdasarkan nama
        for (KegiatanKampus kegiatan : daftarKegiatan) {

            if (kegiatan.getNamaKegiatan()
                    .equalsIgnoreCase(nama)) {

                System.out.println(
                    "\nKegiatan berhasil ditemukan!"
                );

                kegiatan.tampilkanInfo();

                return;
            }
        }

        // Melempar exception jika kegiatan tidak ditemukan
        throw new KegiatanTidakDitemukanException(
            "Kegiatan tidak ditemukan!"
        );
    }

    // =====================================
    // 4. MENDAFTARKAN PESERTA
    // =====================================

    public static void daftarPeserta()
            throws KegiatanTidakDitemukanException {

        System.out.print(
            "Masukkan nama kegiatan: "
        );

        String nama = input.nextLine();

        // Mencari kegiatan berdasarkan nama
        for (KegiatanKampus kegiatan : daftarKegiatan) {

            if (kegiatan.getNamaKegiatan()
                    .equalsIgnoreCase(nama)) {

                System.out.print(
                    "Jumlah peserta yang mendaftar: "
                );

                int jumlah = input.nextInt();
                input.nextLine();

                // Menjalankan method interface
                kegiatan.daftarPeserta(jumlah);

                // Mencatat aktivitas pendaftaran
                if (jumlah > 0) {

                    PengelolaFile.tulisLog(
                        "Pendaftaran peserta pada kegiatan: "
                        + nama + ", jumlah: " + jumlah
                    );
                }

                return;
            }
        }

        // Exception jika kegiatan tidak ditemukan
        throw new KegiatanTidakDitemukanException(
            "Kegiatan tidak ditemukan!"
        );
    }

    // =====================================
    // 5. MENU UTAMA PROGRAM
    // =====================================

    public static void main(String[] args) {

        // Memuat data yang sebelumnya telah disimpan
        System.out.println("Memeriksa data tersimpan...");

        ArrayList<KegiatanKampus> data =
                PengelolaFile.muatData();

        // Menggunakan data hasil deserialization
        if (data != null) {

            daftarKegiatan = data;

            // Memperbarui jumlah kegiatan
            KegiatanKampus.totalKegiatan =
                    daftarKegiatan.size();
        }

        int pilihan;

        // Perulangan menu utama
        do {

            System.out.println("\n==================================");
            System.out.println("  SISTEM APLIKASI KEGIATAN KAMPUS");
            System.out.println("==================================");

            System.out.println("1. Tambah Kegiatan");
            System.out.println("2. Tampilkan Kegiatan");
            System.out.println("3. Cari Kegiatan");
            System.out.println("4. Daftar Peserta");
            System.out.println("5. Simpan Data");
            System.out.println("6. Muat Data");
            System.out.println("7. Tampilkan Riwayat Kegiatan");
            System.out.println("8. Keluar");

            System.out.print("Pilih Menu: ");

            pilihan = input.nextInt();
            input.nextLine();

            // Menjalankan menu sesuai pilihan pengguna
            try {

                switch (pilihan) {

                    case 1:

                        tambahKegiatan();

                        break;

                    case 2:

                        tampilkanKegiatan();

                        break;

                    case 3:

                        cariKegiatan();

                        break;

                    case 4:

                        daftarPeserta();

                        break;

                    case 5:

                        // Menjalankan serialization
                        PengelolaFile.simpanData(
                            daftarKegiatan
                        );

                        break;

                    case 6:

                        // Menjalankan deserialization
                        ArrayList<KegiatanKampus> hasil =
                                PengelolaFile.muatData();

                        // Memperbarui daftar kegiatan
                        if (hasil != null) {

                            daftarKegiatan = hasil;

                            KegiatanKampus.totalKegiatan =
                                    daftarKegiatan.size();
                        }

                        break;

                    case 7:

                        // Membaca isi file log
                        PengelolaFile.bacaLog();

                        break;

                    case 8:

                        // Menyimpan data sebelum keluar
                        PengelolaFile.simpanData(
                            daftarKegiatan
                        );

                        System.out.println(
                            "Terima kasih telah menggunakan aplikasi!"
                        );

                        break;

                    default:

                        System.out.println(
                            "Pilihan menu tidak tersedia!"
                        );
                }

            } catch (KegiatanTidakDitemukanException e) {

                // Menampilkan pesan exception
                System.out.println(e.getMessage());
            }

        } while (pilihan != 8);

        // Menutup Scanner setelah program selesai
        input.close();
    }
}