
package com.mycompany.sistemaplikasikegiatankampus.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.event.ActionEvent;

public class LoginController {

    @FXML
    private TextField txtUsername;

    @FXML
    private PasswordField txtPassword;

    @FXML
    private void handleLogin(ActionEvent event) {

        String username = txtUsername.getText().trim();
        String password = txtPassword.getText();

        if (username.isEmpty() || password.isEmpty()) {

            tampilkanPesan(
                Alert.AlertType.WARNING,
                "Login Gagal",
                "Username dan password harus diisi."
            );

            return;
        }

        // Akun untuk pengujian aplikasi
        if (username.equals("admin")
                && password.equals("12345")) {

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
                    scene.getStylesheets().add(
                        css.toExternalForm()
                    );
                }

                Stage stage = (Stage)
                    txtUsername.getScene().getWindow();

                stage.setTitle(
                    "Sistem Aplikasi Kegiatan Kampus"
                );

                stage.setScene(scene);
                stage.show();

            } catch (Exception e) {

                tampilkanPesan(
                    Alert.AlertType.ERROR,
                    "Kesalahan",
                    "Halaman utama gagal dibuka: "
                    + e.getMessage()
                );
            }

        } else {

            tampilkanPesan(
                Alert.AlertType.ERROR,
                "Login Gagal",
                "Username atau password salah."
            );
        }
    }

    private void tampilkanPesan(
            Alert.AlertType jenis,
            String judul,
            String pesan) {

        Alert alert = new Alert(jenis);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }
}
