package service;

public interface MetodePembayaran {
    boolean prosesBayar(double nominal);
    String getNamaMetode();
}