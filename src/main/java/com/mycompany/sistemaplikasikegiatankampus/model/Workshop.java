
package com.mycompany.sistemaplikasikegiatankampus.model;

public class Workshop extends KegiatanKampus
        implements DapatDiikuti {

    private String materi;

    public Workshop(String namaKegiatan, String tanggal,
                    String lokasi, int peserta, String materi) {

        super(namaKegiatan, tanggal, lokasi, peserta);
        this.materi = materi;
    }

    public String getMateri() {
        return materi;
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("Workshop: " + getNamaKegiatan());
        System.out.println("Materi: " + materi);
    }

    @Override
    public void daftarPeserta(int jumlah) {
        System.out.println("Peserta workshop: " + jumlah);
    }
}
