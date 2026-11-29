import java.util.ArrayList;

// ======================================================================
// TokoBukuKotor.java - program ini BERJALAN BENAR, tapi desainnya buruk.
// Tugas Anda: refactor sampai memenuhi SOLID, dengan keluaran yang
// SAMA PERSIS seperti sebelum di-refactor.
// ======================================================================

interface Produk {
    String getJudul();
    String getPenulis();
    int getHarga();
    int getBeratGram();       // hanya masuk akal untuk buku cetak
    String linkUnduh();       // hanya masuk akal untuk buku digital & audio
    int getDurasiMenit();     // hanya masuk akal untuk buku audio
}

class Buku implements Produk {
    String jenis;             // "CETAK", "DIGITAL", atau "AUDIO"
    String judul;
    String penulis;
    int harga;
    int beratGram;
    double ukuranMB;
    int durasiMenit;

    Buku(String jenis, String judul, String penulis, int harga,
         int beratGram, double ukuranMB, int durasiMenit) {
        this.jenis = jenis;
        this.judul = judul;
        this.penulis = penulis;
        this.harga = harga;
        this.beratGram = beratGram;
        this.ukuranMB = ukuranMB;
        this.durasiMenit = durasiMenit;
    }

    public String getJudul() { return judul; }
    public String getPenulis() { return penulis; }
    public int getHarga() { return harga; }

    public int getBeratGram() {
        if (!jenis.equals("CETAK")) {
            throw new UnsupportedOperationException(judul + " tidak punya berat");
        }
        return beratGram;
    }

    public String linkUnduh() {
        String slug = judul.toLowerCase().replace(' ', '-');
        if (jenis.equals("DIGITAL")) {
            return "https://toko.buku/ebook/" + slug;
        } else if (jenis.equals("AUDIO")) {
            return "https://toko.buku/audio/" + slug;
        }
        throw new UnsupportedOperationException(judul + " tidak bisa diunduh");
    }

    public int getDurasiMenit() {
        if (!jenis.equals("AUDIO")) {
            throw new UnsupportedOperationException(judul + " bukan buku audio");
        }
        return durasiMenit;
    }
}

class EmailSender {
    void kirim(String alamat, String isi) {
        System.out.println("[EMAIL " + alamat + "] " + isi);
    }
}

class FileRiwayat {
    void simpan(String baris) {
        System.out.println("[FILE riwayat.txt] " + baris);
    }
}

class Toko {
    ArrayList<Buku> keranjang = new ArrayList<>();
    EmailSender email = new EmailSender();
    FileRiwayat riwayat = new FileRiwayat();

    void tambah(Buku buku) {
        keranjang.add(buku);
    }

    int hitungOngkir(Buku b) {
        int kelipatan = (b.getBeratGram() + 499) / 500;
        return kelipatan * 5000;
    }

    int hargaAkhir(Buku b) {
        switch (b.jenis) {
            case "CETAK":
                return b.getHarga() + hitungOngkir(b);