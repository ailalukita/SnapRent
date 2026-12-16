package model;

public abstract class Device {
    private String idDevice;
    private String merk;
    private String seri;
    private double hargaHarian;
    private boolean tersedia;

    public Device(String idDevice, String merk, String seri, double hargaHarian) {
        this.idDevice = idDevice;
        this.merk = merk;
        this.seri = seri;
        setHargaHarian(hargaHarian);
        this.tersedia = true;
    }

    public String getIdDevice() {
        return idDevice;
    }

    public String getMerk() {
        return merk;
    }

    public String getSeri() {
        return seri;
    }

    public double getHargaHarian() {
        return hargaHarian;
    }

    public void setHargaHarian(double hargaHarian) {
        if (hargaHarian <= 0) {
            throw new IllegalArgumentException("Harga sewa harian harus lebih dari 0.");
        }
        this.hargaHarian = hargaHarian;
    }

    public boolean isTersedia() {
        return tersedia;
    }

    public void setTersedia(boolean tersedia) {
        this.tersedia = tersedia;
    }

    public abstract double hitungBiayaSewa(int hari);

    public abstract String getSpesifikasiDetail();
}