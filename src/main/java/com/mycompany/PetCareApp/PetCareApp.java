
package com.mycompany.PetCareApp;

// =========================================================
// IMPORT JAVA FX
// =========================================================
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.util.StringConverter;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

// =========================================================
// CLASS UTAMA JAVA FX
// INHERITANCE: PetCareApp mewarisi class Application
// =========================================================
public class PetCareApp extends Application {

    // Warna tampilan aplikasi
    private static final String WARNA_BIRU = "#17324D";
    private static final String WARNA_BIRU_MUDA = "#EAF2F8";
    private static final String WARNA_AKSI = "#247BA0";

    // Objek model dan logika aplikasi
    private KlinikHewan klinik;
    private final TransaksiPerawatan transaksi = new TransaksiPerawatan();

    // =====================================================
    // STAGE DAN SCENE
    // =====================================================
    private Stage primaryStage;
    private Scene sceneLogin;
    private Scene sceneDashboard;

    // Komponen dashboard
    private BorderPane dashboardRoot;
    private Label lblStatusDashboard;
    private Label lblJumlahHewan;
    private Label lblJumlahPemilik;
    private ListView<Hewan> daftarHewanView;
    private TextArea areaDetailHewan;
    private TextField txtCari;

    // =====================================================
    // STAGE
    // Materi: JavaFX dan Stage
    // =====================================================
    @Override
    public void start(Stage primaryStage) {

        this.primaryStage = primaryStage;

        // Membuat objek klinik
        klinik = new KlinikHewan("Pet Care Clinic");

        // Memuat data dari file
        boolean dataDimuat = klinik.muatDataDariFile();

        // Jika belum ada data, masukkan data awal
        if (!dataDimuat) {
            isiDataAwal();
        }

        // Membuat dua Scene berbeda
        sceneLogin = buatSceneLogin();
        sceneDashboard = buatSceneDashboard();

        // Mengatur properti Stage
        primaryStage.setTitle("Pet Care Clinic | Login");
        primaryStage.setScene(sceneLogin);
        primaryStage.setMinWidth(420);
        primaryStage.setMinHeight(430);
        primaryStage.setResizable(false);
        primaryStage.centerOnScreen();

        // ActionEvent: menyimpan data ketika aplikasi ditutup
        primaryStage.setOnCloseRequest(event ->
                klinik.simpanDataKeFile()
        );

        primaryStage.show();
    }

    // =====================================================
    // DATA AWAL
    // Materi: Integrasi GUI dengan class model OOP
    // =====================================================
    private void isiDataAwal() {

        klinik.tambahHewan(
                new Anjing(101, "Bruno", 3, "Golden Retriever")
        );

        klinik.tambahHewan(
                new Kucing(102, "Mochi", 2, "Bulu Panjang")
        );

        klinik.tambahHewan(
                new Anjing(103, "Max", 4, "Beagle")
        );

        klinik.tambahPemilik(
                new Pemilik(201, "Aulia", "081234567890")
        );

        klinik.tambahPemilik(
                new Pemilik(202, "Rani", "082345678901")
        );
    }

    // =====================================================
    // SCENE 1: HALAMAN LOGIN
    //
    // Layout:
    // VBox, GridPane, HBox
    //
    // Controls:
    // Label, TextField, PasswordField, Button
    //
    // Event:
    // ActionEvent dan KeyEvent
    // =====================================================
    private Scene buatSceneLogin() {

        // VBox: menyusun komponen secara vertikal
        VBox root = new VBox(18);

        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(32));
        root.setStyle("-fx-background-color: #F3F7FA;");

        Label lblLogo = new Label("PET CARE");

        lblLogo.setStyle(
                "-fx-font-size: 29px;"
                + "-fx-font-weight: bold;"
                + "-fx-text-fill: " + WARNA_BIRU + ";"
        );

        Label lblJudul = new Label(
                "CLINIC MANAGEMENT SYSTEM"
        );

        lblJudul.setStyle(
                "-fx-font-size: 13px;"
                + "-fx-text-fill: #60758A;"
                + "-fx-font-weight: bold;"
        );

