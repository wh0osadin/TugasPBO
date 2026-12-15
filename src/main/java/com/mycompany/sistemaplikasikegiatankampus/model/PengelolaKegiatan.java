
package com.mycompany.sistemaplikasikegiatankampus.model;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PengelolaKegiatan {

    private static final String FILE_DATA =
            "data_kegiatan_mvc.dat";

    private final ArrayList<KegiatanKampus> daftarKegiatan;

    // Constructor
    public PengelolaKegiatan() {
        daftarKegiatan = new ArrayList<>();
    }

    // Menambahkan kegiatan
    public void tambahKegiatan(KegiatanKampus kegiatan) {

        if (kegiatan == null) {
            throw new IllegalArgumentException(
                "Kegiatan tidak boleh kosong"
            );
        }

        daftarKegiatan.add(kegiatan);
    }

    // Menghapus kegiatan
    public void hapusKegiatan(KegiatanKampus kegiatan) {
        daftarKegiatan.remove(kegiatan);
    }

    // Mengambil daftar kegiatan
    public List<KegiatanKampus> getDaftarKegiatan() {

        return Collections.unmodifiableList(
            new ArrayList<>(daftarKegiatan)
        );
    }

    // Menghitung jumlah kegiatan
    public int getJumlahKegiatan() {
        return daftarKegiatan.size();
    }

    // Menyimpan data ke file
    public void simpanData() throws IOException {

        try (
            ObjectOutputStream output =
                new ObjectOutputStream(
                    new FileOutputStream(FILE_DATA)
                )
        ) {

            output.writeObject(daftarKegiatan);
        }
    }

    // Membaca data dari file
    @SuppressWarnings("unchecked")
    public void muatData()
            throws IOException, ClassNotFoundException {

        File file = new File(FILE_DATA);

        if (!file.exists()) {
            return;
        }

        try (
            ObjectInputStream input =
                new ObjectInputStream(
                    new FileInputStream(file)
                )
        ) {

            ArrayList<KegiatanKampus> data =
                (ArrayList<KegiatanKampus>)
                    input.readObject();

            daftarKegiatan.clear();
            daftarKegiatan.addAll(data);
        }
    }
}
