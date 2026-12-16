package service;

public class BayarTransfer implements MetodePembayaran {
    private String namaBank;
    private String noRekening;

    public BayarTransfer(String namaBank, String noRekening) {
        this.namaBank = namaBank;
        this.noRekening = noRekening;
    }

    @Override
    public boolean prosesBayar(double nominal) {
        if (nominal <= 0) {
            return false;
        }
        System.out.printf("  [Transfer %s - %s] Pembayaran Rp%.0f telah diterima.%n", namaBank, noRekening, nominal);
        return true;
    }

    @Override
    public String getNamaMetode() {
        return "Transfer Bank " + namaBank + " (" + noRekening + ")";
    }
}