        // GridPane: menyusun form login dalam baris dan kolom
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

        // Menambahkan komponen ke GridPane
        formLogin.add(lblUsername, 0, 0);
        formLogin.add(txtUsername, 1, 0);

        formLogin.add(lblPassword, 0, 1);
        formLogin.add(txtPassword, 1, 1);

        Label lblPesan = new Label(
                "Silakan login untuk mengelola data klinik."
        );

        lblPesan.setStyle("-fx-text-fill: #60758A;");
        lblPesan.setWrapText(true);

        Button btnLogin = buatTombol(
                "Masuk", WARNA_AKSI
        );

        btnLogin.setMaxWidth(Double.MAX_VALUE);

        // Logika login
        Runnable aksiLogin = () -> {

            String username = txtUsername.getText().trim();
            String password = txtPassword.getText();

            if (username.equals("admin")
                    && password.equals("12345")) {

                lblPesan.setText(
                        "Login berhasil. Membuka dashboard..."
                );

                // Berpindah Scene dalam Stage yang sama
                primaryStage.setTitle(
                        "Pet Care Clinic | Dashboard"
                );

                primaryStage.setScene(sceneDashboard);

                primaryStage.setResizable(true);
                primaryStage.setMinWidth(900);
                primaryStage.setMinHeight(620);

                primaryStage.setWidth(1120);
                primaryStage.setHeight(720);

                primaryStage.centerOnScreen();

                perbaruiRingkasan();

            } else {

                lblPesan.setText(
                        "Login gagal. Periksa username dan password."
                );

                lblPesan.setStyle(
                        "-fx-text-fill: #B42318;"
                        + "-fx-font-weight: bold;"
                );
            }
        };

        // ActionEvent: login melalui klik tombol
        btnLogin.setOnAction(event ->
                aksiLogin.run()
        );

        // ActionEvent: login dengan menekan Enter
        txtPassword.setOnAction(event ->
                aksiLogin.run()
        );

        // KeyEvent: mendeteksi tombol Enter
        txtPassword.setOnKeyPressed(event -> {

            if (event.getCode() == KeyCode.ENTER) {
                aksiLogin.run();
            }
        });

        // MouseEvent: efek hover tombol login
        pasangEfekHover(
                btnLogin, WARNA_AKSI, "#185D7A"
        );

        // HBox: menyusun tombol secara horizontal
        HBox barisTombol = new HBox(btnLogin);
        barisTombol.setAlignment(Pos.CENTER);

        Label lblAkunDemo = new Label(
                "Akun demo: admin  |  Password: 12345"
        );

        lblAkunDemo.setStyle(
                "-fx-font-size: 11px;"
                + "-fx-text-fill: #8293A3;"
        );

        root.getChildren().addAll(
                lblLogo,
                lblJudul,
                formLogin,
                barisTombol,
                lblPesan,
                lblAkunDemo
        );

