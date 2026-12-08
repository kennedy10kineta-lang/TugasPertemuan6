
package com.mycompany.PetCareApp;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

// =========================================================
// CLASS KLINIK HEWAN
// Materi: Encapsulation, Composition, Aggregation,
// Collection, dan Serialization
// =========================================================
public class KlinikHewan implements Serializable {

    private static final long serialVersionUID = 1L;

    // ENCAPSULATION
    private String namaKlinik;

    // COMPOSITION
    private FasilitasKlinik fasilitas;

    // AGGREGATION
    private ArrayList<Hewan> daftarHewan;
    private HashMap<Integer, Pemilik> dataPemilik;

    // =====================================================
    // CONSTRUCTOR
    // =====================================================
    public KlinikHewan(String namaKlinik) {

        this.namaKlinik = namaKlinik;

        this.fasilitas = new FasilitasKlinik(
                "Ruang Pemeriksaan", 10
        );

        this.daftarHewan = new ArrayList<>();
        this.dataPemilik = new HashMap<>();
    }

    // =====================================================
    // GETTER
    // Materi: Encapsulation
    // Digunakan PetCareApp.java untuk mengambil data
    // =====================================================

    public String getNamaKlinik() {
        return this.namaKlinik;
    }

    public ArrayList<Hewan> getDaftarHewan() {
        return this.daftarHewan;
    }

    // Mengubah data HashMap menjadi ArrayList
    // agar dapat ditampilkan melalui ComboBox JavaFX
    public ArrayList<Pemilik> getDaftarPemilik() {
        return new ArrayList<>(this.dataPemilik.values());
    }

    // =====================================================
    // MENAMPILKAN INFORMASI KLINIK
    // =====================================================
    public void bukaKlinik() {

        System.out.println("\n===== INFORMASI KLINIK =====");

        System.out.println(
                "Nama Klinik: " + namaKlinik
        );

        System.out.println("\n===== FASILITAS KLINIK =====");

        fasilitas.tampilkanFasilitas();
    }

    // =====================================================
    // AGGREGATION: MENAMBAHKAN HEWAN
    // =====================================================
    public void tambahHewan(Hewan hewan) {

        if (hewan == null) {
            System.out.println("Data hewan tidak valid.");
            return;
        }

        daftarHewan.add(hewan);

        System.out.println(
                "Data hewan berhasil ditambahkan."
        );
    }

    // =====================================================
    // AGGREGATION: MENAMBAHKAN PEMILIK
    // =====================================================
    public void tambahPemilik(Pemilik pemilik) {

        if (pemilik == null) {
            System.out.println("Data pemilik tidak valid.");
            return;
        }

        dataPemilik.put(
                pemilik.getIdPemilik(),
                pemilik
        );

        System.out.println(
                "Data pemilik berhasil ditambahkan."
        );
    }

    // =====================================================
    // MENCARI PEMILIK BERDASARKAN ID
    // =====================================================
    public Pemilik cariPemilik(int id) {

        return dataPemilik.get(id);
    }

    // =====================================================
    // MENGAMBIL HEWAN BERDASARKAN POSISI
    // =====================================================
    public Hewan getHewan(int index) {

        if (index >= 0 && index < daftarHewan.size()) {

            return daftarHewan.get(index);
        }

        return null;
    }

    // =====================================================
    // MENAMPILKAN SELURUH HEWAN
    // POLYMORPHISM
    // =====================================================
    public void lihatSemuaHewan() {

        System.out.println("\n===== DAFTAR HEWAN =====");

        if (daftarHewan.isEmpty()) {

            System.out.println(
                    "Belum ada data hewan."
            );

            return;
        }

        for (Hewan hewan : daftarHewan) {

            hewan.tampilkanInfo();
        }

        System.out.println(
                "Total hewan: " + daftarHewan.size()
        );
    }

