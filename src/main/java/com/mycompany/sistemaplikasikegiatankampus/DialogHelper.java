
package com.mycompany.sistemaplikasikegiatankampus;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextInputDialog;
import java.util.Optional;

public class DialogHelper {

    public static void tampilkanAlert(
            Alert.AlertType tipe,
            String judul,
            String pesan) {

        Alert alert = new Alert(tipe);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }

    public static boolean konfirmasi(String pesan) {

        Alert alert = new Alert(
            Alert.AlertType.CONFIRMATION
        );

        alert.setTitle("Konfirmasi");
        alert.setHeaderText("Konfirmasi tindakan");
        alert.setContentText(pesan);

        Optional<ButtonType> hasil = alert.showAndWait();

        return hasil.isPresent()
                && hasil.get() == ButtonType.OK;
    }

    public static Optional<String> inputCatatan() {

        TextInputDialog dialog =
                new TextInputDialog();

        dialog.setTitle("Catatan Kegiatan");
        dialog.setHeaderText("Tambah Catatan");
        dialog.setContentText("Masukkan catatan:");

        return dialog.showAndWait();
    }
}
