// Perbaikan SRP dan LSP: data serta aturan harga buku cetak berada di class ini.
// Class ini dapat digunakan melalui kontrak Produk maupun BisaDikirim.
public class ProdukCetak implements Produk, BisaDikirim {
    private final String judul;
    private final String penulis;
    private final int harga;
    private final int beratGram;

    public ProdukCetak(String judul, String penulis, int harga, int beratGram) {
        this.judul = judul;
        this.penulis = penulis;
        this.harga = harga;
        this.beratGram = beratGram;
    }

    @Override
    public String getJudul() { return judul; }

    @Override
    public String getPenulis() { return penulis; }

    @Override
    public int getHarga() { return harga; }

    @Override
    public int getBeratGram() { return beratGram; }

    @Override
    public int getHargaAkhir() {
        int kelipatan = (beratGram + 499) / 500;
        int ongkir = kelipatan * 5000;
        return harga + ongkir;
    }

    @Override
    public String getKeterangan() {
        int kelipatan = (beratGram + 499) / 500;
        int ongkir = kelipatan * 5000;
        return beratGram + " gram, ongkir " + formatRupiah(ongkir);
    }

    private String formatRupiah(int angka) {
        return String.format("Rp%,d", angka).replace(',', '.');
    }
}

