
package com.mycompany.sistemaplikasikegiatankampus;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.net.URL;

public class AplikasiMVC extends Application {

    @Override
    public void start(Stage stage) {

        try {

            // Memanggil halaman Login.fxml
            URL lokasiFXML = getClass().getResource(
                "/com/mycompany/sistemaplikasikegiatankampus/view/Login.fxml"
            );

            if (lokasiFXML == null) {
                throw new Exception(
                    "File Login.fxml tidak ditemukan!"
                );
            }

            // Memuat halaman login
            FXMLLoader loader = new FXMLLoader(lokasiFXML);
            Parent root = loader.load();

            // Membuat scene
            Scene scene = new Scene(root, 800, 650);

            // Memanggil CSS
            URL lokasiCSS = getClass().getResource(
                "/com/mycompany/sistemaplikasikegiatankampus/view/style.css"
            );

            if (lokasiCSS != null) {
                scene.getStylesheets().add(
                    lokasiCSS.toExternalForm()
                );
            }

            // Mengatur jendela aplikasi
            stage.setTitle(
                "Login - Sistem Aplikasi Kegiatan Kampus"
            );

            stage.setScene(scene);
            stage.setResizable(false);
            stage.show();

        } catch (Exception e) {

            System.out.println(
                "Aplikasi gagal dijalankan!"
            );

            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