        return new Scene(root, 460, 460);
    }

    // =====================================================
    // SCENE 2: DASHBOARD
    //
    // Layout utama: BorderPane
    // Layout tambahan: VBox, HBox, GridPane
    // =====================================================
    private Scene buatSceneDashboard() {

        dashboardRoot = new BorderPane();

        dashboardRoot.setStyle(
                "-fx-background-color: #F4F7FA;"
        );

        // BorderPane memiliki bagian Top, Left, Center, Bottom
        dashboardRoot.setTop(buatHeader());
        dashboardRoot.setLeft(buatSidebar());
        dashboardRoot.setCenter(buatPanelBeranda());
        dashboardRoot.setBottom(buatFooter());

        return new Scene(dashboardRoot, 1120, 720);
    }

    // =====================================================
    // HEADER DASHBOARD
    // Layout: HBox dan VBox
    // Event: ActionEvent pada tombol Logout
    // =====================================================
    private HBox buatHeader() {

        HBox header = new HBox(15);

        header.setAlignment(Pos.CENTER_LEFT);

        header.setPadding(
                new Insets(16, 22, 16, 22)
        );

        header.setStyle(
                "-fx-background-color: " + WARNA_BIRU + ";"
        );

        VBox identitas = new VBox(3);

        Label lblNama = new Label("PET CARE CLINIC");

        lblNama.setStyle(
                "-fx-font-size: 18px;"
                + "-fx-font-weight: bold;"
                + "-fx-text-fill: white;"
        );

        Label lblSub = new Label(
                "Pet Care Management System"
        );

        lblSub.setStyle(
                "-fx-font-size: 11px;"
                + "-fx-text-fill: #D3E2EF;"
        );

        identitas.getChildren().addAll(
                lblNama, lblSub
        );

        Region ruang = new Region();

        HBox.setHgrow(ruang, Priority.ALWAYS);

        Button btnLogout = buatTombol(
                "Logout", "#52677A"
        );

        // ActionEvent: kembali ke halaman login
        btnLogout.setOnAction(event -> {

            primaryStage.setTitle(
                    "Pet Care Clinic | Login"
            );

            primaryStage.setScene(sceneLogin);
            primaryStage.setResizable(false);

            primaryStage.setWidth(460);
            primaryStage.setHeight(460);

            primaryStage.centerOnScreen();
        });

        pasangEfekHover(
                btnLogout, "#52677A", "#3F5263"
        );

        header.getChildren().addAll(
                identitas, ruang, btnLogout
        );

        return header;
    }

    // =====================================================
    // SIDEBAR DASHBOARD
    // Layout: VBox
    // Event: ActionEvent pada setiap tombol menu
    // =====================================================
    private VBox buatSidebar() {

        VBox sidebar = new VBox(10);

        sidebar.setPadding(
                new Insets(20, 12, 20, 12)
        );

        sidebar.setPrefWidth(190);

        sidebar.setStyle(
                "-fx-background-color: #E6EDF3;"
        );

        Label lblMenu = new Label("MENU UTAMA");

        lblMenu.setStyle(
                "-fx-font-size: 11px;"
                + "-fx-font-weight: bold;"
                + "-fx-text-fill: #718096;"
                + "-fx-padding: 0 0 8 8;"
        );

        Button btnBeranda = tombolMenu("Dashboard");
        Button btnTambah = tombolMenu("Tambah Hewan");
        Button btnPemilik = tombolMenu("Data Pemilik");
        Button btnTransaksi = tombolMenu("Transaksi");
        Button btnLog = tombolMenu("Log Aktivitas");
        Button btnSimpan = tombolMenu("Simpan Data");
        Button btnMuat = tombolMenu("Muat Data");

        // ActionEvent: berpindah panel dashboard
        btnBeranda.setOnAction(event ->
                tampilkanPanel(buatPanelBeranda())
        );

        btnTambah.setOnAction(event ->
                tampilkanPanel(buatPanelTambahHewan())
        );

        btnPemilik.setOnAction(event ->
                tampilkanPanel(buatPanelPemilik())
        );

        btnTransaksi.setOnAction(event ->
                tampilkanPanel(buatPanelTransaksi())
        );

        btnLog.setOnAction(event ->
                tampilkanPanel(buatPanelLog())
        );

        // ActionEvent: menyimpan data klinik
        btnSimpan.setOnAction(event -> {

            klinik.simpanDataKeFile();

            aturStatus(
                    "Data klinik berhasil disimpan ke klinik.dat."
            );
        });

        // ActionEvent: memuat data klinik
        btnMuat.setOnAction(event -> {

            boolean berhasil = klinik.muatDataDariFile();

            perbaruiRingkasan();

            if (txtCari != null && daftarHewanView != null) {
                perbaruiDaftarHewan(txtCari.getText());
            }

            aturStatus(
                    berhasil
                    ? "Data klinik berhasil dimuat."
                    : "Data klinik tidak dapat dimuat."
            );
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

    // =====================================================
    // FOOTER DASHBOARD
    // Layout: HBox
    // =====================================================
    private HBox buatFooter() {

        HBox footer = new HBox();

        footer.setAlignment(Pos.CENTER_LEFT);

        footer.setPadding(
                new Insets(9, 18, 9, 18)
        );

        footer.setStyle(
                "-fx-background-color: #E7EEF4;"
                + "-fx-border-color: #D5E0E8;"
                + "-fx-border-width: 1 0 0 0;"
        );

        lblStatusDashboard = new Label(
                "Sistem siap digunakan."
        );

        lblStatusDashboard.setStyle(
                "-fx-font-size: 11px;"
                + "-fx-text-fill: #52677A;"
        );

        footer.getChildren().add(lblStatusDashboard);

        return footer;
    }

    // =====================================================
    // MEMBUAT TOMBOL MENU
    // Event: MouseEvent
    // =====================================================
    private Button tombolMenu(String teks) {

        Button tombol = buatTombol(
                teks, "#D5E1EB"
        );

        tombol.setTextFill(
                Color.web(WARNA_BIRU)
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

        // MouseEvent: kursor masuk ke tombol
        tombol.setOnMouseEntered(event ->
                tombol.setStyle(styleHover)
        );

        // MouseEvent: kursor keluar dari tombol
        tombol.setOnMouseExited(event ->
                tombol.setStyle(styleNormal)
        );

        return tombol;
    }

    // =====================================================
    // METHOD PEMBUAT TOMBOL
    // =====================================================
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

    // =====================================================
    // MOUSE EVENT: EFEK HOVER
    // =====================================================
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
                        "-fx-background-color: "
                        + warnaHover + "; " + tambahan
                )
        );

        tombol.setOnMouseExited(event ->
                tombol.setStyle(
                        "-fx-background-color: "
                        + warnaNormal + "; " + tambahan
                )
        );
    }

    // =====================================================
    // MENGGANTI PANEL DASHBOARD
    // =====================================================
    private void tampilkanPanel(Node panel) {

        dashboardRoot.setCenter(panel);
    }

    // =====================================================
    // PANEL BERANDA / DAFTAR HEWAN
    //
    // Layout: VBox dan HBox
    // Controls: Label, TextField, Button, ListView, TextArea
    // Event: ActionEvent, MouseEvent, KeyEvent
    // =====================================================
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

        subjudul.setStyle(
                "-fx-text-fill: #718096;"
        );

        lblJumlahHewan = new Label("0");
        lblJumlahPemilik = new Label("0");

        Label lblKapasitas = new Label("10");

        // HBox: menampilkan kartu ringkasan secara horizontal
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

        // TextField untuk pencarian hewan
        txtCari = new TextField();

        txtCari.setPromptText(
                "Cari berdasarkan nama, ID, atau jenis hewan..."
        );

        HBox.setHgrow(txtCari, Priority.ALWAYS);

        Button btnCari = buatTombol(
                "Cari", WARNA_AKSI
        );

        Button btnReset = buatTombol(
                "Reset", "#718096"
        );

        HBox barCari = new HBox(
                9, txtCari, btnCari, btnReset
        );

        barCari.setAlignment(Pos.CENTER_LEFT);

        // ListView: menampilkan data objek Hewan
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
                            + "   |   " + hewan.getUmur()
                            + " tahun"
                    );
                }
            }
        });

        // TextArea untuk detail hewan
        areaDetailHewan = new TextArea();

        areaDetailHewan.setEditable(false);
        areaDetailHewan.setWrapText(true);

        areaDetailHewan.setPromptText(
                "Pilih hewan untuk melihat detail. "
                + "Double-click pada data untuk memilihnya."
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
                14, kotakDaftar, kotakDetail
        );

        VBox.setVgrow(isi, Priority.ALWAYS);

        // ActionEvent: pencarian melalui tombol
        btnCari.setOnAction(event ->
                perbaruiDaftarHewan(txtCari.getText())
        );

        // ActionEvent: mengembalikan daftar
        btnReset.setOnAction(event -> {

            txtCari.clear();

            perbaruiDaftarHewan("");

            areaDetailHewan.clear();

            aturStatus(
                    "Daftar hewan ditampilkan kembali."
            );
        });

        // KeyEvent: live search saat pengguna mengetik
        txtCari.setOnKeyReleased(event -> {

            if (event.getCode() == KeyCode.ESCAPE) {
                txtCari.clear();
            }

            perbaruiDaftarHewan(txtCari.getText());
        });

        // Menampilkan detail ketika item dipilih
        daftarHewanView.getSelectionModel()
                .selectedItemProperty()
                .addListener((observable, lama, pilihan) ->
                        tampilkanDetailHewan(pilihan)
                );

        // MouseEvent: double-click pada data hewan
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

    // =====================================================
    // KARTU RINGKASAN DASHBOARD
    // Layout: VBox
    // =====================================================
    private VBox kartuRingkasan(
            String judul,
            Label nilai
    ) {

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

        kartu.getChildren().addAll(
                lblJudul, nilai
        );

        HBox.setHgrow(kartu, Priority.ALWAYS);

        return kartu;
    }

    // =====================================================
    // MEMPERBARUI JUMLAH HEWAN DAN PEMILIK
    // =====================================================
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

    // =====================================================
    // PENCARIAN DATA HEWAN
    // =====================================================
    private void perbaruiDaftarHewan(String kataKunci) {

        if (daftarHewanView == null) {
            return;
        }

        String kata = kataKunci == null
                ? ""
                : kataKunci.trim().toLowerCase();

        List<Hewan> hasil = klinik.getDaftarHewan()
                .stream()
                .filter(hewan ->
                        kata.isEmpty()
                        || String.valueOf(
                                hewan.getIdHewan()
                        ).contains(kata)
                        || hewan.getNama()
                                .toLowerCase().contains(kata)
                        || jenisHewan(hewan)
                                .toLowerCase().contains(kata)
                )
                .toList();

        daftarHewanView.setItems(
                FXCollections.observableArrayList(hasil)
        );
    }

    // =====================================================
    // MENAMPILKAN DETAIL HEWAN
    // =====================================================
    private void tampilkanDetailHewan(Hewan hewan) {

        if (areaDetailHewan == null) {
            return;
        }

        if (hewan == null) {

            areaDetailHewan.clear();

        } else {

            areaDetailHewan.setText(
                    formatInfoHewan(hewan)
            );
        }
    }

    // =====================================================
    // POLYMORPHISM DAN INSTANCEOF
    // Menampilkan informasi sesuai jenis hewan
    // =====================================================
    private String formatInfoHewan(Hewan hewan) {

        StringBuilder info = new StringBuilder();

        info.append("INFORMASI HEWAN\n");
        info.append("==============================\n");

        info.append("ID       : ")
                .append(hewan.getIdHewan())
                .append("\n");

        info.append("Nama     : ")
                .append(hewan.getNama())
                .append("\n");

        info.append("Jenis    : ")
                .append(jenisHewan(hewan))
                .append("\n");

        info.append("Umur     : ")
                .append(hewan.getUmur())
                .append(" tahun\n");

        if (hewan instanceof Anjing anjing) {

            info.append("Ras      : ")
                    .append(anjing.getRas())
                    .append("\n");

        } else if (hewan instanceof Kucing kucing) {

            info.append("Jenis bulu: ")
                    .append(kucing.getJenisBulu())
                    .append("\n");
        }

        info.append("\nStatus: Terdaftar di ")
                .append(klinik.getNamaKlinik());

        return info.toString();
    }

    // =====================================================
    // MENENTUKAN JENIS HEWAN
    // =====================================================
    private String jenisHewan(Hewan hewan) {

        if (hewan instanceof Anjing) {
            return "Anjing";
        }

        if (hewan instanceof Kucing) {
            return "Kucing";
        }

        return "Hewan";
    }

    // =====================================================
    // PANEL TAMBAH HEWAN
    //
    // Layout: VBox, GridPane, HBox
    // Controls: Label, TextField, ComboBox, Button
    // Event: ActionEvent
    // =====================================================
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

        // GridPane: menyusun form input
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

        // ComboBox: memilih jenis hewan
        ComboBox<String> cmbJenis = new ComboBox<>(
                FXCollections.observableArrayList(
                        "Anjing", "Kucing"
                )
        );

        cmbJenis.getSelectionModel().selectFirst();

        TextField txtDetail = new TextField();

        txtDetail.setPromptText(
                "Contoh: Golden Retriever"
        );

        Label lblDetail = new Label("Ras Anjing");

        Label lblPesan = new Label(
                "Lengkapi semua data yang diperlukan."
        );

        lblPesan.setWrapText(true);

        // Menambahkan komponen ke GridPane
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

        // ActionEvent: perubahan pilihan ComboBox
        cmbJenis.setOnAction(event -> {

            if ("Kucing".equals(cmbJenis.getValue())) {

                lblDetail.setText("Jenis Bulu");

                txtDetail.setPromptText(
                        "Contoh: Bulu Panjang"
                );

            } else {

                lblDetail.setText("Ras Anjing");

                txtDetail.setPromptText(
                        "Contoh: Golden Retriever"
                );
            }
        });

        Button btnSimpan = buatTombol(
                "Simpan Data", WARNA_AKSI
        );

        Button btnBersihkan = buatTombol(
                "Bersihkan", "#718096"
        );

        // HBox: menyusun tombol secara horizontal
        HBox barTombol = new HBox(
                10, btnSimpan, btnBersihkan
        );

        // ActionEvent: menyimpan hewan baru
        btnSimpan.setOnAction(event -> {

            try {

                // Validasi input kosong
                if (txtId.getText().trim().isEmpty()
                        || txtNama.getText().trim().isEmpty()
                        || txtUmur.getText().trim().isEmpty()
                        || txtDetail.getText().trim().isEmpty()) {

                    throw new IllegalArgumentException(
                            "Semua kolom harus diisi."
                    );
                }

                int id = Integer.parseInt(
                        txtId.getText().trim()
                );

                int umur = Integer.parseInt(
                        txtUmur.getText().trim()
                );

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

                Hewan hewanBaru;

                // Membuat objek berdasarkan jenis hewan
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

                // Menghubungkan GUI dengan class KlinikHewan
                klinik.tambahHewan(hewanBaru);

                // Menyimpan data
                klinik.simpanDataKeFile();

                perbaruiRingkasan();

                lblPesan.setText(
                        "Data " + hewanBaru.getNama()
                        + " berhasil ditambahkan dan disimpan."
                );

                lblPesan.setStyle(
                        "-fx-text-fill: #16803C;"
                        + "-fx-font-weight: bold;"
                );

                aturStatus(
                        "Data hewan baru berhasil ditambahkan."
                );

                txtId.clear();
                txtNama.clear();
                txtUmur.clear();
                txtDetail.clear();

            } catch (NumberFormatException e) {

                lblPesan.setText(
                        "ID dan umur harus berupa angka."
                );

                lblPesan.setStyle(
                        "-fx-text-fill: #B42318;"
                );

            } catch (IllegalArgumentException e) {

                lblPesan.setText(e.getMessage());

                lblPesan.setStyle(
                        "-fx-text-fill: #B42318;"
                );
            }
        });

        // ActionEvent: membersihkan form
        btnBersihkan.setOnAction(event -> {

            txtId.clear();
            txtNama.clear();
            txtUmur.clear();
            txtDetail.clear();

            lblPesan.setText(
                    "Form telah dibersihkan."
            );
        });

        pasangEfekHover(
                btnSimpan, WARNA_AKSI, "#185D7A"
        );

        pasangEfekHover(
                btnBersihkan, "#718096", "#596A7B"
        );

        panel.getChildren().addAll(
                judul,
                subjudul,
                form,
                barTombol,
                lblPesan
        );

        return panel;
    }

    // =====================================================
    // MENCARI HEWAN BERDASARKAN ID
    // =====================================================
    private Hewan cariHewanById(int id) {

        for (Hewan hewan : klinik.getDaftarHewan()) {

            if (hewan.getIdHewan() == id) {
                return hewan;
            }
        }

        return null;
    }

    // =====================================================
    // PANEL DATA PEMILIK
    // Controls: Label dan TextArea
    // =====================================================
    private VBox buatPanelPemilik() {

        VBox panel = new VBox(15);

        panel.setPadding(new Insets(25));

        Label judul = new Label("Data Pemilik Hewan");

        judul.setStyle(
                "-fx-font-size: 23px;"
                + "-fx-font-weight: bold;"
                + "-fx-text-fill: " + WARNA_BIRU + ";"
        );

        TextArea area = new TextArea();

        area.setEditable(false);
        area.setWrapText(true);
        area.setPrefRowCount(18);

        StringBuilder isi = new StringBuilder();

        List<Pemilik> pemilikList =
                klinik.getDaftarPemilik();

        if (pemilikList.isEmpty()) {

            isi.append("Belum ada data pemilik.");

        } else {

            for (Pemilik pemilik : pemilikList) {

                isi.append("ID Pemilik    : ")
                        .append(pemilik.getIdPemilik())
                        .append("\n");

                isi.append("Nama Pemilik  : ")
                        .append(pemilik.getNama())
                        .append("\n");

                isi.append("Nomor Telepon : ")
                        .append(pemilik.getNomorTelepon())
                        .append("\n");

                isi.append("----------------------------------------\n");
            }
        }

        area.setText(isi.toString());

        Label catatan = new Label(
                "Jumlah pemilik terdaftar: "
                + klinik.getJumlahPemilik()
        );

        catatan.setStyle(
                "-fx-font-weight: bold;"
                + "-fx-text-fill: #52677A;"
        );

        panel.getChildren().addAll(
                judul, area, catatan
        );

        return panel;
    }

    // =====================================================
    // PANEL TRANSAKSI PERAWATAN
    //
    // Integrasi dengan:
    // Pemilik, Hewan, BisaDirawat,
    // dan TransaksiPerawatan
    //
    // Controls: ComboBox, Button, Label, TextArea
    // Event: ActionEvent
    // =====================================================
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
                "Pilih pemilik dan hewan untuk mencatat transaksi perawatan."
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

        // ComboBox untuk memilih pemilik
        ComboBox<Pemilik> cmbPemilik = new ComboBox<>(
                FXCollections.observableArrayList(
                        klinik.getDaftarPemilik()
                )
        );

        cmbPemilik.setMaxWidth(Double.MAX_VALUE);

        cmbPemilik.setConverter(
                new StringConverter<Pemilik>() {

            @Override
            public String toString(Pemilik pemilik) {

                return pemilik == null
                        ? ""
                        : pemilik.getNama()
                        + " (ID " + pemilik.getIdPemilik() + ")";
            }

            @Override
            public Pemilik fromString(String teks) {
                return null;
            }
        });

        // ComboBox untuk memilih hewan
        ComboBox<Hewan> cmbHewan = new ComboBox<>(
                FXCollections.observableArrayList(
                        klinik.getDaftarHewan()
                )
        );

        cmbHewan.setMaxWidth(Double.MAX_VALUE);

        cmbHewan.setConverter(
                new StringConverter<Hewan>() {

            @Override
            public String toString(Hewan hewan) {

                return hewan == null
                        ? ""
                        : hewan.getNama()
                        + " (ID " + hewan.getIdHewan() + ")"
                        + " - " + jenisHewan(hewan);
            }

            @Override
            public Hewan fromString(String teks) {
                return null;
            }
        });

        form.add(new Label("Pilih Pemilik"), 0, 0);
        form.add(cmbPemilik, 1, 0);

        form.add(new Label("Pilih Hewan"), 0, 1);
        form.add(cmbHewan, 1, 1);

        GridPane.setHgrow(
                cmbPemilik, Priority.ALWAYS
        );

        GridPane.setHgrow(
                cmbHewan, Priority.ALWAYS
        );

        Button btnProses = buatTombol(
                "Proses Perawatan", WARNA_AKSI
        );

        Label lblHasil = new Label(
                "Hasil transaksi akan ditampilkan di sini."
        );

        lblHasil.setWrapText(true);

        TextArea areaHasil = new TextArea();

        areaHasil.setEditable(false);
        areaHasil.setWrapText(true);
        areaHasil.setPrefRowCount(9);

        // ActionEvent: memproses transaksi
        btnProses.setOnAction(event -> {

            Pemilik pemilik = cmbPemilik.getValue();
            Hewan hewan = cmbHewan.getValue();

            if (pemilik == null || hewan == null) {

                lblHasil.setText(
                        "Pilih pemilik dan hewan terlebih dahulu."
                );

                lblHasil.setStyle(
                        "-fx-text-fill: #B42318;"
                );

                return;
            }

            // Memanggil method dari class transaksi
            transaksi.prosesPerawatan(pemilik, hewan);

            // Polymorphism melalui interface BisaDirawat
            if (hewan instanceof BisaDirawat bisaDirawat) {

                bisaDirawat.rawat();
            }

            klinik.simpanDataKeFile();

            areaHasil.setText(
                    "TRANSAKSI BERHASIL\n"
                    + "==============================\n"
                    + "Pemilik : " + pemilik.getNama() + "\n"
                    + "Hewan   : " + hewan.getNama() + "\n"
                    + "Jenis   : " + jenisHewan(hewan) + "\n"
                    + "Status  : Perawatan berhasil dicatat.\n"
                    + "Riwayat tersimpan di log_transaksi.txt"
            );

            lblHasil.setText(
                    "Transaksi berhasil diproses."
            );

            lblHasil.setStyle(
                    "-fx-text-fill: #16803C;"
                    + "-fx-font-weight: bold;"
            );

            aturStatus(
                    "Transaksi perawatan untuk "
                    + hewan.getNama() + " berhasil."
            );
        });

        pasangEfekHover(
                btnProses, WARNA_AKSI, "#185D7A"
        );

        panel.getChildren().addAll(
                judul,
                subjudul,
                form,
                btnProses,
                lblHasil,
                areaHasil
        );

        return panel;
    }

    // =====================================================
    // PANEL LOG AKTIVITAS
    // Controls: TextArea dan Button
    // Event: ActionEvent
    // =====================================================
    private VBox buatPanelLog() {

        VBox panel = new VBox(14);

        panel.setPadding(new Insets(25));

        Label judul = new Label("Log Aktivitas Klinik");

        judul.setStyle(
                "-fx-font-size: 23px;"
                + "-fx-font-weight: bold;"
                + "-fx-text-fill: " + WARNA_BIRU + ";"
        );

        TextArea areaLog = new TextArea();

        areaLog.setEditable(false);
        areaLog.setWrapText(true);
        areaLog.setPrefRowCount(18);

        // Membaca file log transaksi
        Runnable muatLog = () -> {

            try {

                Path path = Path.of(
                        "log_transaksi.txt"
                );

                areaLog.setText(
                        Files.exists(path)
                        ? Files.readString(path)
                        : "Belum ada file log_transaksi.txt."
                );

            } catch (IOException e) {

                areaLog.setText(
                        "Gagal membaca log: " + e.getMessage()
                );
            }
        };

        Button btnMuatUlang = buatTombol(
                "Muat Ulang Log", WARNA_AKSI
        );

        // ActionEvent: membaca ulang file log
        btnMuatUlang.setOnAction(event -> {

            muatLog.run();

            aturStatus(
                    "Log aktivitas diperbarui."
            );
        });

        pasangEfekHover(
                btnMuatUlang, WARNA_AKSI, "#185D7A"
        );

        muatLog.run();

        panel.getChildren().addAll(
                judul,
                areaLog,
                btnMuatUlang
        );

        return panel;
    }

    // =====================================================
    // MEMPERBARUI STATUS DASHBOARD
    // =====================================================
    private void aturStatus(String pesan) {

        if (lblStatusDashboard != null) {

            lblStatusDashboard.setText(pesan);
        }
    }

    // =====================================================
    // MAIN METHOD
    // Menjalankan aplikasi JavaFX
    // =====================================================
    public static void main(String[] args) {

        launch(args);
    }
}
