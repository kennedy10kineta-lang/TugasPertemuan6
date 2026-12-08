package com.mycompany.PetCareApp;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.StringConverter;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class PetCareApp extends Application {

    private static final String WARNA_BIRU = "#17324D";
    private static final String WARNA_BIRU_MUDA = "#EAF2F8";
    private static final String WARNA_AKSI = "#247BA0";

    private KlinikHewan klinik;
    private final TransaksiPerawatan transaksi = new TransaksiPerawatan();
    private Stage primaryStage;
    private Scene sceneLogin;
    private Scene sceneDashboard;
    private BorderPane dashboardRoot;

    private Label lblStatusDashboard;
    private Label lblJumlahHewan;
    private Label lblJumlahPemilik;
    private ListView<Hewan> daftarHewanView;
    private TextArea areaDetailHewan;
    private TextField txtCari;

    @Override
    public void start(Stage primaryStage) {
        this.primaryStage = primaryStage;

        klinik = new KlinikHewan("Pet Care Clinic");
        boolean dataDimuat = klinik.muatDataDariFile();

        if (!dataDimuat) {
            isiDataAwal();
        }

        sceneLogin = buatSceneLogin();
        sceneDashboard = buatSceneDashboard();

        primaryStage.setTitle("Pet Care Clinic | Login");
        primaryStage.setScene(sceneLogin);
        primaryStage.setMinWidth(420);
        primaryStage.setMinHeight(430);
        primaryStage.setResizable(false);
        primaryStage.centerOnScreen();

        // Auto-save saat pengguna menutup jendela aplikasi.
        primaryStage.setOnCloseRequest(event -> klinik.simpanDataKeFile());
        primaryStage.show();
    }

    private void isiDataAwal() {
        klinik.tambahHewan(new Anjing(101, "Bruno", 3, "Golden Retriever"));
        klinik.tambahHewan(new Kucing(102, "Mochi", 2, "Bulu Panjang"));
        klinik.tambahHewan(new Anjing(103, "Max", 4, "Beagle"));

        klinik.tambahPemilik(new Pemilik(201, "Aulia", "081234567890"));
        klinik.tambahPemilik(new Pemilik(202, "Rani", "082345678901"));
    }

    // =========================================================
    // SCENE 1: LOGIN
    // Layout yang digunakan: VBox, GridPane, dan HBox.
    // Controls: Label, TextField, PasswordField, dan Button.
    // Event: ActionEvent dan KeyEvent.
    // =========================================================
    private Scene buatSceneLogin() {
        VBox root = new VBox(18);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(32));
        root.setStyle("-fx-background-color: #F3F7FA;");

        Label lblLogo = new Label("PET CARE");
        lblLogo.setStyle("-fx-font-size: 29px; -fx-font-weight: bold; -fx-text-fill: " + WARNA_BIRU + ";");

        Label lblJudul = new Label("CLINIC MANAGEMENT SYSTEM");
        lblJudul.setStyle("-fx-font-size: 13px; -fx-text-fill: #60758A; -fx-font-weight: bold;");

        GridPane formLogin = new GridPane();
        formLogin.setHgap(12);
        formLogin.setVgap(14);
        formLogin.setAlignment(Pos.CENTER);

        Label lblUsername = new Label("Username");
        TextField txtUsername = new TextField();
        txtUsername.setPromptText("Masukkan username");
        txtUsername.setPrefWidth(220);

        Label lblPassword = new Label("Password");
        PasswordField txtPassword = new PasswordField();
        txtPassword.setPromptText("Masukkan password");

        formLogin.add(lblUsername, 0, 0);
        formLogin.add(txtUsername, 1, 0);
        formLogin.add(lblPassword, 0, 1);
        formLogin.add(txtPassword, 1, 1);

        Label lblPesan = new Label("Silakan login untuk mengelola data klinik.");
        lblPesan.setStyle("-fx-text-fill: #60758A;");
        lblPesan.setWrapText(true);

        Button btnLogin = buatTombol("Masuk", WARNA_AKSI);
        btnLogin.setMaxWidth(Double.MAX_VALUE);

        Runnable aksiLogin = () -> {
            String username = txtUsername.getText().trim();
            String password = txtPassword.getText();

            if (username.equals("admin") && password.equals("12345")) {
                lblPesan.setText("Login berhasil. Membuka dashboard...");
                primaryStage.setTitle("Pet Care Clinic | Dashboard");
                primaryStage.setScene(sceneDashboard);
                primaryStage.setResizable(true);
                primaryStage.setMinWidth(900);
                primaryStage.setMinHeight(620);
                primaryStage.setWidth(1120);
                primaryStage.setHeight(720);
                primaryStage.centerOnScreen();
                perbaruiRingkasan();
            } else {
                lblPesan.setText("Login gagal. Periksa username dan password.");
                lblPesan.setStyle("-fx-text-fill: #B42318; -fx-font-weight: bold;");
                tampilkanAlert(Alert.AlertType.ERROR, "Login Gagal",
                        "Username atau password yang dimasukkan tidak sesuai.");
            }
        };

        // ActionEvent: tombol Masuk diklik.
        btnLogin.setOnAction(event -> aksiLogin.run());

        // ActionEvent dan KeyEvent: Enter pada PasswordField juga menjalankan login.
        txtPassword.setOnAction(event -> aksiLogin.run());
        txtPassword.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ENTER) {
                aksiLogin.run();
            }
        });

        pasangEfekHover(btnLogin, WARNA_AKSI, "#185D7A");

        HBox barisTombol = new HBox(btnLogin);
        barisTombol.setAlignment(Pos.CENTER);

        Label lblAkunDemo = new Label("Akun demo: admin  |  Password: 12345");
        lblAkunDemo.setStyle("-fx-font-size: 11px; -fx-text-fill: #8293A3;");

        root.getChildren().addAll(lblLogo, lblJudul, formLogin, barisTombol, lblPesan, lblAkunDemo);
        return new Scene(root, 460, 460);
    }

    // =========================================================
    // SCENE 2: DASHBOARD
    // Layout utama: BorderPane, dengan HBox, VBox, dan GridPane
    // pada bagian-bagian dashboard.
    // =========================================================
    private Scene buatSceneDashboard() {
        dashboardRoot = new BorderPane();
        dashboardRoot.setStyle("-fx-background-color: #F4F7FA;");
        dashboardRoot.setTop(buatHeader());
        dashboardRoot.setLeft(buatSidebar());
        dashboardRoot.setCenter(buatPanelBeranda());
        dashboardRoot.setBottom(buatFooter());
        return new Scene(dashboardRoot, 1120, 720);
    }

    private HBox buatHeader() {
        HBox header = new HBox(15);
        header.setAlignment(Pos.CENTER_LEFT);
        header.setPadding(new Insets(16, 22, 16, 22));
        header.setStyle("-fx-background-color: " + WARNA_BIRU + ";");

        VBox identitas = new VBox(3);
        Label lblNama = new Label("PET CARE CLINIC");
        lblNama.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: white;");
        Label lblSub = new Label("Pet Care Management System");
        lblSub.setStyle("-fx-font-size: 11px; -fx-text-fill: #D3E2EF;");
        identitas.getChildren().addAll(lblNama, lblSub);

        Region ruang = new Region();
        HBox.setHgrow(ruang, Priority.ALWAYS);

        Button btnLogout = buatTombol("Logout", "#52677A");
        btnLogout.setOnAction(event -> {
            primaryStage.setTitle("Pet Care Clinic | Login");
            primaryStage.setScene(sceneLogin);
            primaryStage.setResizable(false);
            primaryStage.setWidth(460);
            primaryStage.setHeight(460);
            primaryStage.centerOnScreen();
        });
        pasangEfekHover(btnLogout, "#52677A", "#3F5263");

        header.getChildren().addAll(identitas, ruang, btnLogout);
        return header;
    }
    
    // =========================================================
    // SIDEBAR NAVIGASI
    // Layout: VBox.
    // Controls: Button dan Label.
    // Event Handling: setOnAction().
    // =========================================================
    private VBox buatSidebar() {
        VBox sidebar = new VBox(10);
        sidebar.setPadding(new Insets(20, 12, 20, 12));
        sidebar.setPrefWidth(190);
        sidebar.setStyle("-fx-background-color: #E6EDF3;");

        Label lblMenu = new Label("MENU UTAMA");
        lblMenu.setStyle("-fx-font-size: 11px; -fx-font-weight: bold; -fx-text-fill: #718096; -fx-padding: 0 0 8 8;");

        Button btnBeranda = tombolMenu("Dashboard");
        Button btnTambah = tombolMenu("Tambah Hewan");
        Button btnPemilik = tombolMenu("Data Pemilik");
        Button btnTransaksi = tombolMenu("Transaksi");
        Button btnLog = tombolMenu("Log Aktivitas");
        Button btnSimpan = tombolMenu("Simpan Data");
        Button btnMuat = tombolMenu("Muat Data");

        // EVENT HANDLING: navigasi antarhalaman.
        btnBeranda.setOnAction(event ->
                tampilkanPanel(buatPanelBeranda()));

        btnTambah.setOnAction(event ->
                tampilkanPanel(buatPanelTambahHewan()));

        btnPemilik.setOnAction(event ->
                tampilkanPanel(buatPanelPemilik()));

        btnTransaksi.setOnAction(event ->
                tampilkanPanel(buatPanelTransaksi()));

        btnLog.setOnAction(event ->
                tampilkanPanel(buatPanelLog()));

        // EVENT HANDLING: menyimpan data klinik.
        btnSimpan.setOnAction(event -> {
            try {
                klinik.simpanDataKeFile();

                aturStatus("Data klinik berhasil disimpan.");
                tampilkanAlert(
                        Alert.AlertType.INFORMATION,
                        "Penyimpanan Berhasil",
                        "Data klinik berhasil disimpan ke klinik.dat."
                );

            } catch (Exception e) {
                aturStatus("Gagal menyimpan data klinik.");

                tampilkanAlert(
                        Alert.AlertType.ERROR,
                        "Kesalahan Penyimpanan",
                        "Data tidak dapat disimpan: " + e.getMessage()
                );
            }
        });

        // EVENT HANDLING: memuat kembali data klinik.
        btnMuat.setOnAction(event -> {
            try {
                boolean berhasil = klinik.muatDataDariFile();

                perbaruiRingkasan();

                if (txtCari != null && daftarHewanView != null) {
                    perbaruiDaftarHewan(txtCari.getText());
                }

                if (berhasil) {
                    aturStatus("Data klinik berhasil dimuat.");
                    tampilkanAlert(
                            Alert.AlertType.INFORMATION,
                            "Pemuatan Berhasil",
                            "Data klinik berhasil dimuat."
                    );
                } else {
                    aturStatus("Data klinik tidak dapat dimuat.");
                    tampilkanAlert(
                            Alert.AlertType.WARNING,
                            "Pemuatan Gagal",
                            "File data klinik tidak dapat dimuat."
                    );
                }

            } catch (Exception e) {
                tampilkanAlert(
                        Alert.AlertType.ERROR,
                        "Kesalahan Sistem",
                        "Terjadi kesalahan saat memuat data: " + e.getMessage()
                );
            }
        });

        sidebar.getChildren().addAll(
                lblMenu,
                btnBeranda,
                btnTambah,
                btnPemilik,
                btnTransaksi,
                btnLog,
                btnSimpan,
                btnMuat
        );

        return sidebar;
    }

    // =========================================================
    // FOOTER DASHBOARD
    // Menampilkan informasi status aplikasi.
    // =========================================================
    private HBox buatFooter() {
        HBox footer = new HBox();
        footer.setAlignment(Pos.CENTER_LEFT);
        footer.setPadding(new Insets(9, 18, 9, 18));
        footer.setStyle(
                "-fx-background-color: #E7EEF4;"
                + "-fx-border-color: #D5E0E8;"
                + "-fx-border-width: 1 0 0 0;"
        );

        lblStatusDashboard = new Label("Sistem siap digunakan.");
        lblStatusDashboard.setStyle(
                "-fx-font-size: 11px; -fx-text-fill: #52677A;"
        );

        footer.getChildren().add(lblStatusDashboard);

        return footer;
    }

    // =========================================================
    // PEMBUATAN TOMBOL MENU
    // =========================================================
    private Button tombolMenu(String teks) {
        Button tombol = buatTombol(teks, "#D5E1EB");

        tombol.setTextFill(
                javafx.scene.paint.Color.web(WARNA_BIRU)
        );

        tombol.setAlignment(Pos.CENTER_LEFT);
        tombol.setMaxWidth(Double.MAX_VALUE);

        String styleNormal =
                "-fx-background-color: #D5E1EB;"
                + "-fx-text-fill: " + WARNA_BIRU + ";"
                + "-fx-font-weight: bold;"
                + "-fx-padding: 12 14 12 14;"
                + "-fx-background-radius: 7;";

        String styleHover =
                "-fx-background-color: #C1D3E1;"
                + "-fx-text-fill: " + WARNA_BIRU + ";"
                + "-fx-font-weight: bold;"
                + "-fx-padding: 12 14 12 14;"
                + "-fx-background-radius: 7;";

        tombol.setStyle(styleNormal);

        tombol.setOnMouseEntered(event ->
                tombol.setStyle(styleHover));

        tombol.setOnMouseExited(event ->
                tombol.setStyle(styleNormal));

        return tombol;
    }

    // =========================================================
    // METHOD PEMBUAT TOMBOL
    // =========================================================
    private Button buatTombol(String teks, String warna) {
        Button tombol = new Button(teks);

        tombol.setStyle(
                "-fx-background-color: " + warna + ";"
                + "-fx-text-fill: white;"
                + "-fx-font-weight: bold;"
                + "-fx-padding: 10 18 10 18;"
                + "-fx-background-radius: 7;"
                + "-fx-cursor: hand;"
        );

        return tombol;
    }

    // =========================================================
    // MOUSE EVENT: EFEK HOVER TOMBOL
    // =========================================================
    private void pasangEfekHover(
            Button tombol,
            String warnaNormal,
            String warnaHover
    ) {
        String tambahan =
                "-fx-text-fill: white;"
                + "-fx-font-weight: bold;"
                + "-fx-padding: 10 18 10 18;"
                + "-fx-background-radius: 7;"
                + "-fx-cursor: hand;";

        tombol.setOnMouseEntered(event ->
                tombol.setStyle(
                        "-fx-background-color: " + warnaHover + "; "
                        + tambahan
                )
        );

        tombol.setOnMouseExited(event ->
                tombol.setStyle(
                        "-fx-background-color: " + warnaNormal + "; "
                        + tambahan
                )
        );
    }

    // =========================================================
    // MENGGANTI PANEL DASHBOARD
    // =========================================================
    private void tampilkanPanel(javafx.scene.Node panel) {
        dashboardRoot.setCenter(panel);
    }

    // =========================================================
    // PANEL DASHBOARD
    // Controls: Label, TextField, Button, ListView, TextArea.
    // Layout: VBox, HBox.
    // Event: ActionEvent, KeyEvent, MouseEvent.
    // =========================================================
    private VBox buatPanelBeranda() {
        VBox panel = new VBox(16);
        panel.setPadding(new Insets(24));

        Label judul = new Label("Dashboard Klinik");
        judul.setStyle(
                "-fx-font-size: 23px;"
                + "-fx-font-weight: bold;"
                + "-fx-text-fill: " + WARNA_BIRU + ";"
        );

        Label subjudul = new Label(
                "Ringkasan data hewan dan pemilik yang terdaftar."
        );

        subjudul.setStyle("-fx-text-fill: #718096;");

        lblJumlahHewan = new Label("0");
        lblJumlahPemilik = new Label("0");

        Label lblKapasitas = new Label("10");

        HBox ringkasan = new HBox(
                12,
                kartuRingkasan("HEWAN TERDAFTAR", lblJumlahHewan),
                kartuRingkasan("PEMILIK TERDAFTAR", lblJumlahPemilik),
                kartuRingkasan("KAPASITAS RUANGAN", lblKapasitas)
        );

        Label lblDaftar = new Label("Daftar Hewan");
        lblDaftar.setStyle(
                "-fx-font-size: 16px;"
                + "-fx-font-weight: bold;"
                + "-fx-text-fill: " + WARNA_BIRU + ";"
        );

        txtCari = new TextField();
        txtCari.setPromptText(
                "Cari berdasarkan nama, ID, atau jenis hewan..."
        );

        HBox.setHgrow(txtCari, Priority.ALWAYS);

        Button btnCari = buatTombol("Cari", WARNA_AKSI);
        Button btnReset = buatTombol("Reset", "#718096");

        HBox barCari = new HBox(
                9,
                txtCari,
                btnCari,
                btnReset
        );

        barCari.setAlignment(Pos.CENTER_LEFT);

        daftarHewanView = new ListView<>();
        daftarHewanView.setPrefHeight(370);

        daftarHewanView.setCellFactory(list ->
                new ListCell<Hewan>() {

            @Override
            protected void updateItem(Hewan hewan, boolean empty) {
                super.updateItem(hewan, empty);

                if (empty || hewan == null) {
                    setText(null);
                } else {
                    setText(
                            "ID " + hewan.getIdHewan()
                            + "   |   " + hewan.getNama()
                            + "   |   " + jenisHewan(hewan)
                            + "   |   " + hewan.getUmur() + " tahun"
                    );
                }
            }
        });

        areaDetailHewan = new TextArea();
        areaDetailHewan.setEditable(false);
        areaDetailHewan.setWrapText(true);

        areaDetailHewan.setPromptText(
                "Pilih hewan untuk melihat detail."
        );

        areaDetailHewan.setPrefRowCount(12);

        VBox kotakDaftar = new VBox(
                8,
                new Label("Data Hewan"),
                daftarHewanView
        );

        VBox kotakDetail = new VBox(
                8,
                new Label("Detail Hewan"),
                areaDetailHewan
        );

        HBox.setHgrow(kotakDaftar, Priority.ALWAYS);
        HBox.setHgrow(kotakDetail, Priority.ALWAYS);

        kotakDaftar.setPrefWidth(520);
        kotakDetail.setPrefWidth(360);

        HBox isi = new HBox(
                14,
                kotakDaftar,
                kotakDetail
        );

        VBox.setVgrow(isi, Priority.ALWAYS);

        // EVENT HANDLING: tombol pencarian.
        btnCari.setOnAction(event ->
                perbaruiDaftarHewan(txtCari.getText())
        );

        // EVENT HANDLING: tombol reset.
        btnReset.setOnAction(event -> {
            txtCari.clear();
            perbaruiDaftarHewan("");
            areaDetailHewan.clear();

            aturStatus("Daftar hewan ditampilkan kembali.");
        });

        // KEY EVENT: pencarian langsung saat pengguna mengetik.
        txtCari.setOnKeyReleased(event -> {

            if (event.getCode() == KeyCode.ESCAPE) {
                txtCari.clear();
            }

            perbaruiDaftarHewan(txtCari.getText());
        });

        // EVENT: menampilkan detail hewan yang dipilih.
        daftarHewanView.getSelectionModel()
                .selectedItemProperty()
                .addListener((observable, lama, pilihan) ->
                        tampilkanDetailHewan(pilihan)
                );

        // MOUSE EVENT: double-click pada data hewan.
        daftarHewanView.setOnMouseClicked(event -> {

            if (event.getClickCount() == 2) {
                Hewan pilihan = daftarHewanView
                        .getSelectionModel()
                        .getSelectedItem();

                if (pilihan != null) {
                    tampilkanDetailHewan(pilihan);

                    aturStatus(
                            "Data " + pilihan.getNama()
                            + " dipilih melalui double-click."
                    );
                }
            }
        });

        panel.getChildren().addAll(
                judul,
                subjudul,
                ringkasan,
                lblDaftar,
                barCari,
                isi
        );

        perbaruiDaftarHewan("");
        perbaruiRingkasan();

        return panel;
    }

    // =========================================================
    // KARTU RINGKASAN DASHBOARD
    // =========================================================
    private VBox kartuRingkasan(String judul, Label nilai) {
        VBox kartu = new VBox(7);
        kartu.setPadding(new Insets(15));
        kartu.setPrefWidth(210);

        kartu.setStyle(
                "-fx-background-color: white;"
                + "-fx-background-radius: 9;"
                + "-fx-border-color: #DCE5EC;"
                + "-fx-border-radius: 9;"
        );

        Label lblJudul = new Label(judul);
        lblJudul.setStyle(
                "-fx-font-size: 10px;"
                + "-fx-font-weight: bold;"
                + "-fx-text-fill: #718096;"
        );

        nilai.setStyle(
                "-fx-font-size: 25px;"
                + "-fx-font-weight: bold;"
                + "-fx-text-fill: " + WARNA_BIRU + ";"
        );

        kartu.getChildren().addAll(lblJudul, nilai);

        HBox.setHgrow(kartu, Priority.ALWAYS);

        return kartu;
    }

    // =========================================================
    // MEMPERBARUI RINGKASAN DATA
    // =========================================================
    private void perbaruiRingkasan() {

        if (lblJumlahHewan != null) {
            lblJumlahHewan.setText(
                    String.valueOf(klinik.getJumlahHewan())
            );
        }

        if (lblJumlahPemilik != null) {
            lblJumlahPemilik.setText(
                    String.valueOf(klinik.getJumlahPemilik())
            );
        }
    }
    
    // =========================================================
    // FORM INPUT HEWAN
    // Materi: GUI JavaFX, Form Input, Controls, Event Handling.
    // Validasi: kolom kosong, angka, umur, dan ID duplikat.
    // Error Handling: try-catch.
    // =========================================================
    private VBox buatPanelTambahHewan() {
        VBox panel = new VBox(16);
        panel.setPadding(new Insets(25));

        Label judul = new Label("Tambah Data Hewan");
        judul.setStyle(
                "-fx-font-size: 23px;"
                + "-fx-font-weight: bold;"
                + "-fx-text-fill: " + WARNA_BIRU + ";"
        );

        Label subjudul = new Label(
                "Masukkan identitas hewan yang akan didaftarkan ke klinik."
        );

        GridPane form = new GridPane();
        form.setHgap(14);
        form.setVgap(14);
        form.setPadding(new Insets(22));
        form.setStyle(
                "-fx-background-color: white;"
                + "-fx-background-radius: 9;"
                + "-fx-border-color: #DCE5EC;"
                + "-fx-border-radius: 9;"
        );

        TextField txtId = new TextField();
        txtId.setPromptText("Contoh: 104");

        TextField txtNama = new TextField();
        txtNama.setPromptText("Nama hewan");

        TextField txtUmur = new TextField();
        txtUmur.setPromptText("Umur dalam tahun");

        ComboBox<String> cmbJenis = new ComboBox<>(
                FXCollections.observableArrayList("Anjing", "Kucing")
        );
        cmbJenis.getSelectionModel().selectFirst();

        TextField txtDetail = new TextField();
        txtDetail.setPromptText("Contoh: Golden Retriever");

        Label lblDetail = new Label("Ras Anjing");

        Label lblPesan = new Label(
                "Lengkapi semua data yang diperlukan."
        );
        lblPesan.setWrapText(true);

        form.add(new Label("ID Hewan"), 0, 0);
        form.add(txtId, 1, 0);

        form.add(new Label("Nama Hewan"), 0, 1);
        form.add(txtNama, 1, 1);

        form.add(new Label("Umur"), 0, 2);
        form.add(txtUmur, 1, 2);

        form.add(new Label("Jenis Hewan"), 0, 3);
        form.add(cmbJenis, 1, 3);

        form.add(lblDetail, 0, 4);
        form.add(txtDetail, 1, 4);

        GridPane.setHgrow(txtId, Priority.ALWAYS);
        GridPane.setHgrow(txtNama, Priority.ALWAYS);
        GridPane.setHgrow(txtUmur, Priority.ALWAYS);
        GridPane.setHgrow(txtDetail, Priority.ALWAYS);
        GridPane.setHgrow(cmbJenis, Priority.ALWAYS);

        // EVENT HANDLING: mengubah label berdasarkan jenis hewan.
        cmbJenis.setOnAction(event -> {
            if ("Kucing".equals(cmbJenis.getValue())) {
                lblDetail.setText("Jenis Bulu");
                txtDetail.setPromptText("Contoh: Bulu Panjang");
            } else {
                lblDetail.setText("Ras Anjing");
                txtDetail.setPromptText("Contoh: Golden Retriever");
            }
        });

        Button btnSimpan = buatTombol("Simpan Data", WARNA_AKSI);
        Button btnBersihkan = buatTombol("Bersihkan", "#718096");

        HBox barTombol = new HBox(10, btnSimpan, btnBersihkan);

        // EVENT HANDLING: tombol simpan data hewan.
        btnSimpan.setOnAction(event -> {
            try {
                // VALIDASI INPUT: memeriksa kolom kosong.
                if (txtId.getText().trim().isEmpty()
                        || txtNama.getText().trim().isEmpty()
                        || txtUmur.getText().trim().isEmpty()
                        || txtDetail.getText().trim().isEmpty()) {

                    throw new IllegalArgumentException(
                            "Semua kolom harus diisi."
                    );
                }

                // VALIDASI INPUT: mengubah teks menjadi angka.
                int id = Integer.parseInt(txtId.getText().trim());
                int umur = Integer.parseInt(txtUmur.getText().trim());

                if (id <= 0) {
                    throw new IllegalArgumentException(
                            "ID harus lebih besar dari 0."
                    );
                }

                if (umur < 0) {
                    throw new IllegalArgumentException(
                            "Umur tidak boleh negatif."
                    );
                }

                if (cariHewanById(id) != null) {
                    throw new IllegalArgumentException(
                            "ID hewan sudah digunakan."
                    );
                }

                // Membuat objek berdasarkan jenis hewan.
                Hewan hewanBaru;

                if ("Kucing".equals(cmbJenis.getValue())) {
                    hewanBaru = new Kucing(
                            id,
                            txtNama.getText().trim(),
                            umur,
                            txtDetail.getText().trim()
                    );
                } else {
                    hewanBaru = new Anjing(
                            id,
                            txtNama.getText().trim(),
                            umur,
                            txtDetail.getText().trim()
                    );
                }

                klinik.tambahHewan(hewanBaru);
                klinik.simpanDataKeFile();

                perbaruiRingkasan();
                perbaruiDaftarHewan("");

                lblPesan.setText(
                        "Data " + hewanBaru.getNama()
                        + " berhasil ditambahkan."
                );

                lblPesan.setStyle(
                        "-fx-text-fill: #16803C; -fx-font-weight: bold;"
                );

                aturStatus("Data hewan baru berhasil ditambahkan.");

                tampilkanAlert(
                        Alert.AlertType.INFORMATION,
                        "Data Berhasil Disimpan",
                        "Data " + hewanBaru.getNama()
                        + " berhasil ditambahkan ke klinik."
                );

                // Membersihkan form setelah berhasil.
                txtId.clear();
                txtNama.clear();
                txtUmur.clear();
                txtDetail.clear();

            } catch (NumberFormatException e) {
                lblPesan.setText("ID dan umur harus berupa angka.");
                lblPesan.setStyle("-fx-text-fill: #B42318;");

                tampilkanAlert(
                        Alert.AlertType.WARNING,
                        "Input Tidak Valid",
                        "ID dan umur harus diisi menggunakan angka yang valid."
                );

            } catch (IllegalArgumentException e) {
                lblPesan.setText(e.getMessage());
                lblPesan.setStyle("-fx-text-fill: #B42318;");

                tampilkanAlert(
                        Alert.AlertType.WARNING,
                        "Validasi Gagal",
                        e.getMessage()
                );

            } catch (Exception e) {
                lblPesan.setText(
                        "Terjadi kesalahan saat menyimpan data."
                );
                lblPesan.setStyle("-fx-text-fill: #B42318;");

                tampilkanAlert(
                        Alert.AlertType.ERROR,
                        "Kesalahan Sistem",
                        "Data hewan tidak dapat disimpan: "
                        + e.getMessage()
                );
            }
        });

        // EVENT HANDLING: membersihkan seluruh kolom form.
        btnBersihkan.setOnAction(event -> {
            txtId.clear();
            txtNama.clear();
            txtUmur.clear();
            txtDetail.clear();

            lblPesan.setText("Form telah dibersihkan.");
            lblPesan.setStyle("-fx-text-fill: #52677A;");
        });

        panel.getChildren().addAll(
                judul,
                subjudul,
                form,
                barTombol,
                lblPesan
        );

        return panel;
    }

    // =========================================================
    // MENCARI HEWAN BERDASARKAN ID
    // Digunakan untuk validasi ID duplikat.
    // =========================================================
    private Hewan cariHewanById(int id) {
        for (Hewan hewan : klinik.getDaftarHewan()) {
            if (hewan.getIdHewan() == id) {
                return hewan;
            }
        }

        return null;
    }

    // =========================================================
    // FORM INPUT PEMILIK
    // Materi: Form Input, Controls, Validasi, Error Handling.
    // =========================================================
    private VBox buatPanelPemilik() {
        VBox panel = new VBox(15);
        panel.setPadding(new Insets(25));

        Label judul = new Label("Data Pemilik Hewan");
        judul.setStyle(
                "-fx-font-size: 23px;"
                + "-fx-font-weight: bold;"
                + "-fx-text-fill: " + WARNA_BIRU + ";"
        );

        GridPane form = new GridPane();
        form.setHgap(14);
        form.setVgap(14);
        form.setPadding(new Insets(20));

        form.setStyle(
                "-fx-background-color: white;"
                + "-fx-background-radius: 9;"
                + "-fx-border-color: #DCE5EC;"
                + "-fx-border-radius: 9;"
        );

        TextField txtId = new TextField();
        txtId.setPromptText("Contoh: 203");

        TextField txtNama = new TextField();
        txtNama.setPromptText("Nama pemilik");

        TextField txtTelepon = new TextField();
        txtTelepon.setPromptText("Nomor telepon");

        form.add(new Label("ID Pemilik"), 0, 0);
        form.add(txtId, 1, 0);

        form.add(new Label("Nama Pemilik"), 0, 1);
        form.add(txtNama, 1, 1);

        form.add(new Label("Nomor Telepon"), 0, 2);
        form.add(txtTelepon, 1, 2);

        GridPane.setHgrow(txtId, Priority.ALWAYS);
        GridPane.setHgrow(txtNama, Priority.ALWAYS);
        GridPane.setHgrow(txtTelepon, Priority.ALWAYS);

        Button btnSimpan = buatTombol("Simpan Pemilik", WARNA_AKSI);
        Button btnBersihkan = buatTombol("Bersihkan", "#718096");

        Label lblPesan = new Label(
                "Masukkan data pemilik hewan."
        );

        TextArea areaDaftar = new TextArea();
        areaDaftar.setEditable(false);
        areaDaftar.setWrapText(true);
        areaDaftar.setPrefRowCount(10);

        // EVENT HANDLING: menyimpan data pemilik.
        btnSimpan.setOnAction(event -> {
            try {
                // VALIDASI INPUT: kolom tidak boleh kosong.
                if (txtId.getText().trim().isEmpty()
                        || txtNama.getText().trim().isEmpty()
                        || txtTelepon.getText().trim().isEmpty()) {

                    throw new IllegalArgumentException(
                            "Semua kolom pemilik wajib diisi."
                    );
                }

                int id = Integer.parseInt(txtId.getText().trim());

                if (id <= 0) {
                    throw new IllegalArgumentException(
                            "ID pemilik harus lebih besar dari 0."
                    );
                }

                String nama = txtNama.getText().trim();
                String telepon = txtTelepon.getText().trim();

                if (!telepon.matches("[0-9]{10,15}")) {
                    throw new IllegalArgumentException(
                            "Nomor telepon harus terdiri dari 10 sampai 15 angka."
                    );
                }

                // Memeriksa ID pemilik yang sudah digunakan.
                for (Pemilik pemilik : klinik.getDaftarPemilik()) {
                    if (pemilik.getIdPemilik() == id) {
                        throw new IllegalArgumentException(
                                "ID pemilik sudah digunakan."
                        );
                    }
                }

                Pemilik pemilikBaru = new Pemilik(
                        id,
                        nama,
                        telepon
                );

                klinik.tambahPemilik(pemilikBaru);
                klinik.simpanDataKeFile();

                perbaruiRingkasan();

                lblPesan.setText(
                        "Data pemilik berhasil ditambahkan."
                );
                lblPesan.setStyle("-fx-text-fill: #16803C;");

                areaDaftar.setText(
                        tampilkanDaftarPemilik()
                );

                tampilkanAlert(
                        Alert.AlertType.INFORMATION,
                        "Berhasil",
                        "Data pemilik " + nama + " berhasil disimpan."
                );

                txtId.clear();
                txtNama.clear();
                txtTelepon.clear();

            } catch (NumberFormatException e) {
                lblPesan.setText("ID pemilik harus berupa angka.");

                tampilkanAlert(
                        Alert.AlertType.WARNING,
                        "Input Tidak Valid",
                        "ID pemilik harus diisi dengan angka."
                );

            } catch (IllegalArgumentException e) {
                lblPesan.setText(e.getMessage());

                tampilkanAlert(
                        Alert.AlertType.WARNING,
                        "Validasi Gagal",
                        e.getMessage()
                );

            } catch (Exception e) {
                lblPesan.setText("Terjadi kesalahan saat menyimpan pemilik.");

                tampilkanAlert(
                        Alert.AlertType.ERROR,
                        "Kesalahan Sistem",
                        e.getMessage()
                );
            }
        });

        btnBersihkan.setOnAction(event -> {
            txtId.clear();
            txtNama.clear();
            txtTelepon.clear();
            lblPesan.setText("Form telah dibersihkan.");
        });

        areaDaftar.setText(tampilkanDaftarPemilik());

        panel.getChildren().addAll(
                judul,
                form,
                new HBox(10, btnSimpan, btnBersihkan),
                lblPesan,
                new Label("Daftar Pemilik"),
                areaDaftar
        );

        return panel;
    }

    // =========================================================
    // MENAMPILKAN DAFTAR PEMILIK
    // =========================================================
    private String tampilkanDaftarPemilik() {
        StringBuilder hasil = new StringBuilder();

        List<Pemilik> daftar = klinik.getDaftarPemilik();

        if (daftar.isEmpty()) {
            return "Belum ada data pemilik.";
        }

        for (Pemilik pemilik : daftar) {
            hasil.append("ID Pemilik    : ")
                    .append(pemilik.getIdPemilik())
                    .append("\n");

            hasil.append("Nama Pemilik  : ")
                    .append(pemilik.getNama())
                    .append("\n");

            hasil.append("Nomor Telepon : ")
                    .append(pemilik.getNomorTelepon())
                    .append("\n");

            hasil.append("----------------------------------\n");
        }

        return hasil.toString();
    }
    
    // =========================================================
    // PANEL TRANSAKSI PERAWATAN
    // Materi: GUI JavaFX, Controls, Event Handling.
    // Alert/Dialog: konfirmasi transaksi.
    // Error Handling: try-catch.
    // =========================================================
    private VBox buatPanelTransaksi() {
        VBox panel = new VBox(16);
        panel.setPadding(new Insets(25));

        Label judul = new Label("Transaksi Perawatan");
        judul.setStyle(
                "-fx-font-size: 23px;"
                + "-fx-font-weight: bold;"
                + "-fx-text-fill: " + WARNA_BIRU + ";"
        );

        Label subjudul = new Label(
                "Pilih pemilik dan hewan untuk melakukan transaksi perawatan."
        );

        GridPane form = new GridPane();
        form.setHgap(14);
        form.setVgap(14);
        form.setPadding(new Insets(20));

        form.setStyle(
                "-fx-background-color: white;"
                + "-fx-background-radius: 9;"
                + "-fx-border-color: #DCE5EC;"
                + "-fx-border-radius: 9;"
        );

        ComboBox<Pemilik> cmbPemilik = new ComboBox<>();
        cmbPemilik.getItems().setAll(klinik.getDaftarPemilik());
        cmbPemilik.setPromptText("Pilih pemilik");
        cmbPemilik.setMaxWidth(Double.MAX_VALUE);

        cmbPemilik.setConverter(new StringConverter<Pemilik>() {
            @Override
            public String toString(Pemilik pemilik) {
                if (pemilik == null) {
                    return "";
                }

                return pemilik.getNama()
                        + " (ID: " + pemilik.getIdPemilik() + ")";
            }

            @Override
            public Pemilik fromString(String teks) {
                return null;
            }
        });

        ComboBox<Hewan> cmbHewan = new ComboBox<>();
        cmbHewan.getItems().setAll(klinik.getDaftarHewan());
        cmbHewan.setPromptText("Pilih hewan");
        cmbHewan.setMaxWidth(Double.MAX_VALUE);

        cmbHewan.setConverter(new StringConverter<Hewan>() {
            @Override
            public String toString(Hewan hewan) {
                if (hewan == null) {
                    return "";
                }

                return hewan.getNama()
                        + " - " + jenisHewan(hewan)
                        + " (ID: " + hewan.getIdHewan() + ")";
            }

            @Override
            public Hewan fromString(String teks) {
                return null;
            }
        });

        form.add(new Label("Pemilik"), 0, 0);
        form.add(cmbPemilik, 1, 0);

        form.add(new Label("Hewan"), 0, 1);
        form.add(cmbHewan, 1, 1);

        GridPane.setHgrow(cmbPemilik, Priority.ALWAYS);
        GridPane.setHgrow(cmbHewan, Priority.ALWAYS);

        Button btnProses = buatTombol("Proses Perawatan", WARNA_AKSI);
        Button btnReset = buatTombol("Reset", "#718096");

        Label lblHasil = new Label(
                "Pilih pemilik dan hewan terlebih dahulu."
        );

        TextArea areaHasil = new TextArea();
        areaHasil.setEditable(false);
        areaHasil.setWrapText(true);
        areaHasil.setPrefRowCount(10);
        areaHasil.setPromptText("Hasil transaksi akan ditampilkan di sini.");

        // EVENT HANDLING: memproses transaksi perawatan.
        btnProses.setOnAction(event -> {
            Pemilik pemilik = cmbPemilik.getValue();
            Hewan hewan = cmbHewan.getValue();

            // VALIDASI INPUT: pilihan pemilik dan hewan wajib diisi.
            if (pemilik == null || hewan == null) {
                lblHasil.setText(
                        "Pilih pemilik dan hewan terlebih dahulu."
                );

                lblHasil.setStyle("-fx-text-fill: #B42318;");

                tampilkanAlert(
                        Alert.AlertType.WARNING,
                        "Data Belum Lengkap",
                        "Pilih pemilik dan hewan sebelum memproses transaksi."
                );

                return;
            }

            // ALERT/DIALOG: meminta konfirmasi pengguna.
            Alert konfirmasi = new Alert(Alert.AlertType.CONFIRMATION);

            konfirmasi.setTitle("Konfirmasi Perawatan");
            konfirmasi.setHeaderText("Proses transaksi perawatan?");
            konfirmasi.setContentText(
                    "Pemilik: " + pemilik.getNama()
                    + "\nHewan: " + hewan.getNama()
            );

            ButtonType hasilKonfirmasi = konfirmasi.showAndWait()
                    .orElse(ButtonType.CANCEL);

            if (hasilKonfirmasi != ButtonType.OK) {
                aturStatus("Transaksi dibatalkan pengguna.");
                return;
            }

            // ERROR HANDLING: menangani kesalahan transaksi.
            try {
                transaksi.prosesPerawatan(pemilik, hewan);

                if (hewan instanceof BisaDirawat bisaDirawat) {
                    bisaDirawat.rawat();
                }

                klinik.simpanDataKeFile();

                areaHasil.setText(
                        "TRANSAKSI BERHASIL\n"
                        + "================================\n"
                        + "Pemilik : " + pemilik.getNama() + "\n"
                        + "Hewan   : " + hewan.getNama() + "\n"
                        + "Jenis   : " + jenisHewan(hewan) + "\n"
                        + "Umur    : " + hewan.getUmur() + " tahun\n"
                        + "Status  : Perawatan berhasil dicatat.\n"
                        + "Riwayat tersimpan di log_transaksi.txt"
                );

                lblHasil.setText("Transaksi berhasil diproses.");
                lblHasil.setStyle(
                        "-fx-text-fill: #16803C; -fx-font-weight: bold;"
                );

                aturStatus(
                        "Transaksi perawatan untuk "
                        + hewan.getNama() + " berhasil."
                );

                tampilkanAlert(
                        Alert.AlertType.INFORMATION,
                        "Transaksi Berhasil",
                        "Perawatan untuk " + hewan.getNama()
                        + " berhasil dicatat."
                );

            } catch (Exception e) {
                lblHasil.setText("Transaksi gagal diproses.");
                lblHasil.setStyle("-fx-text-fill: #B42318;");

                tampilkanAlert(
                        Alert.AlertType.ERROR,
                        "Transaksi Gagal",
                        "Terjadi kesalahan: " + e.getMessage()
                );
            }
        });

        // EVENT HANDLING: mengosongkan pilihan transaksi.
        btnReset.setOnAction(event -> {
            cmbPemilik.getSelectionModel().clearSelection();
            cmbHewan.getSelectionModel().clearSelection();

            areaHasil.clear();
            lblHasil.setText("Form transaksi telah direset.");
            lblHasil.setStyle("-fx-text-fill: #52677A;");
        });

        panel.getChildren().addAll(
                judul,
                subjudul,
                form,
                new HBox(10, btnProses, btnReset),
                lblHasil,
                new Label("Hasil Transaksi"),
                areaHasil
        );

        return panel;
    }

    // =========================================================
    // PANEL LOG AKTIVITAS
    // Materi: GUI JavaFX, Controls, Event Handling,
    // Error Handling.
    // =========================================================
    private VBox buatPanelLog() {
        VBox panel = new VBox(15);
        panel.setPadding(new Insets(25));

        Label judul = new Label("Log Aktivitas");
        judul.setStyle(
                "-fx-font-size: 23px;"
                + "-fx-font-weight: bold;"
                + "-fx-text-fill: " + WARNA_BIRU + ";"
        );

        Label keterangan = new Label(
                "Menampilkan riwayat transaksi perawatan klinik."
        );

        TextArea areaLog = new TextArea();
        areaLog.setEditable(false);
        areaLog.setWrapText(true);
        areaLog.setPrefRowCount(20);

        Button btnMuat = buatTombol("Muat Log", WARNA_AKSI);
        Button btnBersihkan = buatTombol("Bersihkan Tampilan", "#718096");

        // EVENT HANDLING: membaca file log.
        btnMuat.setOnAction(event -> {
            try {
                Path lokasiLog = Path.of("log_transaksi.txt");

                if (Files.exists(lokasiLog)) {
                    List<String> baris = Files.readAllLines(lokasiLog);

                    if (baris.isEmpty()) {
                        areaLog.setText("Belum terdapat aktivitas transaksi.");
                    } else {
                        areaLog.setText(String.join("\n", baris));
                    }

                    aturStatus("Log aktivitas berhasil dimuat.");

                } else {
                    areaLog.setText("File log_transaksi.txt belum tersedia.");
                    aturStatus("File log belum ditemukan.");
                }

            } catch (IOException e) {
                tampilkanAlert(
                        Alert.AlertType.ERROR,
                        "Gagal Membaca Log",
                        "Terjadi kesalahan saat membaca file: "
                        + e.getMessage()
                );
            }
        });

        // EVENT HANDLING: membersihkan tampilan log.
        btnBersihkan.setOnAction(event -> {
            areaLog.clear();
            aturStatus("Tampilan log dibersihkan.");
        });

        panel.getChildren().addAll(
                judul,
                keterangan,
                new HBox(10, btnMuat, btnBersihkan),
                areaLog
        );

        return panel;
    }

    // =========================================================
    // MEMPERBARUI DAFTAR HEWAN
    // =========================================================
    private void perbaruiDaftarHewan(String kataKunci) {
        if (daftarHewanView == null) {
            return;
        }

        daftarHewanView.getItems().clear();

        String kata = kataKunci == null
                ? ""
                : kataKunci.trim().toLowerCase();

        for (Hewan hewan : klinik.getDaftarHewan()) {
            String nama = hewan.getNama().toLowerCase();
            String id = String.valueOf(hewan.getIdHewan());
            String jenis = jenisHewan(hewan).toLowerCase();

            if (nama.contains(kata)
                    || id.contains(kata)
                    || jenis.contains(kata)) {

                daftarHewanView.getItems().add(hewan);
            }
        }
    }

    // =========================================================
    // MENAMPILKAN DETAIL HEWAN
    // =========================================================
    private void tampilkanDetailHewan(Hewan hewan) {
        if (areaDetailHewan == null || hewan == null) {
            return;
        }

        StringBuilder detail = new StringBuilder();

        detail.append("INFORMASI HEWAN\n");
        detail.append("==============================\n");
        detail.append("ID Hewan : ")
                .append(hewan.getIdHewan())
                .append("\n");

        detail.append("Nama     : ")
                .append(hewan.getNama())
                .append("\n");

        detail.append("Umur     : ")
                .append(hewan.getUmur())
                .append(" tahun\n");

        detail.append("Jenis    : ")
                .append(jenisHewan(hewan))
                .append("\n");

        if (hewan instanceof Kucing kucing) {
            detail.append("Jenis Bulu : ")
                    .append(kucing.getJenisBulu())
                    .append("\n");

        } else if (hewan instanceof Anjing anjing) {
            detail.append("Ras        : ")
                    .append(anjing.getRas())
                    .append("\n");
        }

        areaDetailHewan.setText(detail.toString());
    }

    // =========================================================
    // MENENTUKAN JENIS HEWAN
    // =========================================================
    private String jenisHewan(Hewan hewan) {
        if (hewan instanceof Kucing) {
            return "Kucing";
        }

        if (hewan instanceof Anjing) {
            return "Anjing";
        }

        return "Hewan";
    }

    // =========================================================
    // ALERT/DIALOG
    // Helper untuk menampilkan pesan kepada pengguna.
    // =========================================================
    private void tampilkanAlert(
            Alert.AlertType jenis,
            String judul,
            String pesan
    ) {
        Alert alert = new Alert(jenis);

        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);

        alert.showAndWait();
    }

    // =========================================================
    // MEMPERBARUI STATUS APLIKASI
    // =========================================================
    private void aturStatus(String pesan) {
        if (lblStatusDashboard != null) {
            lblStatusDashboard.setText(pesan);
        }
    }

    // =========================================================
    // STOP APPLICATION
    // Menyimpan data ketika aplikasi ditutup.
    // =========================================================
    @Override
    public void stop() {
        if (klinik != null) {
            try {
                klinik.simpanDataKeFile();
            } catch (Exception e) {
                System.err.println(
                        "Gagal menyimpan data saat aplikasi ditutup: "
                        + e.getMessage()
                );
            }
        }
    }

    // =========================================================
    // MAIN METHOD
    // Titik awal menjalankan aplikasi JavaFX.
    // =========================================================
    public static void main(String[] args) {
        launch(args);
    }
}