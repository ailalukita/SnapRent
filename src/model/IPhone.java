package model;

import service.InspeksiKondisi;

public class IPhone extends Device implements InspeksiKondisi {
    private int storageGB;
    private int batteryHealth;
    private String warna;

    public IPhone(String idDevice, String merk, String seri, double hargaHarian,
                  int storageGB, int batteryHealth, String warna) {
        super(idDevice, merk, seri, hargaHarian);
        this.storageGB = storageGB;
        setBatteryHealth(batteryHealth);
        this.warna = warna;
    }

    public int getStorageGB() {
        return storageGB;
    }

    public int getBatteryHealth() {
        return batteryHealth;
    }

    public void setBatteryHealth(int batteryHealth) {
        if (batteryHealth < 0 || batteryHealth > 100) {
            throw new IllegalArgumentException("Battery Health harus berada di antara 0 - 100%.");
        }
        this.batteryHealth = batteryHealth;
    }

    public String getWarna() {
        return warna;
    }

    @Override
    public double hitungBiayaSewa(int hari) {
        // Kapasitas >= 512GB dikenakan tambahan Rp30.000/hari
        double tambahanStorage = (storageGB >= 512) ? (30000 * hari) : 0;
        return (getHargaHarian() * hari) + tambahanStorage;
    }

    @Override
    public String getSpesifikasiDetail() {
        String status = isTersedia() ? "TERSEDIA" : "DISEWA";
        return String.format("[%s] %s %s | Storage: %dGB | BH: %d%% | Warna: %s | Rp%.0f/hari [%s]",
                getIdDevice(), getMerk(), getSeri(), storageGB, batteryHealth, warna, getHargaHarian(), status);
    }

    @Override
    public double hitungDendaKerusakan(boolean kondisiBaik, String catatan) {
        if (kondisiBaik) {
            return 0;
        }
        // Denda perbaikan fisik/layar/baterai iPhone
        System.out.println("  [Inspeksi iPhone " + getSeri() + "] Kerusakan terdeteksi: " + catatan);
        return 500000;
    }
}