public class BukuAudio extends Buku implements BisaDiunduh {
    private int durasiMenit;

    public BukuAudio(String judul, String penulis, int harga, int durasiMenit) {
        super(judul, penulis, harga);
        this.durasiMenit = durasiMenit;
    }

    public int getDurasiMenit() {
        return durasiMenit;
    }

    @Override
    public String linkUnduh() {
        String slug = judul.toLowerCase().replace(' ', '-');
        return "https://toko.buku/audio/" + slug;
    }

    @Override
    public int hitungHargaAkhir() {
        return harga * 90 / 100;
    }

    @Override
    public String getKeterangan() {
        return durasiMenit + " menit, diskon 10%";
    }
}