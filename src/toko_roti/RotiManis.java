package toko_roti;

public class RotiManis extends ProdukRoti {

    private String rasa;

    public RotiManis(String kode, String nama, double harga, String rasa) {
        super(kode, nama, harga);
        this.rasa = rasa;
    }

    public String getRasa() { return rasa; }

    @Override
    public void infoRoti() {
        System.out.println("[ROTI MANIS] " + getKode() +
                " - " + getNama() + " - Rp" + getHarga() +
                " - Rasa: " + rasa);
    }
}
