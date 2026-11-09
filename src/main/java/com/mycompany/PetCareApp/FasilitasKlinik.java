
package com.mycompany.PetCareApp;

public class FasilitasKlinik {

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
