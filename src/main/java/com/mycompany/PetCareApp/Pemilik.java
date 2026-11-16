
package com.mycompany.PetCareApp;

import java.io.Serializable;

public class Pemilik implements Serializable {

    private static final long serialVersionUID = 1L;

    private int idPemilik;
    private String nama;
    private String nomorTelepon;

    public Pemilik(int idPemilik, String nama, String nomorTelepon) {
        this.idPemilik = idPemilik;
        this.nama = nama;
        this.nomorTelepon = nomorTelepon;
    }

    public int getIdPemilik() {
        return idPemilik;
    }

    public String getNama() {
        return nama;
    }

    public String getNomorTelepon() {
        return nomorTelepon;
    }

    public void tampilkanInfo() {
        System.out.println("ID Pemilik     : " + idPemilik);
        System.out.println("Nama Pemilik   : " + nama);
        System.out.println("Nomor Telepon  : " + nomorTelepon);
    }
}
