
package com.mycompany.sistemaplikasikegiatankampus.controller;

import com.mycompany.sistemaplikasikegiatankampus.DialogHelper;
import com.mycompany.sistemaplikasikegiatankampus.model.*;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.event.ActionEvent;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

import java.time.LocalDate;
import java.io.IOException;
import java.net.URL;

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

    private final PengelolaKegiatan pengelola =
            new PengelolaKegiatan();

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

    @FXML
    private void handleSimpan(ActionEvent event) {

        try {

            String nama = txtNama.getText().trim();
            String lokasi = txtLokasi.getText().trim();
            String detail = txtDetail.getText().trim();

            LocalDate tanggal = dpTanggal.getValue();
            int peserta = spnPeserta.getValue();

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

            if (tanggal == null) {

                DialogHelper.tampilkanAlert(
                    Alert.AlertType.WARNING,
                    "Tanggal Kosong",
                    "Silakan pilih tanggal kegiatan."
                );
                return;
            }

            if (peserta <= 0) {

                DialogHelper.tampilkanAlert(
                    Alert.AlertType.WARNING,
                    "Jumlah Peserta Salah",
                    "Jumlah peserta harus lebih dari nol."
                );
                return;
            }

            if (cmbJenis.getValue() == null) {

                DialogHelper.tampilkanAlert(
                    Alert.AlertType.WARNING,
                    "Jenis Kosong",
                    "Silakan pilih jenis kegiatan."
                );
                return;
            }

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

            KegiatanKampus kegiatan;

            switch (cmbJenis.getValue()) {

                case "Workshop":
                    kegiatan = new Workshop(
                        nama, tanggal.toString(),
                        lokasi, peserta, detail
                    );
                    break;

                case "Lomba":
                    kegiatan = new Lomba(
                        nama, tanggal.toString(),
                        lokasi, peserta, detail
                    );
                    break;

                default:
                    kegiatan = new Seminar(
                        nama, tanggal.toString(),
                        lokasi, peserta, detail
                    );
                    break;
            }

            pengelola.tambahKegiatan(kegiatan);
            pengelola.simpanData();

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

    @FXML
    private void handleJenisBerubah(ActionEvent event) {

        if (cmbJenis.getValue() != null) {
            lblStatus.setText(
                "Jenis kegiatan dipilih: "
                + cmbJenis.getValue()
            );
        }
    }

    @FXML
    private void handleKeyboard(KeyEvent event) {

        if (event.getCode().toString().equals("ENTER")) {
            lblStatus.setText(
                "Tombol Enter ditekan pada form."
            );
        }
    }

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

    // FUNGSI LOGOUT
    @FXML
    private void handleLogout(ActionEvent event) {

        boolean keluar = DialogHelper.konfirmasi(
            "Apakah kamu yakin ingin logout?"
        );

        if (keluar) {

            try {

                FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(
                        "/com/mycompany/sistemaplikasikegiatankampus/view/Login.fxml"
                    )
                );

                Parent root = loader.load();
                Scene scene = new Scene(root, 800, 650);

                URL css = getClass().getResource(
                    "/com/mycompany/sistemaplikasikegiatankampus/view/style.css"
                );

                if (css != null) {
                    scene.getStylesheets().add(
                        css.toExternalForm()
                    );
                }

                Stage stage = (Stage)
                    lblStatus.getScene().getWindow();

                stage.setTitle(
                    "Login - Sistem Aplikasi Kegiatan Kampus"
                );

                stage.setScene(scene);
                stage.show();

            } catch (Exception e) {

                DialogHelper.tampilkanAlert(
                    Alert.AlertType.ERROR,
                    "Logout Gagal",
                    e.getMessage()
                );
            }
        }
    }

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
