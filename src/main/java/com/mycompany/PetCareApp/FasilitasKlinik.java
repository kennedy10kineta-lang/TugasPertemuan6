
package com.mycompany.PetCareApp;

import java.io.Serializable;

public class FasilitasKlinik implements Serializable {

    private static final long serialVersionUID = 1L;

    private String namaRuangan;
    private int kapasitas;

    public FasilitasKlinik(String namaRuangan, int kapasitas) {
        this.namaRuangan = namaRuangan;
        this.kapasitas = kapasitas;
    }

    public void tampilkanFasilitas() {
        System.out.println("Nama Ruangan : " + namaRuangan);
        System.out.println("Kapasitas    : " + kapasitas + " hewan");
    }
}
