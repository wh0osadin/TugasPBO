
package com.mycompany.sistemaplikasikegiatankampus;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.event.ActionEvent;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;

import java.time.LocalDate;
import java.util.ArrayList;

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

    private ArrayList<KegiatanKampus> daftarKegiatan =
            new ArrayList<>();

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

        ArrayList<KegiatanKampus> data =
                PengelolaFile.muatData();

        if (data != null) {
            daftarKegiatan.addAll(data);
            tampilkanDaftar();
        }

        lblStatus.setText("Aplikasi siap digunakan.");
    }

    @FXML
    private void handleSimpan(ActionEvent event) {

        try {

            String nama = txtNama.getText().trim();
            String lokasi = txtLokasi.getText().trim();
            String detail = txtDetail.getText().trim();

            LocalDate tanggal = dpTanggal.getValue();

            int peserta = spnPeserta.getValue();

            // Validasi 1: kolom kosong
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

            // Validasi 2: tanggal
            if (tanggal == null) {

                DialogHelper.tampilkanAlert(
                    Alert.AlertType.WARNING,
                    "Tanggal Kosong",
                    "Silakan pilih tanggal kegiatan."
                );

                return;
            }

            // Validasi 3: jumlah peserta
            if (peserta <= 0) {

                DialogHelper.tampilkanAlert(
                    Alert.AlertType.WARNING,
                    "Jumlah Peserta Salah",
                    "Jumlah peserta harus lebih dari nol."
                );

                return;
            }

            // Validasi 4: duplikasi nama
            for (KegiatanKampus k : daftarKegiatan) {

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
            }

            daftarKegiatan.add(kegiatan);

            PengelolaFile.simpanData(daftarKegiatan);

            PengelolaFile.tulisLog(
                "Menambahkan kegiatan: " + nama
            );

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

        } catch (NumberFormatException e) {

            DialogHelper.tampilkanAlert(
                Alert.AlertType.ERROR,
                "Kesalahan Angka",
                "Periksa kembali nilai angka."
            );

        } catch (Exception e) {

            DialogHelper.tampilkanAlert(
                Alert.AlertType.ERROR,
                "Kesalahan",
                e.getMessage()
            );
        }
    }

    @FXML
    private void handleJenisBerubah(ActionEvent event) {

        Object sumber = event.getSource();

        if (sumber == cmbJenis) {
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
            lblStatus.setText("Form berhasil dikosongkan.");
        }
    }

    private void tampilkanDaftar() {

        listKegiatan.getItems().clear();

        for (KegiatanKampus k : daftarKegiatan) {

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
