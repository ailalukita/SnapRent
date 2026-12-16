package transaction;

import java.util.ArrayList;
import java.util.List;
import model.Device;
import model.Pelanggan;
import service.MetodePembayaran;
import service.StrategiTarif;

public class TransaksiSewa {
    private String idTransaksi;
    private Pelanggan pelanggan;
    private List<Device> daftarDevice;
    private int durasiHari;
    private double deposit;
    private double totalTagihan;
    private boolean sudahSelesai;
    private DetailInspeksi detailInspeksi;
    private StrategiTarif strategiTarif;
    private MetodePembayaran metodeBayar;

    public TransaksiSewa(String idTransaksi, Pelanggan pelanggan, int durasiHari,
                         double deposit, StrategiTarif strategiTarif, MetodePembayaran metodeBayar) {
        if (durasiHari <= 0) {
            throw new IllegalArgumentException("Durasi sewa minimal 1 hari.");
        }
        this.idTransaksi = idTransaksi;
        this.pelanggan = pelanggan;
        this.daftarDevice = new ArrayList<>();
        this.durasiHari = durasiHari;
        this.deposit = deposit;
        this.strategiTarif = strategiTarif;
        this.metodeBayar = metodeBayar;
        this.sudahSelesai = false;
        // Composition: DetailInspeksi diciptakan langsung di dalam siklus TransaksiSewa
        this.detailInspeksi = new DetailInspeksi();
    }

    public String getIdTransaksi() {
        return idTransaksi;
    }

    public Pelanggan getPelanggan() {
        return pelanggan;
    }

    public List<Device> getDaftarDevice() {
        return daftarDevice;
    }

    public boolean isSudahSelesai() {
        return sudahSelesai;
    }

    public void tambahDevice(Device device) {
        if (!device.isTersedia()) {
            throw new IllegalStateException("Unit " + device.getSeri() + " sedang disewa pelanggan lain.");
        }
        daftarDevice.add(device);
    }

    public double hitungTotalAwal() {
        double subtotal = 0;
        // Polymorphism (Dynamic Dispatch): memanggil hitungBiayaSewa() sesuai subclass aktual
        for (Device d : daftarDevice) {
            subtotal += d.hitungBiayaSewa(durasiHari);
        }
        double tarifSetelahStrategi = strategiTarif.hitungTarifAkhir(subtotal, durasiHari);
        this.totalTagihan = tarifSetelahStrategi + deposit;
        return this.totalTagihan;
    }

    public boolean eksekusiPembayaran() {
        if (daftarDevice.isEmpty()) {
            System.out.println("Transaksi gagal: belum ada unit yang dipilih.");
            return false;
        }
        double total = hitungTotalAwal();
        System.out.println("\n--- RINCIAN PEMBAYARAN [" + idTransaksi + "] ---");
        System.out.println("Penyewa  : " + pelanggan.getNama() + " (" + pelanggan.tampilkanRole() + ")");
        System.out.println("Durasi   : " + durasiHari + " hari");
        System.out.println("Strategi : " + strategiTarif.getNamaStrategi());
        System.out.printf("Deposit  : Rp%.0f%n", deposit);
        System.out.printf("Total    : Rp%.0f%n", total);

        boolean lunas = metodeBayar.prosesBayar(total);
        if (lunas) {
            for (Device d : daftarDevice) {
                d.setTersedia(false);
            }
        }
        return lunas;
    }

    public double prosesPengembalian(int hariTelat, boolean kondisiAman, String catatan) {
        if (sudahSelesai) {
            System.out.println("Transaksi " + idTransaksi + " sudah diselesaikan sebelumnya.");
            return 0;
        }
        double denda = detailInspeksi.prosesInspeksi(daftarDevice, hariTelat, kondisiAman, catatan);
        for (Device d : daftarDevice) {
            d.setTersedia(true);
        }
        this.sudahSelesai = true;

        double sisaDeposit = deposit - denda;
        System.out.println("\n--- BERITA ACARA PENGEMBALIAN [" + idTransaksi + "] ---");
        System.out.println(detailInspeksi.getRingkasanInspeksi());
        if (sisaDeposit >= 0) {
            System.out.printf("Sisa Deposit dikembalikan ke pelanggan: Rp%.0f%n", sisaDeposit);
        } else {
            System.out.printf("Deposit habis terpotong! Pelanggan wajib melunasi kekurangan denda: Rp%.0f%n", Math.abs(sisaDeposit));
        }
        return denda;
    }
}