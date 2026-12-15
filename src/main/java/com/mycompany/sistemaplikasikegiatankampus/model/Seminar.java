
package com.mycompany.sistemaplikasikegiatankampus.model;

public class Seminar extends KegiatanKampus
        implements DapatDiikuti {

    private String pemateri;

    public Seminar(String namaKegiatan, String tanggal,
                   String lokasi, int peserta, String pemateri) {

        super(namaKegiatan, tanggal, lokasi, peserta);
        this.pemateri = pemateri;
    }

    public String getPemateri() {
        return pemateri;
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("Seminar: " + getNamaKegiatan());
        System.out.println("Pemateri: " + pemateri);
    }

    @Override
    public void daftarPeserta(int jumlah) {
        System.out.println("Peserta seminar: " + jumlah);
    }
}
