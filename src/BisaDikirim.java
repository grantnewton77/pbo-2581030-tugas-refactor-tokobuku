// Perbaikan ISP: hanya produk yang memang dapat dikirim mengimplementasikan
// interface ini. Produk digital/audio tidak dipaksa memiliki berat kiriman.
public interface BisaDikirim {
    int getBeratGram();
}

