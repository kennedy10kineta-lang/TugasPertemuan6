
package com.mycompany.PetCareApp;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class PetCareApp {

    // COLLECTION FRAMEWORK
    static ArrayList<Hewan> daftarHewan = new ArrayList<>();
    static HashMap<Integer, Hewan> dataHewan = new HashMap<>();

    // METHOD THROWS
    public static void tambahHewan(Hewan hewan)
            throws IllegalArgumentException {

        // THROW: menolak ID yang sudah digunakan
        if (dataHewan.containsKey(hewan.getIdHewan())) {
            throw new IllegalArgumentException(
                    "ID hewan sudah digunakan!");
        }

        // THROW: menolak umur negatif
        if (hewan.getUmur() < 0) {
            throw new IllegalArgumentException(
                    "Umur hewan tidak boleh negatif!");
        }

        daftarHewan.add(hewan);
        dataHewan.put(hewan.getIdHewan(), hewan);

        System.out.println("Data hewan berhasil ditambahkan!");
    }

    // METHOD OVERLOADING: pencarian berdasarkan nama
    public static void cariHewan(String nama) {
        boolean ditemukan = false;

        for (Hewan hewan : daftarHewan) {
            if (hewan.getNama().equalsIgnoreCase(nama)) {
                hewan.tampilkanInfo();
                ditemukan = true;
            }
        }

        if (!ditemukan) {
            System.out.println("Hewan tidak ditemukan.");
        }
    }

    // METHOD OVERLOADING: pencarian berdasarkan ID
    public static void cariHewan(int id) {
        Hewan hewan = dataHewan.get(id);

        if (hewan != null) {
            hewan.tampilkanInfo();
        } else {
            System.out.println("Hewan dengan ID tersebut tidak ditemukan.");
        }
    }

    // INPUT INTEGER
    public static int bacaInteger(Scanner scanner, String pesan)
            throws NumberFormatException {

        System.out.print(pesan);
        return Integer.parseInt(scanner.nextLine());
    }

    // MAIN PROGRAM
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        try {
            boolean berjalan = true;

            System.out.println("========================================");
            System.out.println("       PET CARE MANAGEMENT SYSTEM       ");
            System.out.println("========================================");

            while (berjalan) {
                try {
                    System.out.println("\n========== MENU UTAMA ==========");
                    System.out.println("1. Tambah Data Hewan");
                    System.out.println("2. Tampilkan Semua Hewan");
                    System.out.println("3. Cari Hewan");
                    System.out.println("4. Lihat Total Hewan");
                    System.out.println("5. Rawat Hewan");
                    System.out.println("6. Keluar");

                    int pilihan = bacaInteger(scanner, "Pilih menu (1-6): ");

                    switch (pilihan) {

                        case 1:
                            System.out.println("\n1. Anjing");
                            System.out.println("2. Kucing");

                            int jenis = bacaInteger(
                                    scanner, "Pilih jenis hewan: ");

                            int id = bacaInteger(
                                    scanner, "Masukkan ID hewan: ");

                            System.out.print("Masukkan nama hewan: ");
                            String nama = scanner.nextLine();

                            int umur = bacaInteger(
                                    scanner, "Masukkan umur hewan: ");

                            // Validasi sebelum objek dibuat
                            if (umur < 0) {
                                throw new IllegalArgumentException(
                                        "Umur tidak boleh negatif!");
                            } 
                           Hewan hewanBaru;

                            if (jenis == 1) {
                                System.out.print("Masukkan ras anjing: ");
                                String ras = scanner.nextLine();

                                hewanBaru = new Anjing(
                                        id, nama, umur, ras);

                            } else if (jenis == 2) {
                                System.out.print(
                                        "Masukkan jenis bulu kucing: ");
                                String jenisBulu = scanner.nextLine();

                                hewanBaru = new Kucing(
                                        id, nama, umur, jenisBulu);

                            } else {
                                throw new IllegalArgumentException(
                                        "Jenis hewan tidak valid!");
                            }

                            tambahHewan(hewanBaru);
                            break;

                        case 2:
                            System.out.println("\n------ DAFTAR HEWAN ------");

                            if (daftarHewan.isEmpty()) {
                                System.out.println(
                                        "Belum ada data hewan.");
                            } else {
                                for (Hewan hewan : daftarHewan) {
                                    hewan.tampilkanInfo();
                                }

                                System.out.println(
                                        "Total data: "
                                        + daftarHewan.size());
                            }
                            break;

                        case 3:
                            System.out.println("\n1. Cari berdasarkan nama");
                            System.out.println("2. Cari berdasarkan ID");

                            int metode = bacaInteger(
                                    scanner, "Pilih metode pencarian: ");

                            if (metode == 1) {
                                System.out.print("Masukkan nama: ");
                                String kataKunci = scanner.nextLine();

                                cariHewan(kataKunci);

                            } else if (metode == 2) {
                                int idCari = bacaInteger(
                                        scanner, "Masukkan ID: ");

                                cariHewan(idCari);

                            } else {
                                throw new IllegalArgumentException(
                                        "Pilihan pencarian tidak valid!");
                            }
                            break;

                        case 4:
                            System.out.println(
                                    "Total objek hewan dibuat: "
                                    + Hewan.totalHewan);
                            System.out.println(
                                    "Total data terdaftar: "
                                    + daftarHewan.size());
                            break;

                        case 5:
                            if (daftarHewan.isEmpty()) {
                                System.out.println(
                                        "Belum ada hewan untuk dirawat.");
                            } else {
                                System.out.println("\n---- RAWAT HEWAN ----");

                                for (Hewan hewan : daftarHewan) {
                                    if (hewan instanceof BisaDirawat) {
                                        ((BisaDirawat) hewan).rawat();
                                    }
                                }
                            }
                            break;

                        case 6:
                            berjalan = false;
                            System.out.println(
                                    "Terima kasih telah menggunakan "
                                    + "Pet Care Management System!");
                            break;

                        default:
                            throw new IllegalArgumentException(
                                    "Pilihan menu harus 1 sampai 6!");
                    }

                } catch (NumberFormatException e) {
                    System.out.println(
                            "Input harus berupa angka yang valid!");

                } catch (IllegalArgumentException e) {
                    System.out.println("Kesalahan: " + e.getMessage());

                } finally {
                    System.out.println(
                            "[INFO] Proses pilihan menu selesai.");
                }
            }

        } finally {
            scanner.close();
            System.out.println("Program ditutup.");
        }
    }
}
