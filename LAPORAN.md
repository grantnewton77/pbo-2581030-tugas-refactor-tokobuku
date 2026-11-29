# Laporan Refactoring SOLID - Toko Buku

## 1. Single Responsibility Principle (SRP)
* **Kutipan kode awal:**
  `class Toko { ArrayList<Buku> keranjang = new ArrayList<>(); EmailSender email = new EmailSender(); FileRiwayat riwayat = new FileRiwayat(); void tambah(Buku buku) { ... } int hitungOngkir(Buku b) { ... } int hargaAkhir(Buku b) { ... } void checkout(...) { ... } }`
* **Masalah:** Class `Toko` memikul terlalu banyak tanggung jawab sekaligus dalam satu tempat, mulai dari menyimpan item belanja, menghitung ongkos kirim, menghitung diskon buku dan pembayaran, hingga memformat dan mencetak struk. Akibatnya, setiap perubahan pada satu aspek (misalnya format tampilan struk atau aturan keranjang) mengharuskan modifikasi pada class `Toko` dan berisiko merusak logika lainnya.
* **Solusi refactor:** Tanggung jawab dipisah ke dalam beberapa class yang masing-masing memiliki satu alasan untuk berubah, yaitu `Keranjang` (mengelola daftar buku, subtotal, total berat, dan daftar link unduh), `StrukPrinter` (mengatur format dan pencetakan struk), serta `LayananCheckout` (mengatur alur proses transaksi checkout).

## 2. Open/Closed Principle (OCP)
* **Kutipan kode awal:**
  `int hargaAkhir(Buku b) { switch (b.jenis) { case "CETAK": return b.getHarga() + hitungOngkir(b); case "DIGITAL": return b.getHarga() * 80 / 100; case "AUDIO": return b.getHarga() * 90 / 100; default: return b.getHarga(); } }` dan `int totalBayar(String metode, int totalBelanja) { if (metode.equals("TUNAI")) ... else if (metode.equals("TRANSFER")) ... else if (metode.equals("EWALLET")) ... }`
* **Masalah:** Perhitungan harga buku dan biaya metode pembayaran bergantung pada percabangan `switch` dan `if-else` berbasis string (`jenis` dan `metode`). Setiap kali toko ingin menambah jenis produk baru atau metode pembayaran baru, kode pada method yang sudah berjalan harus dibuka dan dimodifikasi secara langsung.
* **Solusi refactor:** Membuat `abstract class Buku` dengan method abstrak `hitungHargaAkhir()` dan `getKeterangan()` yang di-override oleh masing-masing jenis buku, serta membuat `interface MetodeBayar` yang diimplementasikan oleh class `BayarTunai`, `BayarTransfer`, dan `BayarEWallet`.

## 3. Liskov Substitution Principle (LSP)
* **Kutipan kode awal:**
  `public int getBeratGram() { if (!jenis.equals("CETAK")) { throw new UnsupportedOperationException(judul + " tidak punya berat"); } return beratGram; }` serta `throw new UnsupportedOperationException(judul + " tidak bisa diunduh");` pada `linkUnduh()`.
* **Masalah:** Seluruh jenis buku direpresentasikan oleh satu class `Buku` sehingga objek buku digital maupun audio dipaksa memiliki method yang tidak sesuai dengan sifatnya. Pemanggilan method yang tidak didukung tersebut menghasilkan `UnsupportedOperationException` saat program berjalan, sehingga objek tidak dapat disubstitusikan secara aman.
* **Solusi refactor:** Menghilangkan seluruh `UnsupportedOperationException` serta atribut `jenis`, lalu memecah `Buku` menjadi `BukuCetak`, `BukuDigital`, dan `BukuAudio` agar setiap subclass hanya mendefinisikan atribut dan perilaku yang valid bagi jenisnya masing-masing.

## 4. Interface Segregation Principle (ISP)
* **Kutipan kode awal:**
  `interface Produk { String getJudul(); String getPenulis(); int getHarga(); int getBeratGram(); String linkUnduh(); int getDurasiMenit(); }`
* **Masalah:** `interface Produk` dirancang terlalu gemuk (*fat interface*) karena menggabungkan seluruh method spesifik dari berbagai jenis produk ke dalam satu kontrak. Class yang mengimplementasikan interface ini terpaksa menyediakan implementasi untuk method yang sebenarnya tidak dibutuhkan.
* **Solusi refactor:** Memisahkan perilaku spesifik produk menjadi dua *role interface* yang ringkas dan terfokus, yaitu `BisaDikirim` (diimplementasikan hanya oleh `BukuCetak`) dan `BisaDiunduh` (diimplementasikan oleh `BukuDigital` dan `BukuAudio`).

## 5. Dependency Inversion Principle (DIP)
* **Kutipan kode awal:**
  `class Toko { ArrayList<Buku> keranjang = new ArrayList<>(); EmailSender email = new EmailSender(); FileRiwayat riwayat = new FileRiwayat(); ... }`
* **Masalah:** Class tingkat tinggi (`Toko`) menciptakan sendiri objek dependensi tingkat rendah (`EmailSender` dan `FileRiwayat`) menggunakan operator `new` di dalam class-nya. Hal ini membuat `Toko` terikat erat pada implementasi konkret sehingga sulit diganti (misalnya mengganti email ke WhatsApp atau file teks ke database) maupun diuji secara terpisah.
* **Solusi refactor:** Membuat abstraksi berupa `interface PengirimNotifikasi` (diimplementasikan `EmailSender`) dan `interface PenyimpanRiwayat` (diimplementasikan `FileRiwayat`), lalu menyuntikkan dependensi tersebut lewat constructor pada `LayananCheckout` (*constructor injection*). Seluruh instansiasi objek (`new`) dipusatkan hanya di method `main` pada class `TokoBukuSolid`.

## Bagian yang Tidak Perlu Diberi Abstraksi (YAGNI / KISS)
Class `Keranjang` dan `StrukPrinter` tidak dibuatkan interface karena pada kebutuhan sistem saat ini hanya terdapat satu mekanisme pengelolaan keranjang belanja di memori dan satu format pencetakan struk ke konsol. Menambahkan abstraksi seperti `IKeranjang` atau `IStrukPrinter` ketika belum ada variasi implementasi lain hanya akan menambah jumlah berkas dan kompleksitas kode tanpa memberikan manfaat nyata (*You Aren't Gonna Need It* / *Keep It Simple, Stupid*).