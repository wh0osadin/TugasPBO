
package com.mycompany.sistemaplikasikegiatankampus.controller;

// Import class dari package model
import com.mycompany.sistemaplikasikegiatankampus.model.*;

// Import DialogHelper dari package utama
import com.mycompany.sistemaplikasikegiatankampus.DialogHelper;

// Import JavaFX
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.event.ActionEvent;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;

// Import Java
import java.time.LocalDate;
import java.io.IOException;

public class FormKegiatanController {

    @FXML private ComboBox<String> cmbJenis;
    @FXML private TextField txtNama;
    @FXML private DatePicker dpTanggal;
    @FXML private TextField txtLokasi;
    @FXML private Spinner<Integer> spnPeserta;
    @FXML private TextArea txtDetail;
    @FXML private CheckBox chkPublikasi;
    @FXML private ListView<String> listKegiatan;
    @FXML private Label lblStatus;

    // Menghubungkan Controller dengan Model
    private final PengelolaKegiatan pengelola =
            new PengelolaKegiatan();

    // Inisialisasi form
    @FXML
    public void initialize() {

        cmbJenis.getItems().addAll(
            "Seminar",
            "Workshop",
            "Lomba"
        );

        cmbJenis.setValue("Seminar");

        spnPeserta.setValueFactory(
            new SpinnerValueFactory.IntegerSpinnerValueFactory(
                1, 1000, 1
            )
        );

        // Memuat data kegiatan
        try {

            pengelola.muatData();

            tampilkanDaftar();

            lblStatus.setText(
                "Data kegiatan berhasil dimuat."
            );

        } catch (IOException | ClassNotFoundException e) {

            lblStatus.setText(
                "Belum ada data kegiatan."
            );
        }
    }

    // Menyimpan kegiatan
    @FXML
    private void handleSimpan(ActionEvent event) {

        try {

            String nama = txtNama.getText().trim();
            String lokasi = txtLokasi.getText().trim();
            String detail = txtDetail.getText().trim();

            LocalDate tanggal = dpTanggal.getValue();

            int peserta = spnPeserta.getValue();

            // Validasi kolom kosong
            if (nama.isEmpty()
                    || lokasi.isEmpty()
                    || detail.isEmpty()) {

                DialogHelper.tampilkanAlert(
                    Alert.AlertType.WARNING,
                    "Input Tidak Lengkap",
                    "Semua kolom harus diisi."
                );

                return;
            }

            // Validasi tanggal
            if (tanggal == null) {

                DialogHelper.tampilkanAlert(
                    Alert.AlertType.WARNING,
                    "Tanggal Kosong",
                    "Silakan pilih tanggal kegiatan."
                );

                return;
            }

            // Validasi jumlah peserta
            if (peserta <= 0) {

                DialogHelper.tampilkanAlert(
                    Alert.AlertType.WARNING,
                    "Jumlah Peserta Salah",
                    "Jumlah peserta harus lebih dari nol."
                );

                return;
            }

            // Validasi jenis kegiatan
            if (cmbJenis.getValue() == null) {

                DialogHelper.tampilkanAlert(
                    Alert.AlertType.WARNING,
                    "Jenis Kosong",
                    "Silakan pilih jenis kegiatan."
                );

                return;
            }

            // Validasi nama duplikat
            for (KegiatanKampus k :
                    pengelola.getDaftarKegiatan()) {

                if (k.getNamaKegiatan()
                        .equalsIgnoreCase(nama)) {

                    DialogHelper.tampilkanAlert(
                        Alert.AlertType.WARNING,
                        "Data Duplikat",
                        "Nama kegiatan sudah tersedia."
                    );

                    return;
                }
            }

            // Membuat objek kegiatan
            KegiatanKampus kegiatan;

            switch (cmbJenis.getValue()) {

                case "Workshop":

                    kegiatan = new Workshop(
                        nama,
                        tanggal.toString(),
                        lokasi,
                        peserta,
                        detail
                    );

                    break;

                case "Lomba":

                    kegiatan = new Lomba(
                        nama,
                        tanggal.toString(),
                        lokasi,
                        peserta,
                        detail
                    );

                    break;

                default:

                    kegiatan = new Seminar(
                        nama,
                        tanggal.toString(),
                        lokasi,
                        peserta,
                        detail
                    );

                    break;
            }

            // Menambahkan data ke Model
            pengelola.tambahKegiatan(kegiatan);

            // Menyimpan data
            pengelola.simpanData();

            // Memperbarui tampilan
            tampilkanDaftar();

            DialogHelper.tampilkanAlert(
                Alert.AlertType.INFORMATION,
                "Berhasil",
                "Kegiatan berhasil disimpan."
            );

            lblStatus.setText(
                "Data berhasil ditambahkan."
            );

            kosongkanForm();

        } catch (IOException e) {

            DialogHelper.tampilkanAlert(
                Alert.AlertType.ERROR,
                "Gagal Menyimpan",
                "Data gagal disimpan: " + e.getMessage()
            );

        } catch (Exception e) {

            DialogHelper.tampilkanAlert(
                Alert.AlertType.ERROR,
                "Kesalahan",
                e.getMessage() == null
                    ? "Terjadi kesalahan pada aplikasi."
                    : e.getMessage()
            );
        }
    }

    // Event perubahan jenis kegiatan
    @FXML
    private void handleJenisBerubah(ActionEvent event) {

        if (cmbJenis.getValue() != null) {

            lblStatus.setText(
                "Jenis kegiatan dipilih: "
                + cmbJenis.getValue()
            );
        }
    }

    // Event keyboard
    @FXML
    private void handleKeyboard(KeyEvent event) {

        if (event.getCode().toString().equals("ENTER")) {

            lblStatus.setText(
                "Tombol Enter ditekan pada form."
            );
        }
    }

    // Event klik daftar kegiatan
    @FXML
    private void handleKlikDaftar(MouseEvent event) {

        if (event.getClickCount() == 2) {

            String dipilih =
                listKegiatan.getSelectionModel()
                    .getSelectedItem();

            if (dipilih != null) {

                DialogHelper.tampilkanAlert(
                    Alert.AlertType.INFORMATION,
                    "Detail Kegiatan",
                    dipilih
                );
            }
        }
    }

    // Dialog catatan
    @FXML
    private void handleCatatan(ActionEvent event) {

        DialogHelper.inputCatatan().ifPresent(catatan -> {

            DialogHelper.tampilkanAlert(
                Alert.AlertType.INFORMATION,
                "Catatan",
                "Catatan: " + catatan
            );
        });
    }

    // Konfirmasi mengosongkan form
    @FXML
    private void handleHapusForm(ActionEvent event) {

        boolean setuju = DialogHelper.konfirmasi(
            "Apakah kamu ingin mengosongkan formulir?"
        );

        if (setuju) {

            kosongkanForm();

            lblStatus.setText(
                "Form berhasil dikosongkan."
            );
        }
    }

    // Menampilkan daftar kegiatan
    private void tampilkanDaftar() {

        listKegiatan.getItems().clear();

        for (KegiatanKampus k :
                pengelola.getDaftarKegiatan()) {

            listKegiatan.getItems().add(
                k.getNamaKegiatan()
                + " | "
                + k.getTanggal()
                + " | "
                + k.getLokasi()
            );
        }
    }

    // Mengosongkan form
    private void kosongkanForm() {

        txtNama.clear();
        txtLokasi.clear();
        txtDetail.clear();

        dpTanggal.setValue(null);

        spnPeserta.getValueFactory().setValue(1);

        chkPublikasi.setSelected(false);

        cmbJenis.setValue("Seminar");
    }
}
