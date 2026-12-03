package com.mycompany.sistemaplikasikegiatankampus;

// Class Seminar merupakan turunan dari KegiatanKampus
public class Seminar extends KegiatanKampus {

    // Atribut khusus seminar
    private String pemateri;

    // Constructor seminar
    public Seminar(String namaKegiatan,
                   String tanggal,
                   String lokasi,
                   int peserta,
                   String pemateri) {

        // Memanggil constructor superclass
        super(namaKegiatan, tanggal, lokasi, peserta);

        this.pemateri = pemateri;
    }

    // Getter untuk mengambil nama pemateri
    public String getPemateri() {
        return pemateri;
    }

    // Menampilkan informasi seminar
    @Override
    public void tampilkanInfo() {

        System.out.println("\n=== DATA SEMINAR ===");
        System.out.println("Nama Kegiatan : " + namaKegiatan);
        System.out.println("Tanggal       : " + tanggal);
        System.out.println("Lokasi        : " + lokasi);
        System.out.println("Jumlah Peserta: " + peserta);
        System.out.println("Pemateri      : " + pemateri);
    }
}