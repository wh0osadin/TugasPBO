
package com.mycompany.sistemaplikasikegiatankampus;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.control.Alert;

public class AplikasiModul14 extends Application {

    @Override
    public void start(Stage stage) {

        try {
            String alamat = "/com/mycompany/sistemaplikasikegiatankampus/FormKegiatan.fxml";

java.net.URL lokasi = getClass().getResource(alamat);

System.out.println("LOKASI FXML: " + lokasi);

if (lokasi == null) {
    throw new RuntimeException("File FormKegiatan.fxml tidak ditemukan!");
}

FXMLLoader loader = new FXMLLoader(lokasi);
Parent root = loader.load();

            Scene scene = new Scene(root, 900, 700);

            stage.setTitle("Sistem Kegiatan Kampus - Modul 14");
            stage.setScene(scene);
            stage.show();

        } catch (Exception e) {

    e.printStackTrace();

    Alert alert = new Alert(Alert.AlertType.ERROR);
    alert.setTitle("Kesalahan Aplikasi");
    alert.setHeaderText("FXML gagal dibuka");
    alert.setContentText(e.toString());
    alert.showAndWait();
}
    }

    public static void main(String[] args) {
        launch(args);
    }
}
