// Perbaikan SRP dan LSP: aturan diskon serta link unduh khusus produk digital
// tidak lagi dicampur dengan produk cetak atau audio.
public class ProdukDigital implements Produk, BisaDiunduh {
    private final String judul;
    private final String penulis;
    private final int harga;
    private final double ukuranMB;

    public ProdukDigital(String judul, String penulis, int harga, double ukuranMB) {
        this.judul = judul;
        this.penulis = penulis;
        this.harga = harga;
        this.ukuranMB = ukuranMB;
    }

    @Override
    public String getJudul() { return judul; }

    @Override
    public String getPenulis() { return penulis; }

    @Override
    public int getHarga() { return harga; }

    public double getUkuranMB() { return ukuranMB; }

    @Override
    public int getHargaAkhir() { return harga * 80 / 100; }

    @Override
    public String getKeterangan() { return ukuranMB + " MB, diskon 20%"; }

    @Override
    public String linkUnduh() {
        String slug = judul.toLowerCase().replace(' ', '-');
        return "https://toko.buku/ebook/" + slug;
    }
}

