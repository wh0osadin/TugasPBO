
package com.mycompany.sistemaplikasikegiatankampus.model;

public class Lomba extends KegiatanKampus
        implements DapatDiikuti {

    private String kategori;

    public Lomba(String namaKegiatan, String tanggal,
                 String lokasi, int peserta, String kategori) {

        super(namaKegiatan, tanggal, lokasi, peserta);
        this.kategori = kategori;
    }

    public String getKategori() {
        return kategori;
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("Lomba: " + getNamaKegiatan());
        System.out.println("Kategori: " + kategori);
    }

    @Override
    public void daftarPeserta(int jumlah) {
        System.out.println("Peserta lomba: " + jumlah);
    }
}
