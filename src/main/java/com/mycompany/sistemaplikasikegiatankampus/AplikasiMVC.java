
package com.mycompany.sistemaplikasikegiatankampus;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class AplikasiMVC extends Application {

    @Override
    public void start(Stage stage) {

        try {

            FXMLLoader loader = new FXMLLoader(
                getClass().getResource(
                    "/com/mycompany/sistemaplikasikegiatankampus/view/FormKegiatanMVC.fxml"
                )
            );

            Parent root = loader.load();

            Scene scene = new Scene(root, 800, 650);

java.net.URL css = getClass().getResource(
    "/com/mycompany/sistemaplikasikegiatankampus/view/style.css"
);

if (css != null) {
    scene.getStylesheets().add(css.toExternalForm());
}

stage.setTitle("Sistem Aplikasi Kegiatan Kampus - Modul 15");
stage.setScene(scene);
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
