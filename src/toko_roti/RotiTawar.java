package toko_roti;

public class RotiTawar extends ProdukRoti {

    private int ketebalan;

    public RotiTawar(String kode, String nama, double harga, int ketebalan) {
        super(kode, nama, harga);
        this.ketebalan = ketebalan;
    }

    public int getKetebalan() { return ketebalan; }

    public void infoRoti() {
        System.out.println("[ROTI TAWAR] " + getKode() +
                " - " + getNama() + " - Rp" + getHarga() +
                " - Ketebalan: " + ketebalan);
    }
}
