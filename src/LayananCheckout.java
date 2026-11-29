public class LayananCheckout {
    private final StrukPrinter printer;
    private final PenyimpanRiwayat riwayat;
    private final PengirimNotifikasi notifikasi;

    public LayananCheckout(StrukPrinter printer, PenyimpanRiwayat riwayat, PengirimNotifikasi notifikasi) {
        this.printer = printer;
        this.riwayat = riwayat;
        this.notifikasi = notifikasi;
    }

    public void prosesCheckout(String pelanggan, String alamatEmail, Keranjang keranjang, MetodeBayar metodeBayar) {
        int total = keranjang.hitungSubtotal();
        int bayar = metodeBayar.hitungTotalBayar(total);

        printer.cetak(pelanggan, keranjang, metodeBayar, total, bayar);

        String nominalFormatted = printer.formatRupiah(bayar);
        riwayat.simpan(pelanggan + ";" + keranjang.getJumlahItem() + " buku;" + nominalFormatted);
        notifikasi.kirim(alamatEmail, "Terima kasih " + pelanggan + ", total bayar " + nominalFormatted);

        keranjang.kosongkan();
    }
}