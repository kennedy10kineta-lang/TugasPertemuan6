
package com.mycompany.PetCareApp;

public class TransaksiPerawatan {

    public void prosesPerawatan(Pemilik pemilik, Hewan hewan) {

        System.out.println("\n=sebelumny== TRANSAKSI PERAWATAN ===");

        System.out.println("Pemilik hewan:");
        pemilik.tampilkanInfo();

        System.out.println("\nHewan yang dirawat:");
        hewan.tampilkanInfo();

        System.out.println("\nStatus Transaksi:");
        System.out.println(
                pemilik.getNama()
                + " berhasil melakukan perawatan untuk "
                + hewan.getNama());

        System.out.println("Transaksi perawatan selesai.");
    }
}
