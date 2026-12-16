package service;

public class TarifPaketKonten implements StrategiTarif {
    private double diskonPersen;

    public TarifPaketKonten(double diskonPersen) {
        if (diskonPersen < 0 || diskonPersen > 100) {
            throw new IllegalArgumentException("Diskon harus berada di antara 0 - 100%.");
        }
        this.diskonPersen = diskonPersen;
    }

    @Override
    public double hitungTarifAkhir(double subtotal, int durasiHari) {
        // Potongan paket aktif jika durasi sewa minimal 3 hari
        if (durasiHari >= 3) {
            double potongan = subtotal * (diskonPersen / 100.0);
            return subtotal - potongan;
        }
        return subtotal;
    }

    @Override
    public String getNamaStrategi() {
        return String.format("Tarif Paket Konten (Diskon %.0f%% min. 3 hari)", diskonPersen);
    }
}