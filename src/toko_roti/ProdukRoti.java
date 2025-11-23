package toko_roti;

public class ProdukRoti {
    private String kode;
    private String nama;
    private double harga;

    // Constructor berparameter
    public ProdukRoti(String kode, String nama, double harga) {
        this.kode = kode;
        this.nama = nama;
        this.harga = harga;
    }

    // Getter & Setter (Encapsulation)
    public String getKode() { return kode; }
    public String getNama() { return nama; }
    public double getHarga() { return harga; }

    public void setNama(String nama) { this.nama = nama; }
    public void setHarga(double harga) { this.harga = harga; }

    // Method tambahan
    public void infoRoti() {
        System.out.println(kode + " - " + nama + " - Rp" + harga);
    }

    public String kategori() {
        return "Produk Roti Umum";
    }
}
