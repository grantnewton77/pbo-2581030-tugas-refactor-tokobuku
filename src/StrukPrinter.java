public class StrukPrinter {
    public void cetak(String pelanggan, Keranjang keranjang, MetodeBayar metodeBayar, int subtotal, int totalBayar) {
        System.out.println("================ STRUK =================");
        System.out.println("Pelanggan : " + pelanggan);
        for (Buku b : keranjang.getDaftarBuku()) {
            System.out.println(b.getJudul() + " (" + b.getPenulis() + ")");
            System.out.println("  Harga       : " + formatRupiah(b.getHarga()));
            System.out.println("  Keterangan  : " + b.getKeterangan());
            System.out.println("  Harga akhir : " + formatRupiah(b.hitungHargaAkhir()));
        }
        System.out.println("-----------------------------------------");
        System.out.println("Total belanja : " + formatRupiah(subtotal));
        System.out.println("Metode bayar  : " + metodeBayar.getNamaMetode());
        System.out.println("Total bayar   : " + formatRupiah(totalBayar));
        System.out.println("Berat kiriman : " + keranjang.hitungTotalBerat() + " gram");
        System.out.println("-------------- LINK UNDUH ---------------");
        for (String link : keranjang.getDaftarLinkUnduh()) {
            System.out.println(link);
        }
        System.out.println("-----------------------------------------");
    }

    public String formatRupiah(int angka) {
        return String.format("Rp%,d", angka).replace(',', '.');
    }
}