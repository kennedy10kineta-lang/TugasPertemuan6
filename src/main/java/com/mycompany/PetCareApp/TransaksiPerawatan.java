
package com.mycompany.PetCareApp;

import java.io.FileWriter;
import java.io.IOException;

public class TransaksiPerawatan {

    public void prosesPerawatan(Pemilik pemilik, Hewan hewan) {

        System.out.println("\n===== TRANSAKSI PERAWATAN =====");

        System.out.println("Pemilik hewan:");
        pemilik.tampilkanInfo();

        System.out.println("\nHewan yang dirawat:");
        hewan.tampilkanInfo();

        System.out.println("\nStatus Transaksi:");

        System.out.println(
                pemilik.getNama()
                + " berhasil melakukan perawatan untuk "
                + hewan.getNama()
        );

        System.out.println("Transaksi perawatan selesai.");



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

            System.out.println(
                    "[INFO] Riwayat transaksi berhasil dicatat."
            );

        } catch (IOException e) {

            System.out.println(
                    "Gagal mencatat transaksi: " + e.getMessage()
            );

        } finally {

            try {
                if (pipaTulis != null) {
                    pipaTulis.close();
                }
            } catch (IOException e) {
                System.out.println(
                        "Gagal menutup file log: " + e.getMessage()
                );
            }
        }
    }
}
