package com.mycompany.sistemaplikasikegiatankampus;

import java.io.Serializable;

public abstract class KegiatanKampus
        implements Serializable, DapatDiikuti {

    private static final long serialVersionUID = 1L;

    protected String namaKegiatan;
    protected String tanggal;
    protected String lokasi;
    protected int peserta;

    public static int totalKegiatan = 0;

    public KegiatanKampus(String namaKegiatan,
                          String tanggal,
                          String lokasi,
                          int peserta) {

        this.namaKegiatan = namaKegiatan;
        this.tanggal = tanggal;
        this.lokasi = lokasi;
        this.peserta = peserta;

        totalKegiatan++;
    }

    // Method abstract untuk menampilkan informasi kegiatan
    public abstract void tampilkanInfo();

    // Method untuk mendaftarkan peserta
    @Override
    public void daftarPeserta(int jumlah) {

        // Memastikan jumlah peserta valid
        if (jumlah > 0) {
            peserta += jumlah;

            System.out.println(
                jumlah + " peserta berhasil didaftarkan."
            );

        } else {
            System.out.println(
                "Jumlah peserta harus lebih dari 0."
            );
        }
    }

    // Getter untuk mengambil nama kegiatan
    public String getNamaKegiatan() {
        return namaKegiatan;
    }

    // Getter untuk mengambil tanggal kegiatan
    public String getTanggal() {
        return tanggal;
    }

    // Getter untuk mengambil lokasi kegiatan
    public String getLokasi() {
        return lokasi;
    }

    // Getter untuk mengambil jumlah peserta
    public int getPeserta() {
        return peserta;
    }

    // Getter untuk mengambil total kegiatan
    public static int getTotalKegiatan() {
        return totalKegiatan;
    }
}