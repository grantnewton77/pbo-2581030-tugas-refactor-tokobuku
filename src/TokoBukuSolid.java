public class TokoBukuSolid {
    public static void main(String[] args) {
        StrukPrinter printer = new StrukPrinter();
        PenyimpanRiwayat riwayat = new FileRiwayat();
        PengirimNotifikasi notifikasi = new EmailSender();

        LayananCheckout layananCheckout = new LayananCheckout(printer, riwayat, notifikasi);
        Keranjang keranjang = new Keranjang();

        keranjang.tambah(new BukuCetak("Pemrograman Java", "John Doe", 120000, 750));
        keranjang.tambah(new BukuCetak("Algoritma Dasar", "Jane Smith", 95000, 400));
        keranjang.tambah(new BukuDigital("Belajar OOP", "Ani Wijaya", 80000, 12.5));
        keranjang.tambah(new BukuAudio("Kisah Programmer", "Budi Santoso", 60000, 240));

        MetodeBayar metode = new BayarEWallet();
        layananCheckout.prosesCheckout("Sari", "sari@mail.com", keranjang, metode);
    }
}