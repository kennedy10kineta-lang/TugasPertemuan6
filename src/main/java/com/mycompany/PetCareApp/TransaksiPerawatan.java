
package com.mycompany.PetCareApp;

import java.io.FileWriter;
import java.io.IOException;

// =========================================================
// CLASS TRANSAKSI PERAWATAN
// Materi: Class, Object, Method, Polymorphism,
// File Handling, dan Exception Handling
// =========================================================
public class TransaksiPerawatan {

    // =====================================================
    // METHOD TRANSAKSI UNTUK JAVA CONSOLE
    // Mempertahankan fungsi program sebelumnya
    // =====================================================
    public void prosesPerawatan(Pemilik pemilik, Hewan hewan) {

        String hasil = prosesPerawatanJavaFX(pemilik, hewan);

        System.out.println(hasil);
    }

    // =====================================================
    // METHOD TRANSAKSI UNTUK JAVAFX
    // Materi: Method dan Parameter
    // Mengembalikan String agar dapat ditampilkan
    // melalui TextArea, Label, atau Alert JavaFX
    // =====================================================
    public String prosesPerawatanJavaFX(
            Pemilik pemilik, Hewan hewan) {

        // Validasi data
        if (pemilik == null || hewan == null) {

            return "Gagal melakukan transaksi!\n"
                    + "Pilih pemilik dan hewan terlebih dahulu.";
        }

        // STRING BUILDER
        // Menyusun informasi transaksi
        StringBuilder hasil = new StringBuilder();

        hasil.append("===== TRANSAKSI PERAWATAN =====\n\n");

        hasil.append("Pemilik hewan:\n");
        hasil.append("Nama: ").append(pemilik.getNama()).append("\n");
        hasil.append("Nomor Telepon: ")
                .append(pemilik.getNomorTelepon()).append("\n");

        hasil.append("\nHewan yang dirawat:\n");
        hasil.append("Nama: ").append(hewan.getNama()).append("\n");
        hasil.append("Umur: ").append(hewan.getUmur())
                .append(" tahun\n");

        // POLYMORPHISM
        // Memanggil method overriding dari objek hewan
        if (hewan instanceof Kucing) {

            hasil.append("Jenis: Kucing\n");

        } else if (hewan instanceof Anjing) {

            hasil.append("Jenis: Anjing\n");
        }

        hasil.append("\nStatus Transaksi:\n");

        hasil.append(
                pemilik.getNama()
                + " berhasil melakukan perawatan untuk "
                + hewan.getNama() + "\n"
        );

        hasil.append("Transaksi perawatan selesai.\n");

        // FILE HANDLING
        // Mencatat transaksi ke log_transaksi.txt
        FileWriter pipaTulis = null;

        try {

            pipaTulis = new FileWriter(
                    "log_transaksi.txt", true
            );

            pipaTulis.write("===== LOG TRANSAKSI =====\n");

            pipaTulis.write(
                    "Pemilik: " + pemilik.getNama() + "\n"
            );

            pipaTulis.write(
                    "Hewan: " + hewan.getNama() + "\n"
            );

            pipaTulis.write("Jenis: Perawatan\n");
            pipaTulis.write("Status: Berhasil\n");
            pipaTulis.write("----------------------------\n");

            hasil.append(
                    "\n[INFO] Riwayat transaksi berhasil dicatat."
            );

        } catch (IOException e) {

            hasil.append(
                    "\nGagal mencatat transaksi: "
                    + e.getMessage()
            );

        } finally {

            // EXCEPTION HANDLING
            // Memastikan file ditutup setelah digunakan
            try {

                if (pipaTulis != null) {
                    pipaTulis.close();
                }

            } catch (IOException e) {

                hasil.append(
                        "\nGagal menutup file log: "
                        + e.getMessage()
                );
            }
        }

        return hasil.toString();
    }
}
