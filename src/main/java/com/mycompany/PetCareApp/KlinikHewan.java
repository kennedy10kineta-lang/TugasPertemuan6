
package com.mycompany.PetCareApp;

import java.util.ArrayList;
import java.util.HashMap;

public class KlinikHewan {

    private String namaKlinik;

    // COMPOSITION: objek dibuat langsung di dalam constructor
    private FasilitasKlinik fasilitas;

    // AGGREGATION: menyimpan objek utama dan entitas pendukung
    private ArrayList<Hewan> daftarHewan;
    private HashMap<Integer, Pemilik> dataPemilik;

    public KlinikHewan(String namaKlinik) {
        this.namaKlinik = namaKlinik;

        // Composition
        this.fasilitas = new FasilitasKlinik(
                "Ruang Pemeriksaan", 10);

        // Inisialisasi Collection Framework
        this.daftarHewan = new ArrayList<>();
        this.dataPemilik = new HashMap<>();
    }

    // Menampilkan informasi klinik dan fasilitas
    public void bukaKlinik() {
        System.out.println("\n===== INFORMASI KLINIK =====");
        System.out.println("Nama Klinik: " + namaKlinik);

        System.out.println("\n===== FASILITAS KLINIK =====");
        fasilitas.tampilkanFasilitas();
    }

    // AGGREGATION: menambahkan objek Hewan yang dibuat dari luar
    public void tambahHewan(Hewan hewan) {
        daftarHewan.add(hewan);
        System.out.println("Data hewan berhasil ditambahkan.");
    }

    // AGGREGATION: menambahkan objek Pemilik yang dibuat dari luar
    public void tambahPemilik(Pemilik pemilik) {
        dataPemilik.put(pemilik.getIdPemilik(), pemilik);
        System.out.println("Data pemilik berhasil ditambahkan.");
    }

    // Mencari pemilik berdasarkan ID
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
            System.out.println(
                    "ID: " + pemilik.getIdPemilik()
                    + " | Nama: " + pemilik.getNama());
        }

        System.out.println("Total pemilik: " + dataPemilik.size());
    }

    public int getJumlahHewan() {
        return daftarHewan.size();
    }

    public int getJumlahPemilik() {
        return dataPemilik.size();
    }
}
