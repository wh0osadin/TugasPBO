package com.mycompany.sistemaplikasikegiatankampus;

// Class Lomba merupakan turunan KegiatanKampus
public class Lomba extends KegiatanKampus {

    // Atribut khusus lomba
    private String kategori;

    // Constructor lomba
    public Lomba(String namaKegiatan,
                 String tanggal,
                 String lokasi,
                 int peserta,
                 String kategori) {

        // Memanggil constructor superclass
        super(namaKegiatan, tanggal, lokasi, peserta);

        this.kategori = kategori;
    }

    // Getter untuk mengambil kategori lomba
    public String getKategori() {
        return kategori;
    }

    // Menampilkan informasi lomba
    @Override
    public void tampilkanInfo() {

        System.out.println("\n=== DATA LOMBA ===");
        System.out.println("Nama Kegiatan : " + namaKegiatan);
        System.out.println("Tanggal       : " + tanggal);
        System.out.println("Lokasi        : " + lokasi);
        System.out.println("Jumlah Peserta: " + peserta);
        System.out.println("Kategori      : " + kategori);
    }
}