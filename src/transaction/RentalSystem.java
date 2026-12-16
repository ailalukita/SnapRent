package transaction;

import java.util.ArrayList;
import java.util.List;
import model.Device;
import model.User;
import pattern.DeviceFactory;

public class RentalSystem {
    private List<Device> inventaris;
    private List<User> daftarUser;
    private List<TransaksiSewa> daftarTransaksi;

    public RentalSystem() {
        this.inventaris = new ArrayList<>();
        this.daftarUser = new ArrayList<>();
        this.daftarTransaksi = new ArrayList<>();
        inisialisasiDataAwal();
    }

    private void inisialisasiDataAwal() {
        // Menggunakan DeviceFactory (Dependency + Factory Pattern)
        tambahDevice(DeviceFactory.buatKamera("CAM-01", "Sony", "Alpha A7 III", 250000, "Full-Frame", 24, "FE 28-70mm"));
        tambahDevice(DeviceFactory.buatKamera("CAM-02", "Canon", "EOS R6 Mark II", 300000, "Full-Frame", 24, "RF 24-105mm"));
        tambahDevice(DeviceFactory.buatIPhone("IPH-01", "Apple", "iPhone 15 Pro", 220000, 256, 98, "Natural Titanium"));
        tambahDevice(DeviceFactory.buatIPhone("IPH-02", "Apple", "iPhone 14 Pro Max", 200000, 512, 95, "Deep Purple"));
    }

    public void tambahDevice(Device device) {
        inventaris.add(device);
    }

    public void tambahUser(User user) {
        daftarUser.add(user);
    }

    public List<User> getDaftarUser() {
        return daftarUser;
    }

    public List<TransaksiSewa> getDaftarTransaksi() {
        return daftarTransaksi;
    }

    public Device cariDevice(String idDevice) {
        for (Device d : inventaris) {
            if (d.getIdDevice().equalsIgnoreCase(idDevice)) {
                return d;
            }
        }
        return null;
    }

    public TransaksiSewa cariTransaksi(String idTransaksi) {
        for (TransaksiSewa trx : daftarTransaksi) {
            if (trx.getIdTransaksi().equalsIgnoreCase(idTransaksi)) {
                return trx;
            }
        }
        return null;
    }

    public void tampilkanKatalog() {
        System.out.println("\n==================== KATALOG DEVICE SNAPRENT ====================");
        if (inventaris.isEmpty()) {
            System.out.println("Belum ada unit terdaftar.");
            return;
        }
        // Dynamic Dispatch: setiap objek mencetak detail sesuai class aslinya (Kamera / IPhone)
        for (Device d : inventaris) {
            System.out.println(d.getSpesifikasiDetail());
        }
        System.out.println("=================================================================");
    }

    public void buatTransaksi(TransaksiSewa trx) {
        if (trx.eksekusiPembayaran()) {
            daftarTransaksi.add(trx);
            System.out.println("Transaksi " + trx.getIdTransaksi() + " berhasil dicatat!");
        }
    }

    public void prosesKembali(String idTransaksi, int telat, boolean aman, String catatan) {
        TransaksiSewa trx = cariTransaksi(idTransaksi);
        if (trx == null) {
            System.out.println("ID Transaksi tidak ditemukan.");
            return;
        }
        trx.prosesPengembalian(telat, aman, catatan);
    }
}