package com.mycompany.sistemaplikasikegiatankampus;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class PengelolaFile {

    private static final String FILE_DATA =
            "data_kegiatan.dat";

    private static final String FILE_LOG =
            "log_kegiatan.txt";


    public static void tulisLog(String aktivitas) {

        try (FileWriter writer =
                new FileWriter(FILE_LOG, true)) {

            writer.write(aktivitas + "\n");

            System.out.println(
                "Aktivitas berhasil dicatat!"
            );

        } catch (IOException e) {

            System.out.println(
                "Gagal menulis log: " + e.getMessage()
            );
        }
    }

    // =====================================
    // 2. MEMBACA FILE TEKS (SCANNER)
    // =====================================

    public static void bacaLog() {

        // Membuat objek File
        File file = new File(FILE_LOG);

        // Memeriksa keberadaan file
        if (!file.exists()) {

            System.out.println(
                "File log belum tersedia."
            );

            return;
        }

        try (Scanner reader = new Scanner(file)) {

            System.out.println(
                "\n===== RIWAYAT KEGIATAN KAMPUS ====="
            );

            while (reader.hasNextLine()) {

                String data = reader.nextLine();

                System.out.println(data);
            }

        } catch (IOException e) {

            System.out.println(
                "Gagal membaca log: " + e.getMessage()
            );
        }
    }

    // =====================================
    // 3. SERIALIZATION
    // =====================================

    public static void simpanData(
            ArrayList<KegiatanKampus> daftarKegiatan) {

        try (FileOutputStream file =
                    new FileOutputStream(FILE_DATA);

             ObjectOutputStream output =
                    new ObjectOutputStream(file)) {

            output.writeObject(daftarKegiatan);

            System.out.println(
                "Data kegiatan berhasil disimpan!"
            );

            tulisLog("Data kegiatan berhasil disimpan.");

        } catch (IOException e) {

            System.out.println(
                "Gagal menyimpan data: " + e.getMessage()
            );
        }
    }

    // =====================================
    // 4. DESERIALIZATION
    // =====================================

    @SuppressWarnings("unchecked")
    public static ArrayList<KegiatanKampus> muatData() {

        File file = new File(FILE_DATA);

        if (!file.exists()) {

            System.out.println(
                "File data belum tersedia."
            );

            return new ArrayList<>();
        }

        try (FileInputStream inputFile =
                    new FileInputStream(file);

             ObjectInputStream input =
                    new ObjectInputStream(inputFile)) {

            ArrayList<KegiatanKampus> data =
                    (ArrayList<KegiatanKampus>)
                    input.readObject();

            System.out.println(
                "Data kegiatan berhasil dimuat!"
            );

            tulisLog("Data kegiatan berhasil dimuat.");

            return data;

        } catch (IOException | ClassNotFoundException e) {

            System.out.println(
                "Gagal memuat data: " + e.getMessage()
            );

            return null;
        }
    }
}