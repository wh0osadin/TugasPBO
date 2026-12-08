
package com.mycompany.sistemaplikasikegiatankampus;

import java.util.ArrayList;
import java.util.Locale;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class AplikasiKegiatanKampusFX extends Application {

    private final ObservableList<KegiatanKampus> dataTampilan =
            FXCollections.observableArrayList();

    private FilteredList<KegiatanKampus> dataFilter;

    private Stage stage;
    private TextField fieldCari;
    private TableView<KegiatanKampus> tabel;
    private Label labelTotal;
    private Label labelStatus;

    private TextField fieldNama;
    private TextField fieldTanggal;
    private TextField fieldLokasi;
    private TextField fieldPeserta;
    private TextField fieldDetail;
    private ComboBox<String> pilihanJenis;

    private final String warnaBiru = "#2457C5";

    @Override
    public void start(Stage primaryStage) {

        stage = primaryStage;

        stage.setTitle("Sistem Aplikasi Kegiatan Kampus");
        stage.setMinWidth(900);
        stage.setMinHeight(620);

        muatDataAwal();
        tampilkanLogin();

        stage.show();
    }

    private void muatDataAwal() {

        ArrayList<KegiatanKampus> data =
                PengelolaFile.muatData();

        if (data != null) {
            dataTampilan.setAll(data);
            KegiatanKampus.totalKegiatan = data.size();
        }
    }

    // ================= HALAMAN LOGIN =================

    private void tampilkanLogin() {

        Label logo = new Label("KAMPUS");
        logo.setStyle(
                "-fx-font-size: 15px;"
                + "-fx-font-weight: bold;"
                + "-fx-text-fill: " + warnaBiru + ";"
        );

        Label judul = new Label(
                "Sistem Aplikasi\nKegiatan Kampus"
        );

        judul.setStyle(
                "-fx-font-size: 29px;"
                + "-fx-font-weight: bold;"
                + "-fx-text-fill: #17233D;"
        );

        Label keterangan = new Label(
                "Kelola informasi dan pendaftaran kegiatan kampus dalam satu aplikasi."
        );

        keterangan.setWrapText(true);

        TextField username = new TextField();
        username.setPromptText("Masukkan username");
        username.setPrefHeight(42);

        PasswordField password = new PasswordField();
        password.setPromptText("Masukkan password");
        password.setPrefHeight(42);

        Label pesan = new Label(
                "Isi username dan password untuk masuk."
        );

        Button tombolMasuk =
                tombolUtama("Masuk ke Dashboard");

        tombolMasuk.setMaxWidth(Double.MAX_VALUE);

        tombolMasuk.setOnAction(e -> {

            if (username.getText().trim().isEmpty()
                    || password.getText().isEmpty()) {

                pesan.setText(
                        "Username dan password wajib diisi."
                );

            } else {

                PengelolaFile.tulisLog(
                        "Pengguna masuk ke aplikasi."
                );

                tampilkanDashboard();
            }
        });

        password.setOnAction(e -> tombolMasuk.fire());

        VBox form = new VBox(
                13,
                logo,
                judul,
                keterangan,
                new Label("Username"),
                username,
                new Label("Password"),
                password,
                tombolMasuk,
                pesan
        );

        form.setPadding(new Insets(34));
        form.setMaxWidth(430);
        form.setStyle(
                "-fx-background-color: white;"
                + "-fx-background-radius: 18;"
        );

        StackPane latar = new StackPane(form);

        latar.setPadding(new Insets(30));
        latar.setStyle(
                "-fx-background-color: "
                + "linear-gradient(to bottom right, #EAF0FF, #F7F9FC);"
        );

        Scene sceneLogin = new Scene(latar, 1000, 680);

        stage.setScene(sceneLogin);
        stage.centerOnScreen();
    }

    // ================= DASHBOARD =================

    private void tampilkanDashboard() {

        dataFilter = new FilteredList<>(
                dataTampilan,
                item -> true
        );

        BorderPane root = new BorderPane();

        root.setStyle(
                "-fx-background-color: #F4F6FA;"
        );

        // Bagian atas menggunakan HBox

        Label namaAplikasi =
                new Label("Kegiatan Kampus");

        namaAplikasi.setStyle(
                "-fx-font-size: 19px;"
                + "-fx-font-weight: bold;"
        );

        Button tombolKeluar =
                tombolSekunder("Keluar");

        tombolKeluar.setOnAction(e -> {

            PengelolaFile.simpanData(
                    new ArrayList<>(dataTampilan)
            );

            PengelolaFile.tulisLog(
                    "Pengguna keluar dari aplikasi."
            );

            tampilkanLogin();
        });

        Region ruang = new Region();

        HBox.setHgrow(
                ruang,
                Priority.ALWAYS
        );

        HBox navbar = new HBox(
                12,
                namaAplikasi,
                ruang,
                new Label("Sistem Informasi"),
                tombolKeluar
        );

        navbar.setAlignment(Pos.CENTER_LEFT);
        navbar.setPadding(
                new Insets(16, 24, 16, 24)
        );

        navbar.setStyle(
                "-fx-background-color: white;"
                + "-fx-border-color: #E6EAF1;"
        );

        root.setTop(navbar);

        // Sidebar menggunakan VBox

        Label menuTitle =
                new Label("MENU UTAMA");

        Button menuDashboard =
                tombolMenu("Dashboard");

        Button menuRiwayat =
                tombolMenu("Riwayat Aktivitas");

        menuDashboard.setOnAction(
                e -> tampilkanDashboard()
        );

        menuRiwayat.setOnAction(
                e -> tampilkanRiwayat()
        );

        VBox sidebar = new VBox(
                12,
                menuTitle,
                menuDashboard,
                menuRiwayat
        );

        sidebar.setPadding(
                new Insets(24, 14, 24, 14)
        );

        sidebar.setPrefWidth(190);
        sidebar.setStyle(
                "-fx-background-color: white;"
        );

        root.setLeft(sidebar);

        // Bagian tengah dashboard

        Label heading =
                new Label("Dashboard Kegiatan");

        heading.setStyle(
                "-fx-font-size: 25px;"
                + "-fx-font-weight: bold;"
        );

        Label subheading = new Label(
                "Kelola kegiatan seminar, workshop, dan lomba kampus."
        );

        labelTotal = new Label();

        VBox kartu = new VBox(
                6,
                new Label("TOTAL KEGIATAN"),
                labelTotal
        );

        kartu.setPadding(new Insets(17));

        kartu.setStyle(
                "-fx-background-color: white;"
                + "-fx-background-radius: 12;"
        );

        labelTotal.setStyle(
                "-fx-font-size: 27px;"
                + "-fx-font-weight: bold;"
                + "-fx-text-fill: " + warnaBiru + ";"
        );

        perbaruiTotal();

        buatFormKegiatan();

        // Pencarian menggunakan KeyEvent

        fieldCari = new TextField();
        fieldCari.setPromptText(
                "Cari nama kegiatan..."
        );

        fieldCari.setPrefWidth(280);

        fieldCari.setOnKeyReleased(
                e -> terapkanPencarian()
        );

        fieldCari.setOnKeyPressed(e -> {
            if (e.getCode() == KeyCode.ESCAPE) {
                fieldCari.clear();
                terapkanPencarian();
            }
        });

        Button tombolSegarkan =
                tombolSekunder("Segarkan");

        tombolSegarkan.setOnAction(e -> {

            fieldCari.clear();
            terapkanPencarian();

            perbaruiStatus(
                    "Daftar kegiatan diperbarui."
            );
        });

        HBox barPencarian = new HBox(
                10,
                fieldCari,
                tombolSegarkan
        );

        barPencarian.setAlignment(
                Pos.CENTER_LEFT
        );

        buatTabel();

        labelStatus =
                new Label("Aplikasi siap digunakan.");

        VBox konten = new VBox(
                16,
                heading,
                subheading,
                kartu,
                buatPanelForm(),
                barPencarian,
                tabel,
                labelStatus
        );

        konten.setPadding(
                new Insets(24)
        );

        VBox.setVgrow(
                tabel,
                Priority.ALWAYS
        );

        root.setCenter(konten);

        Scene sceneDashboard =
                new Scene(root, 1100, 760);

        stage.setScene(sceneDashboard);
        stage.centerOnScreen();
    }

    // ================= FORM KEGIATAN =================

    private void buatFormKegiatan() {

        pilihanJenis = new ComboBox<>();

        pilihanJenis.getItems().addAll(
                "Seminar",
                "Workshop",
                "Lomba"
        );

        pilihanJenis.setValue("Seminar");
        pilihanJenis.setMaxWidth(
                Double.MAX_VALUE
        );

        fieldNama = new TextField();
        fieldNama.setPromptText(
                "Contoh: Seminar Teknologi"
        );

        fieldTanggal = new TextField();
        fieldTanggal.setPromptText(
                "Contoh: 20 Desember 2026"
        );

        fieldLokasi = new TextField();
        fieldLokasi.setPromptText(
                "Contoh: Aula Kampus"
        );

        fieldPeserta = new TextField();
        fieldPeserta.setPromptText(
                "Jumlah peserta"
        );

        fieldDetail = new TextField();
        fieldDetail.setPromptText(
                "Pemateri / Materi / Kategori"
        );

        pilihanJenis.setOnAction(e -> {

            String petunjuk;

            if (pilihanJenis.getValue().equals("Seminar")) {
                petunjuk = "Nama pemateri";

            } else if (pilihanJenis.getValue().equals("Workshop")) {
                petunjuk = "Materi workshop";

            } else {
                petunjuk = "Kategori lomba";
            }

            fieldDetail.setPromptText(petunjuk);
        });
    }

    private VBox buatPanelForm() {

        Label judulForm =
                new Label("Tambah Kegiatan Baru");

        GridPane grid = new GridPane();

        grid.setHgap(12);
        grid.setVgap(9);

        grid.add(new Label("Jenis Kegiatan"), 0, 0);
        grid.add(pilihanJenis, 1, 0);

        grid.add(new Label("Nama Kegiatan"), 2, 0);
        grid.add(fieldNama, 3, 0);

        grid.add(new Label("Tanggal"), 0, 1);
        grid.add(fieldTanggal, 1, 1);

        grid.add(new Label("Lokasi"), 2, 1);
        grid.add(fieldLokasi, 3, 1);

        grid.add(new Label("Jumlah Peserta"), 0, 2);
        grid.add(fieldPeserta, 1, 2);

        grid.add(new Label("Detail Jenis"), 2, 2);
        grid.add(fieldDetail, 3, 2);

        for (int i = 0; i < 4; i++) {

            ColumnConstraints col =
                    new ColumnConstraints();

            col.setHgrow(Priority.ALWAYS);
            col.setPercentWidth(25);

            grid.getColumnConstraints().add(col);
        }

        Button tombolSimpan =
                tombolUtama("Simpan Kegiatan");

        tombolSimpan.setOnAction(
                e -> simpanKegiatanDariForm()
        );

        HBox barTombol =
                new HBox(tombolSimpan);

        barTombol.setAlignment(
                Pos.CENTER_RIGHT
        );

        VBox panel = new VBox(
                12,
                judulForm,
                grid,
                barTombol
        );

        panel.setPadding(new Insets(17));

        panel.setStyle(
                "-fx-background-color: white;"
                + "-fx-background-radius: 12;"
        );

        return panel;
    }

    // ================= TABEL DATA =================

    private void buatTabel() {

        tabel = new TableView<>();

        tabel.setItems(dataFilter);

        tabel.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY
        );

        TableColumn<KegiatanKampus, String> nama =
                new TableColumn<>("Nama Kegiatan");

        nama.setCellValueFactory(c ->
                new javafx.beans.property.SimpleStringProperty(
                        c.getValue().getNamaKegiatan()
                )
        );

        TableColumn<KegiatanKampus, String> jenis =
                new TableColumn<>("Jenis");

        jenis.setCellValueFactory(c ->
                new javafx.beans.property.SimpleStringProperty(
                        c.getValue() instanceof Seminar
                        ? "Seminar"
                        : c.getValue() instanceof Workshop
                        ? "Workshop"
                        : "Lomba"
                )
        );

        TableColumn<KegiatanKampus, String> tanggal =
                new TableColumn<>("Tanggal");

        tanggal.setCellValueFactory(c ->
                new javafx.beans.property.SimpleStringProperty(
                        c.getValue().getTanggal()
                )
        );

        TableColumn<KegiatanKampus, String> lokasi =
                new TableColumn<>("Lokasi");

        lokasi.setCellValueFactory(c ->
                new javafx.beans.property.SimpleStringProperty(
                        c.getValue().getLokasi()
                )
        );

        TableColumn<KegiatanKampus, String> peserta =
                new TableColumn<>("Peserta");

        peserta.setCellValueFactory(c ->
                new javafx.beans.property.SimpleStringProperty(
                        String.valueOf(
                                c.getValue().getPeserta()
                        )
                )
        );

        tabel.getColumns().addAll(
                nama,
                jenis,
                tanggal,
                lokasi,
                peserta
        );

        tabel.setPlaceholder(
                new Label("Belum ada kegiatan.")
        );

        // MouseEvent: klik dua kali untuk melihat detail

        tabel.setOnMouseClicked(e -> {

            if (e.getClickCount() == 2) {

                KegiatanKampus dipilih =
                        tabel.getSelectionModel()
                                .getSelectedItem();

                if (dipilih != null) {
                    tampilkanDetail(dipilih);
                }
            }
        });
    }

    // ================= MENYIMPAN KEGIATAN =================

    private void simpanKegiatanDariForm() {

        String nama =
                fieldNama.getText().trim();

        String tanggal =
                fieldTanggal.getText().trim();

        String lokasi =
                fieldLokasi.getText().trim();

        String jumlahText =
                fieldPeserta.getText().trim();

        String detail =
                fieldDetail.getText().trim();

        if (nama.isEmpty()
                || tanggal.isEmpty()
                || lokasi.isEmpty()
                || jumlahText.isEmpty()
                || detail.isEmpty()) {

            tampilkanPeringatan(
                    "Semua kolom kegiatan harus diisi."
            );

            return;
        }

        int jumlah;

        try {

            jumlah = Integer.parseInt(jumlahText);

            if (jumlah < 0) {
                throw new NumberFormatException();
            }

        } catch (NumberFormatException ex) {

            tampilkanPeringatan(
                    "Jumlah peserta harus berupa angka 0 atau lebih."
            );

            return;
        }

        KegiatanKampus kegiatan;

        switch (pilihanJenis.getValue()) {

            case "Workshop":

                kegiatan = new Workshop(
                        nama,
                        tanggal,
                        lokasi,
                        jumlah,
                        detail
                );

                break;

            case "Lomba":

                kegiatan = new Lomba(
                        nama,
                        tanggal,
                        lokasi,
                        jumlah,
                        detail
                );

                break;

            default:

                kegiatan = new Seminar(
                        nama,
                        tanggal,
                        lokasi,
                        jumlah,
                        detail
                );
        }

        dataTampilan.add(kegiatan);

        simpanKeFile();

        tabel.refresh();

        perbaruiTotal();

        fieldNama.clear();
        fieldTanggal.clear();
        fieldLokasi.clear();
        fieldPeserta.clear();
        fieldDetail.clear();

        pilihanJenis.setValue("Seminar");

        perbaruiStatus(
                "Kegiatan " + nama
                + " berhasil ditambahkan dan disimpan."
        );
    }

    // ================= PENCARIAN =================

    private void terapkanPencarian() {

        String kata = fieldCari.getText() == null
                ? ""
                : fieldCari.getText()
                        .trim()
                        .toLowerCase(Locale.ROOT);

        dataFilter.setPredicate(k ->
                kata.isEmpty()
                || k.getNamaKegiatan()
                        .toLowerCase(Locale.ROOT)
                        .contains(kata)
                || k.getLokasi()
                        .toLowerCase(Locale.ROOT)
                        .contains(kata)
        );
    }

    // ================= DETAIL KEGIATAN =================

    private void tampilkanDetail(KegiatanKampus k) {

        String detail =
                "Nama: " + k.getNamaKegiatan()
                + "\nTanggal: " + k.getTanggal()
                + "\nLokasi: " + k.getLokasi()
                + "\nPeserta: " + k.getPeserta();

        if (k instanceof Seminar) {

            detail += "\nPemateri: "
                    + ((Seminar) k).getPemateri();

        } else if (k instanceof Workshop) {

            detail += "\nMateri: "
                    + ((Workshop) k).getMateri();

        } else if (k instanceof Lomba) {

            detail += "\nKategori: "
                    + ((Lomba) k).getKategori();
        }

        Alert alert =
                new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle("Detail Kegiatan");
        alert.setHeaderText(k.getNamaKegiatan());
        alert.setContentText(detail);

        alert.showAndWait();
    }

    // ================= RIWAYAT AKTIVITAS =================

    private void tampilkanRiwayat() {

        PengelolaFile.bacaLog();

        Alert alert =
                new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle("Riwayat Aktivitas");

        alert.setHeaderText(
                "Riwayat aktivitas tersimpan"
        );

        alert.setContentText(
                "Riwayat aktivitas ditampilkan melalui console "
                + "dan disimpan pada file log_kegiatan.txt."
        );

        alert.showAndWait();
    }

    // ================= PENYIMPANAN DATA =================

    private void simpanKeFile() {

        PengelolaFile.simpanData(
                new ArrayList<>(dataTampilan)
        );
    }

    private void perbaruiTotal() {

        if (labelTotal != null) {

            labelTotal.setText(
                    String.valueOf(dataTampilan.size())
            );
        }
    }

    private void perbaruiStatus(String pesan) {

        if (labelStatus != null) {
            labelStatus.setText(pesan);
        }
    }

    private void tampilkanPeringatan(String pesan) {

        Alert alert =
                new Alert(Alert.AlertType.WARNING);

        alert.setTitle("Periksa Input");

        alert.setHeaderText(
                "Data belum dapat diproses"
        );

        alert.setContentText(pesan);

        alert.showAndWait();
    }

    // ================= TOMBOL =================

    private Button tombolUtama(String teks) {

        Button b = new Button(teks);

        b.setStyle(
                "-fx-background-color: " + warnaBiru + ";"
                + "-fx-text-fill: white;"
                + "-fx-font-weight: bold;"
                + "-fx-background-radius: 8;"
                + "-fx-padding: 11 18;"
        );

        pasangEfekHover(
                b,
                warnaBiru,
                "#1744A8"
        );

        return b;
    }

    private Button tombolSekunder(String teks) {

        Button b = new Button(teks);

        b.setStyle(
                "-fx-background-color: #EDF2FF;"
                + "-fx-text-fill: " + warnaBiru + ";"
                + "-fx-font-weight: bold;"
                + "-fx-background-radius: 8;"
                + "-fx-padding: 9 15;"
        );

        pasangEfekHover(
                b,
                "#EDF2FF",
                "#DCE6FF"
        );

        return b;
    }

    private Button tombolMenu(String teks) {

        Button b = new Button(teks);

        b.setMaxWidth(Double.MAX_VALUE);

        b.setAlignment(
                Pos.CENTER_LEFT
        );

        b.setStyle(
                "-fx-background-color: transparent;"
                + "-fx-text-fill: #46536B;"
                + "-fx-padding: 11;"
                + "-fx-background-radius: 8;"
        );

        pasangEfekHover(
                b,
                "transparent",
                "#EEF2FA"
        );

        return b;
    }

    // MouseEvent: efek hover pada tombol

    private void pasangEfekHover(
            Button tombol,
            String normal,
            String hover) {

        tombol.setOnMouseEntered(e ->
                tombol.setStyle(
                        tombol.getStyle().replace(
                                normal,
                                hover
                        )
                )
        );

        tombol.setOnMouseExited(e ->
                tombol.setStyle(
                        tombol.getStyle().replace(
                                hover,
                                normal
                        )
                )
        );
    }

    public static void main(String[] args) {

        launch(args);
    }
}
