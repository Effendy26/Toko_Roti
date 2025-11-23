package toko_roti;

import java.util.ArrayList;

public class Penjualan {

    private String tanggal;
    private String pembeli;
    private ArrayList<ProdukRoti> daftarRoti = new ArrayList<>();

    public Penjualan(String tanggal, String pembeli) {
        this.tanggal = tanggal;
        this.pembeli = pembeli;
    }

    // menambahkan roti (composition)
    public void tambahRoti(ProdukRoti r) {
        daftarRoti.add(r);
    }

    // method tambahan
    public void infoPenjualan() {
        System.out.println("\nTanggal: " + tanggal);
        System.out.println("Pembeli: " + pembeli);
        System.out.println("Daftar Roti:");
        for (ProdukRoti r : daftarRoti) {
            r.infoRoti();
        }
    }

    public int totalItem() {
        return daftarRoti.size();
    }
}
