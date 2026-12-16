package service;

public class TarifReguler implements StrategiTarif {
    @Override
    public double hitungTarifAkhir(double subtotal, int durasiHari) {
        return subtotal;
    }

    @Override
    public String getNamaStrategi() {
        return "Tarif Reguler (Normal)";
    }
}