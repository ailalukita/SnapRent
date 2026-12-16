package model;

import service.InspeksiKondisi;

public class Kamera extends Device implements InspeksiKondisi {
    private String tipeSensor;
    private int resolusiMP;
    private String lensaBawaan;

    public Kamera(String idDevice, String merk, String seri, double hargaHarian,
                  String tipeSensor, int resolusiMP, String lensaBawaan) {
        super(idDevice, merk, seri, hargaHarian);
        this.tipeSensor = tipeSensor;
        this.resolusiMP = resolusiMP;
        this.lensaBawaan = lensaBawaan;
    }

    public String getTipeSensor() {
        return tipeSensor;
    }

    public int getResolusiMP() {
        return resolusiMP;
    }

    public String getLensaBawaan() {
        return lensaBawaan;
    }

    @Override
    public double hitungBiayaSewa(int hari) {
        // Tarif harian ditambah biaya perawatan/asuransi lensa Rp25.000/hari
        double biayaAsuransiLensa = 25000 * hari;
        return (getHargaHarian() * hari) + biayaAsuransiLensa;
    }

    @Override
    public String getSpesifikasiDetail() {
        String status = isTersedia() ? "TERSEDIA" : "DISEWA";
        return String.format("[%s] %s %s | Sensor: %s (%d MP) | Lensa: %s | Rp%.0f/hari [%s]",
                getIdDevice(), getMerk(), getSeri(), tipeSensor, resolusiMP, lensaBawaan, getHargaHarian(), status);
    }

    @Override
    public double hitungDendaKerusakan(boolean kondisiBaik, String catatan) {
        if (kondisiBaik) {
            return 0;
        }
        // Denda pembersihan jamur/servis optik lensa kamera
        System.out.println("  [Inspeksi Kamera " + getSeri() + "] Kerusakan terdeteksi: " + catatan);
        return 350000;
    }
}