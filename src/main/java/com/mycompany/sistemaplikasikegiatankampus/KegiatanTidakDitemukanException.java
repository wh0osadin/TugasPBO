package com.mycompany.sistemaplikasikegiatankampus;

// Custom exception untuk kegiatan yang tidak ditemukan
public class KegiatanTidakDitemukanException extends Exception {

    // Constructor untuk menerima pesan kesalahan
    public KegiatanTidakDitemukanException(String pesan) {

        // Mengirim pesan ke class Exception
        super(pesan);
    }
}