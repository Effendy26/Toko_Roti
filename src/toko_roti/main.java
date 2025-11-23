package toko_roti;

import java.util.ArrayList;
import java.util.Scanner;

public class main {
    static Scanner input = new Scanner(System.in);

    static ArrayList<ProdukRoti> daftarRoti = new ArrayList<>();
    static ArrayList<Penjualan> daftarPenjualan = new ArrayList<>();

    public static void main(String[] args) {
        int pilih;

        do {
            System.out.println("\n==== PRODUKSI TOKO ROTI ====");
            System.out.println("1. Tampilkan Roti");
            System.out.println("2. Tambah Roti");
            System.out.println("3. Cari Roti");
            System.out.println("4. Ubah Roti");
            System.out.println("5. Tambah Penjualan");
            System.out.println("6. Cek Penjualan");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilih = input.nextInt();
            input.nextLine();

            switch(pilih){
            case 1:
                tampilRoti();
                break;
            case 2:
                tambahRoti();
                break;
                
            case 3:
                cariRoti();
                break;
                
            case 4:
                ubahRoti();
                break;
                
            case 5:
                tambahPenjualan();
                break;
                
            case 6:
                cekPenjualan();
                break;
                
            case 0:
                System.out.println("Terimakasih Sudah Mampir :)");
                break;
            default:
                System.out.println("Pilihan tidak valid");
        }

        } while (pilih != 0);
    }

    // Menu 1
    static void tampilRoti() {
        System.out.println("\n=== DAFTAR ROTI ===");
        for (ProdukRoti r : daftarRoti) r.infoRoti();
    }

    // Menu 2
    static void tambahRoti() {
        System.out.print("Kode: ");
        String kode = input.nextLine();
        System.out.print("Nama: ");
        String nama = input.nextLine();
        System.out.print("Harga: ");
        double harga = input.nextDouble(); input.nextLine();

        System.out.println("Jenis Roti:");
        System.out.println("1. Roti Tawar");
        System.out.println("2. Roti Manis");
        System.out.print("Pilih: ");
        int jenis = input.nextInt(); input.nextLine();

        ProdukRoti r;

        if (jenis == 1) {
            System.out.print("Ketebalan: ");
            int t = input.nextInt(); input.nextLine();
            r = new RotiTawar(kode, nama, harga, t);

        } else {
            System.out.print("Rasa: ");
            String rasa = input.nextLine();
            r = new RotiManis(kode, nama, harga, rasa);
        }

        daftarRoti.add(r);
        System.out.println("Roti berhasil ditambahkan!");
    }

    // Menu 3
    static void cariRoti() {
        System.out.print("Kode Roti: ");
        String kode = input.nextLine();

        for (ProdukRoti r : daftarRoti) {
            if (r.getKode().equalsIgnoreCase(kode)) {
                System.out.println("Roti ditemukan:");
                r.infoRoti();
                return;
            }
        }
        System.out.println("Roti tidak ditemukan.");
    }

    // Menu 4
    static void ubahRoti() {
        System.out.print("Kode Roti yang diubah: ");
        String kode = input.nextLine();

        for (ProdukRoti r : daftarRoti) {
            if (r.getKode().equalsIgnoreCase(kode)) {
                System.out.print("Nama baru: ");
                r.setNama(input.nextLine());
                System.out.print("Harga baru: ");
                r.setHarga(input.nextDouble()); input.nextLine();
                System.out.println("Data berhasil diubah!");
                return;
            }
        }
        System.out.println("Roti tidak ditemukan.");
    }

    // Menu 5
    static void tambahPenjualan() {
        System.out.print("Tanggal: ");
        String tgl = input.nextLine();
        System.out.print("Nama Pembeli: ");
        String pembeli = input.nextLine();

        Penjualan p = new Penjualan(tgl, pembeli);

        String kode;
        do {
            System.out.print("Masukkan kode roti (0 untuk selesai): ");
            kode = input.nextLine();

            if (!kode.equals("0")) {
                for (ProdukRoti r : daftarRoti) {
                    if (r.getKode().equalsIgnoreCase(kode)) {
                        p.tambahRoti(r);
                        System.out.println("Ditambahkan!");
                    }
                }
            }
        } while (!kode.equals("0"));

        daftarPenjualan.add(p);
        System.out.println("Transaksi selesai.");
    }

    // Menu 6
    static void cekPenjualan() {
        for (Penjualan p : daftarPenjualan) {
            p.infoPenjualan();
        }
    }
}
