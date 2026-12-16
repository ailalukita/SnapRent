package service;

public interface StrategiTarif {
    double hitungTarifAkhir(double subtotal, int durasiHari);
    String getNamaStrategi();
}