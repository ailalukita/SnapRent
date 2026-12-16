package service;

public class BayarQRIS implements MetodePembayaran {
    private String kodeMerchant;

    public BayarQRIS(String kodeMerchant) {
        this.kodeMerchant = kodeMerchant;
    }

    @Override
    public boolean prosesBayar(double nominal) {
        if (nominal <= 0) {
            return false;
        }
        System.out.printf("  [QRIS - %s] Pembayaran Rp%.0f berhasil diverifikasi instan.%n", kodeMerchant, nominal);
        return true;
    }

    @Override
    public String getNamaMetode() {
        return "QRIS (" + kodeMerchant + ")";
    }
}