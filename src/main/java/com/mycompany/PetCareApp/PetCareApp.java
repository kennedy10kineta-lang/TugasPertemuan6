
package com.mycompany.PetCareApp;

import java.util.Scanner;

public class PetCareApp {

    // Mencari hewan berdasarkan ID
    public static Hewan cariHewan(KlinikHewan klinik, int id) {

        for (int i = 0; i < klinik.getJumlahHewan(); i++) {

            Hewan hewan = klinik.getHewan(i);

            if (hewan.getIdHewan() == id) {
                return hewan;
            }
        }

        return null;
    }

    // Mencari hewan berdasarkan nama
    public static void cariHewan(KlinikHewan klinik, String nama) {

        boolean ditemukan = false;

        for (int i = 0; i < klinik.getJumlahHewan(); i++) {

            Hewan hewan = klinik.getHewan(i);

            if (hewan.getNama().equalsIgnoreCase(nama)) {
                hewan.tampilkanInfo();
                ditemukan = true;
            }
        }

        if (!ditemukan) {
            System.out.println("Hewan tidak ditemukan.");
        }
    }

    // Input integer
    public static int bacaInteger(
            Scanner scanner, String pesan
    ) throws NumberFormatException {

        System.out.print(pesan);
        return Integer.parseInt(scanner.nextLine());
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // OBJECT MANAGER
        KlinikHewan klinik = new KlinikHewan("Pet Care Clinic");

        // ASSOCIATION SERVICE
        TransaksiPerawatan transaksi = new TransaksiPerawatan();

        // ==================================
        // DESERIALIZATION SAAT PROGRAM MULAI
        // ==================================

        boolean berhasilDimuat = klinik.muatDataDariFile();

        if (!berhasilDimuat) {

            System.out.println(
                    "\n[INFO] Menggunakan data awal klinik."
            );

            // AGGREGATION: DATA HEWAN AWAL
            klinik.tambahHewan(
                    new Anjing(101, "Bruno", 3, "Golden Retriever")
            );

            klinik.tambahHewan(
                    new Kucing(102, "Mochi", 2, "Bulu Panjang")
            );

            klinik.tambahHewan(
                    new Anjing(103, "Max", 4, "Beagle")
            );

            // AGGREGATION: DATA PEMILIK AWAL
            klinik.tambahPemilik(
                    new Pemilik(201, "Aulia", "081234567890")
            );

            klinik.tambahPemilik(
                    new Pemilik(202, "Rani", "082345678901")
            );
        }

        boolean berjalan = true;

        try {

            System.out.println("========================================");
            System.out.println("       PET CARE MANAGEMENT SYSTEM       ");
            System.out.println("========================================");

            // COMPOSITION
            klinik.bukaKlinik();

            while (berjalan) {

                try {

                    System.out.println("\n========== MENU UTAMA ==========");
                    System.out.println("1. Tambah Data Hewan");
                    System.out.println("2. Tampilkan Semua Hewan");
                    System.out.println("3. Cari Hewan");
                    System.out.println("4. Lihat Total Hewan");
                    System.out.println("5. Rawat Hewan");
                    System.out.println("6. Tampilkan Data Pemilik");
                    System.out.println("7. Transaksi Perawatan");
                    System.out.println("8. Simpan Data");
                    System.out.println("9. Muat Data");
                    System.out.println("10. Lihat Log Aktivitas");
                    System.out.println("11. Keluar");

                    int pilihan = bacaInteger(
                            scanner, "Pilih menu (1-11): "
                    );

                    switch (pilihan) {

                        case 1:

                            System.out.println("\n1. Anjing");
                            System.out.println("2. Kucing");

                            int jenis = bacaInteger(
                                    scanner, "Pilih jenis hewan: "
                            );

                            int id = bacaInteger(
                                    scanner, "Masukkan ID hewan: "
                            );

                            if (cariHewan(klinik, id) != null) {
                                throw new IllegalArgumentException(
                                        "ID hewan sudah digunakan!"
                                );
                            }

                            System.out.print("Masukkan nama hewan: ");
                            String nama = scanner.nextLine();

                            int umur = bacaInteger(
                                    scanner, "Masukkan umur hewan: "
                            );

                            if (umur < 0) {
                                throw new IllegalArgumentException(
                                        "Umur tidak boleh negatif!"
                                );
                            }

                            Hewan hewanBaru;

                            if (jenis == 1) {

                                System.out.print("Masukkan ras anjing: ");
                                String ras = scanner.nextLine();

                                hewanBaru = new Anjing(
                                        id, nama, umur, ras
                                );

                            } else if (jenis == 2) {

                                System.out.print(
                                        "Masukkan jenis bulu kucing: "
                                );

                                String jenisBulu = scanner.nextLine();

                                hewanBaru = new Kucing(
                                        id, nama, umur, jenisBulu
                                );

                            } else {

                                throw new IllegalArgumentException(
                                        "Jenis hewan tidak valid!"
                                );
                            }

                            klinik.tambahHewan(hewanBaru);

                            System.out.println(
                                    "Data hewan berhasil ditambahkan!"
                            );

                            break;

                        case 2:

                            klinik.lihatSemuaHewan();

                            break;

                        case 3:

                            System.out.println("\n1. Cari berdasarkan nama");
                            System.out.println("2. Cari berdasarkan ID");

                            int metode = bacaInteger(
                                    scanner, "Pilih metode pencarian: "
                            );

                            if (metode == 1) {

                                System.out.print("Masukkan nama: ");
                                String kataKunci = scanner.nextLine();

                                cariHewan(klinik, kataKunci);

                            } else if (metode == 2) {

                                int idCari = bacaInteger(
                                        scanner, "Masukkan ID: "
                                );

                                Hewan hasil = cariHewan(
                                        klinik, idCari
                                );

                                if (hasil != null) {
                                    hasil.tampilkanInfo();
                                } else {
                                    System.out.println(
                                            "Hewan tidak ditemukan."
                                    );
                                }

                            } else {

                                throw new IllegalArgumentException(
                                        "Pilihan pencarian tidak valid!"
                                );
                            }

                            break;

                        case 4:

                            System.out.println(
                                    "Total objek hewan dibuat: "
                                    + Hewan.totalHewan
                            );

                            System.out.println(
                                    "Total hewan terdaftar: "
                                    + klinik.getJumlahHewan()
                            );

                            System.out.println(
                                    "Total pemilik terdaftar: "
                                    + klinik.getJumlahPemilik()
                            );

                            break;

                        case 5:

                            if (klinik.getJumlahHewan() == 0) {

                                System.out.println(
                                        "Belum ada hewan untuk dirawat."
                                );

                            } else {

                                System.out.println("\n---- RAWAT HEWAN ----");

                                for (int i = 0;
                                     i < klinik.getJumlahHewan(); i++) {

                                    Hewan hewan = klinik.getHewan(i);

                                    if (hewan instanceof BisaDirawat) {
                                        ((BisaDirawat) hewan).rawat();
                                    }
                                }
                            }

                            break;

                        case 6:

                            klinik.lihatSemuaPemilik();

                            break;

                        case 7:

                            System.out.println(
                                    "\n---- TRANSAKSI PERAWATAN ----"
                            );

                            klinik.lihatSemuaPemilik();

                            int idPemilik = bacaInteger(
                                    scanner, "Masukkan ID pemilik: "
                            );

                            Pemilik pemilik =
                                    klinik.cariPemilik(idPemilik);

                            if (pemilik == null) {
                                throw new IllegalArgumentException(
                                        "Pemilik tidak ditemukan!"
                                );
                            }

                            klinik.lihatSemuaHewan();

                            int idHewan = bacaInteger(
                                    scanner, "Masukkan ID hewan: "
                            );

                            Hewan hewanTransaksi = cariHewan(
                                    klinik, idHewan
                            );

                            if (hewanTransaksi == null) {
                                throw new IllegalArgumentException(
                                        "Hewan tidak ditemukan!"
                                );
                            }

                            // ASSOCIATION + FILE I/O
                            transaksi.prosesPerawatan(
                                    pemilik, hewanTransaksi
                            );

                            break;

                        case 8:

                            // SERIALIZATION
                            klinik.simpanDataKeFile();

                            break;

                        case 9:

                            // DESERIALIZATION
                            klinik.muatDataDariFile();

                            break;

                        case 10:

                            // MEMBACA FILE LOG
                            klinik.bacaLogTransaksi();

                            break;

                        case 11:

                            // SIMPAN OTOMATIS SEBELUM KELUAR
                            klinik.simpanDataKeFile();

                            berjalan = false;

                            System.out.println(
                                    "Terima kasih telah menggunakan "
                                    + "Pet Care Management System!"
                            );

                            break;

                        default:

                            throw new IllegalArgumentException(
                                    "Pilihan menu harus 1 sampai 11!"
                            );
                    }

                } catch (NumberFormatException e) {

                    System.out.println(
                            "Input harus berupa angka yang valid!"
                    );

                } catch (IllegalArgumentException e) {

                    System.out.println(
                            "Kesalahan: " + e.getMessage()
                    );

                } finally {

                    System.out.println(
                            "[INFO] Proses pilihan menu selesai."
                    );
                }
            }

        } finally {

            scanner.close();
            System.out.println("Program ditutup.");
        }
    }
}
