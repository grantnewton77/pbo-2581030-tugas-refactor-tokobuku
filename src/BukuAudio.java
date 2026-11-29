// Perbaikan SRP dan LSP: produk audio memiliki aturan diskon dan durasi sendiri,
// sekaligus menyediakan kemampuan unduh tanpa memaksa produk lain memilikinya.
public class BukuAudio implements Produk, BisaDiunduh {
    private final String judul;
    private final String penulis;
    private final int harga;
    private final int durasiMenit;

    public BukuAudio(String judul, String penulis, int harga, int durasiMenit) {
        this.judul = judul;
        this.penulis = penulis;
        this.harga = harga;
        this.durasiMenit = durasiMenit;
    }

    @Override
    public String getJudul() { return judul; }

    @Override
    public String getPenulis() { return penulis; }

    @Override
    public int getHarga() { return harga; }

    public int getDurasiMenit() { return durasiMenit; }

    @Override
    public int getHargaAkhir() { return harga * 90 / 100; }

    @Override
    public String getKeterangan() { return durasiMenit + " menit, diskon 10%"; }

    @Override
    public String linkUnduh() {
        String slug = judul.toLowerCase().replace(' ', '-');
        return "https://toko.buku/audio/" + slug;
    }
}
