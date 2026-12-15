
package com.mycompany.sistemaplikasikegiatankampus.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class KegiatanController {

    @FXML
    private Label lblStatus;

    @FXML
    public void initialize() {

        if (lblStatus != null) {
            lblStatus.setText(
                "Aplikasi kegiatan kampus siap digunakan."
            );
        }
    }
}
