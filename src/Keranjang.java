import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Keranjang {
    private final List<Buku> daftarBuku = new ArrayList<>();
    private final List<BisaDikirim> daftarKirim = new ArrayList<>();
    private final List<BisaDiunduh> daftarUnduh = new ArrayList<>();

    public void tambah(Buku buku) {
        daftarBuku.add(buku);
    }

    public void tambah(BukuCetak buku) {
        daftarBuku.add(buku);
        daftarKirim.add(buku);
    }

    public void tambah(BukuDigital buku) {
        daftarBuku.add(buku);
        daftarUnduh.add(buku);
    }

    public void tambah(BukuAudio buku) {
        daftarBuku.add(buku);
        daftarUnduh.add(buku);
    }

    public List<Buku> getDaftarBuku() {
        return Collections.unmodifiableList(daftarBuku);
    }

    public int hitungSubtotal() {
        int total = 0;
        for (Buku b : daftarBuku) {
            total += b.hitungHargaAkhir();
        }
        return total;
    }

    public int hitungTotalBerat() {
        int totalBerat = 0;
        for (BisaDikirim item : daftarKirim) {
            totalBerat += item.getBeratGram();
        }
        return totalBerat;
    }

    public List<String> getDaftarLinkUnduh() {
        List<String> links = new ArrayList<>();
        for (BisaDiunduh item : daftarUnduh) {
            links.add(item.linkUnduh());
        }
        return links;
    }

    public int getJumlahItem() {
        return daftarBuku.size();
    }

    public void kosongkan() {
        daftarBuku.clear();
        daftarKirim.clear();
        daftarUnduh.clear();
    }
}