    // =====================================================
    // MENAMPILKAN SELURUH PEMILIK
    // =====================================================
    public void lihatSemuaPemilik() {

        System.out.println("\n===== DAFTAR PEMILIK =====");

        if (dataPemilik.isEmpty()) {

            System.out.println(
                    "Belum ada data pemilik."
            );

            return;
        }

        for (Pemilik pemilik : dataPemilik.values()) {

            pemilik.tampilkanInfo();

            System.out.println("------------------------");
        }

        System.out.println(
                "Total pemilik: " + dataPemilik.size()
        );
    }

    // =====================================================
    // MENGAMBIL JUMLAH DATA
    // =====================================================
    public int getJumlahHewan() {

        return daftarHewan.size();
    }

    public int getJumlahPemilik() {

        return dataPemilik.size();
    }

    // =====================================================
    // SERIALIZATION
    // Menyimpan seluruh objek KlinikHewan ke klinik.dat
    // =====================================================
    public void simpanDataKeFile() {

        ObjectOutputStream output = null;

        try {

            FileOutputStream fileKeluar =
                    new FileOutputStream("klinik.dat");

            output = new ObjectOutputStream(fileKeluar);

            // Menyimpan seluruh objek KlinikHewan
            output.writeObject(this);

            System.out.println(
                    "\n[BERHASIL] Data klinik berhasil disimpan!"
            );

            System.out.println("File: klinik.dat");

        } catch (IOException e) {

            System.out.println(
                    "Gagal menyimpan data: " + e.getMessage()
            );

        } finally {

            try {

                if (output != null) {
                    output.close();
                }

            } catch (IOException e) {

                System.out.println(
                        "Gagal menutup file: " + e.getMessage()
                );
            }
        }
    }

    // =====================================================
    // DESERIALIZATION
    // Memuat objek KlinikHewan dari klinik.dat
    // =====================================================
    public boolean muatDataDariFile() {

        File file = new File("klinik.dat");

        if (!file.exists()) {

            System.out.println(
                    "[INFO] File klinik.dat belum tersedia."
            );

            return false;
        }

        ObjectInputStream input = null;

        try {

            FileInputStream fileMasuk =
                    new FileInputStream(file);

            input = new ObjectInputStream(fileMasuk);

            // Membaca kembali objek KlinikHewan
            KlinikHewan dataTersimpan =
                    (KlinikHewan) input.readObject();

            // Memulihkan seluruh atribut objek
            this.namaKlinik = dataTersimpan.namaKlinik;

            this.fasilitas = dataTersimpan.fasilitas;

            this.daftarHewan =
                    dataTersimpan.daftarHewan;

            this.dataPemilik =
                    dataTersimpan.dataPemilik;

            // Memulihkan penghitung objek hewan
            Hewan.totalHewan = daftarHewan.size();

            System.out.println(
                    "\n[BERHASIL] Data klinik berhasil dimuat!"
            );

            System.out.println(
                    "Total hewan: " + daftarHewan.size()
            );

            System.out.println(
                    "Total pemilik: " + dataPemilik.size()
            );

            return true;

        } catch (IOException | ClassNotFoundException e) {

            System.out.println(
                    "Gagal memuat data: " + e.getMessage()
            );

            return false;

        } finally {

            try {

                if (input != null) {
                    input.close();
                }

            } catch (IOException e) {

                System.out.println(
                        "Gagal menutup file: " + e.getMessage()
                );
            }
        }
    }

    // =====================================================
    // FILE HANDLING
    // Membaca log aktivitas transaksi
    // =====================================================
    public void bacaLogTransaksi() {

        File file = new File("log_transaksi.txt");

        System.out.println("\n===== LOG AKTIVITAS =====");

        try {

            Scanner mesinBaca = new Scanner(file);

            boolean adaIsi = false;

            while (mesinBaca.hasNextLine()) {

                String baris = mesinBaca.nextLine();

                System.out.println(baris);

                adaIsi = true;
            }

            mesinBaca.close();

            if (!adaIsi) {

                System.out.println(
                        "File log masih kosong."
                );
            }

        } catch (FileNotFoundException e) {

            System.out.println(
                    "File log_transaksi.txt belum tersedia."
            );
        }
    }
}
