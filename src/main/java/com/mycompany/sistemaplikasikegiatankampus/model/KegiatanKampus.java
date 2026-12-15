package com.mycompany.sistemaplikasikegiatankampus.model;

import java.io.Serializable;

public abstract class KegiatanKampus implements Serializable {

    private static final long serialVersionUID = 1L;

    private String namaKegiatan;
    private String tanggal;
    private String lokasi;
    private int peserta;

    private static int totalKegiatan = 0;

    public KegiatanKampus(String namaKegiatan, String tanggal,
                          String lokasi, int peserta) {

        this.namaKegiatan = namaKegiatan;
        this.tanggal = tanggal;
        this.lokasi = lokasi;
        this.peserta = peserta;

        totalKegiatan++;
    }

    public String getNamaKegiatan() {
        return namaKegiatan;
    }

    public String getTanggal() {
        return tanggal;
    }

    public String getLokasi() {
        return lokasi;
    }

    public int getPeserta() {
        return peserta;
    }

    public static int getTotalKegiatan() {
        return totalKegiatan;
    }

    public abstract void tampilkanInfo();
}
