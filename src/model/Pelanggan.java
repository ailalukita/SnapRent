package model;

public class Pelanggan extends User {
    private String nikKtp;
    private String alamat;
    private boolean terverifikasi;

    public Pelanggan(String idUser, String nama, String noTelepon, String nikKtp, String alamat) {
        super(idUser, nama, noTelepon);
        this.nikKtp = nikKtp;
        this.alamat = alamat;
        this.terverifikasi = true;
    }

    public String getNikKtp() {
        return nikKtp;
    }

    public String getAlamat() {
        return alamat;
    }

    public boolean isTerverifikasi() {
        return terverifikasi;
    }

    public void setTerverifikasi(boolean terverifikasi) {
        this.terverifikasi = terverifikasi;
    }

    @Override
    public String tampilkanRole() {
        String status = terverifikasi ? "Terverifikasi" : "Belum Verifikasi";
        return "Pelanggan (" + status + ") - NIK: " + nikKtp;
    }
}