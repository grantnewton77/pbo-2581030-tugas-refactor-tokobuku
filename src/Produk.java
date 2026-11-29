// Perbaikan OCP: kontrak umum produk; jenis produk baru dapat ditambahkan
// dengan implementasi interface ini tanpa mengubah proses checkout.
public interface Produk {
    String getJudul();
    String getPenulis();
    int getHarga();
    int getHargaAkhir();
    String getKeterangan();
}
