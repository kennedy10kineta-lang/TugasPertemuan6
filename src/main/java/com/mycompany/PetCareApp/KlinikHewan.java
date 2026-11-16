
package com.mycompany.PetCareApp;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;
import java.io.Serializable;

public class KlinikHewan implements Serializable {

    private static final long serialVersionUID = 1L;

    private String namaKlinik;

    // COMPOSITION
    private FasilitasKlinik fasilitas;

    // AGGREGATION
    private ArrayList<Hewan> daftarHewan;
    private HashMap<Integer, Pemilik> dataPemilik;

    public KlinikHewan(String namaKlinik) {
        this.namaKlinik = namaKlinik;

        this.fasilitas = new FasilitasKlinik(
                "Ruang Pemeriksaan", 10);

        this.daftarHewan = new ArrayList<>();
        this.dataPemilik = new HashMap<>();
    }

    // Menampilkan informasi klinik
    public void bukaKlinik() {
        System.out.println("\n===== INFORMASI KLINIK =====");
        System.out.println("Nama Klinik: " + namaKlinik);

        System.out.println("\n===== FASILITAS KLINIK =====");
        fasilitas.tampilkanFasilitas();
    }

    // AGGREGATION: menambahkan hewan
    public void tambahHewan(Hewan hewan) {
        daftarHewan.add(hewan);
        System.out.println("Data hewan berhasil ditambahkan.");
    }

    // AGGREGATION: menambahkan pemilik
    public void tambahPemilik(Pemilik pemilik) {
        dataPemilik.put(pemilik.getIdPemilik(), pemilik);
        System.out.println("Data pemilik berhasil ditambahkan.");
    }

    // Mencari pemilik
    public Pemilik cariPemilik(int id) {
        return dataPemilik.get(id);
    }

    // Mengambil hewan berdasarkan posisi
    public Hewan getHewan(int index) {
        if (index >= 0 && index < daftarHewan.size()) {
            return daftarHewan.get(index);
        }

        return null;
    }

    // Menampilkan seluruh hewan
    public void lihatSemuaHewan() {
        System.out.println("\n===== DAFTAR HEWAN =====");

        if (daftarHewan.isEmpty()) {
            System.out.println("Belum ada data hewan.");
            return;
        }

        for (Hewan hewan : daftarHewan) {
            hewan.tampilkanInfo();
        }

        System.out.println("Total hewan: " + daftarHewan.size());
    }

    // Menampilkan seluruh pemilik
    public void lihatSemuaPemilik() {
        System.out.println("\n===== DAFTAR PEMILIK =====");

        if (dataPemilik.isEmpty()) {
            System.out.println("Belum ada data pemilik.");
            return;
        }

        for (Pemilik pemilik : dataPemilik.values()) {
            pemilik.tampilkanInfo();
            System.out.println("------------------------");
        }

        System.out.println("Total pemilik: " + dataPemilik.size());
    }

    public int getJumlahHewan() {
        return daftarHewan.size();
    }

    public int getJumlahPemilik() {
        return dataPemilik.size();
    }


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
            this.daftarHewan = dataTersimpan.daftarHewan;
            this.dataPemilik = dataTersimpan.dataPemilik;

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
                System.out.println("File log masih kosong.");
            }

        } catch (FileNotFoundException e) {

            System.out.println(
                    "File log_transaksi.txt belum tersedia."
            );
        }
    }
}
