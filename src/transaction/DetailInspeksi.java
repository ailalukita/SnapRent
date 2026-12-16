package transaction;

import java.util.List;
import model.Device;
import service.InspeksiKondisi;

public class DetailInspeksi {
    private int hariTerlambat;
    private boolean kondisiFisikAman;
    private String catatanAdmin;
    private double totalDenda;

    public DetailInspeksi() {
        this.hariTerlambat = 0;
        this.kondisiFisikAman = true;
        this.catatanAdmin = "Belum dilakukan inspeksi";
        this.totalDenda = 0;
    }

    public double prosesInspeksi(List<Device> devices, int telat, boolean aman, String catatan) {
        this.hariTerlambat = Math.max(0, telat);
        this.kondisiFisikAman = aman;
        this.catatanAdmin = catatan;

        double dendaTelat = this.hariTerlambat * 150000;
        double dendaRusak = 0;

        for (Device d : devices) {
            if (d instanceof InspeksiKondisi) {
                InspeksiKondisi itemInspeksi = (InspeksiKondisi) d;
                dendaRusak += itemInspeksi.hitungDendaKerusakan(aman, catatan);
            }
        }

        this.totalDenda = dendaTelat + dendaRusak;
        return this.totalDenda;
    }

    public double getTotalDenda() {
        return totalDenda;
    }

    public String getRingkasanInspeksi() {
        return String.format("Telat: %d hari | Kondisi Aman: %s | Catatan: %s | Total Denda: Rp%.0f",
                hariTerlambat, (kondisiFisikAman ? "Ya" : "Tidak"), catatanAdmin, totalDenda);
    }
}