package com.mycompany.sistemaplikasikegiatankampus;

// Class Workshop merupakan turunan KegiatanKampus
public class Workshop extends KegiatanKampus {

    // Atribut khusus workshop
    private String materi;

    // Constructor workshop
    public Workshop(String namaKegiatan,
                    String tanggal,
                    String lokasi,
                    int peserta,
                    String materi) {

        // Memanggil constructor superclass
        super(namaKegiatan, tanggal, lokasi, peserta);

        this.materi = materi;
    }

    // Getter untuk mengambil materi workshop
    public String getMateri() {
        return materi;
    }

    // Menampilkan informasi workshop
    @Override
    public void tampilkanInfo() {

        System.out.println("\n=== DATA WORKSHOP ===");
        System.out.println("Nama Kegiatan : " + namaKegiatan);
        System.out.println("Tanggal       : " + tanggal);
        System.out.println("Lokasi        : " + lokasi);
        System.out.println("Jumlah Peserta: " + peserta);
        System.out.println("Materi        : " + materi);
    }
}