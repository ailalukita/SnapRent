import java.util.Scanner;
import model.Admin;
import model.Device;
import model.Pelanggan;
import model.User;
import pattern.DeviceFactory;
import service.BayarQRIS;
import service.BayarTransfer;
import service.MetodePembayaran;
import service.StrategiTarif;
import service.TarifPaketKonten;
import service.TarifReguler;
import transaction.RentalSystem;
import transaction.TransaksiSewa;

public class MainApp {
    private static RentalSystem rentalSystem = new RentalSystem();
    private static Scanner scanner = new Scanner(System.in);
    private static int counterTrx = 1;

    public static void main(String[] args) {
        // Inisialisasi data awal User (Admin & Pelanggan)
        Admin admin1 = new Admin("ADM-01", "Raka Pratama", "081234567890", "STF-01", "Pagi");
        Pelanggan pelangganDefault = new Pelanggan("PLG-01", "Aila", "089876543210", "3578012345670001", "Surabaya");
        rentalSystem.tambahUser(admin1);
        rentalSystem.tambahUser(pelangganDefault);

        System.out.println("\n=============================================");
        System.out.println("   SNAPRENT - RENTAL KAMERA & IPHONE SYSTEM  ");
        System.out.println("=============================================");

        boolean berjalan = true;
        while (berjalan) {
            System.out.println("\n--- MENU UTAMA ---");
            System.out.println("1. Lihat Katalog Device");
            System.out.println("2. Tambah Unit Baru via Factory ");
            System.out.println("3. Buat Transaksi Sewa ");
            System.out.println("4. Pengembalian & Inspeksi Unit ");
            System.out.println("5. Lihat Daftar User & Riwayat Transaksi");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu [0-5]: ");

            int pilihan = bacaAngka();

            switch (pilihan) {
                case 1:
                    rentalSystem.tampilkanKatalog();
                    break;
                case 2:
                    menuTambahDevice();
                    break;
                case 3:
                    menuBuatTransaksi();
                    break;
                case 4:
                    menuPengembalian();
                    break;
                case 5:
                    tampilkanUserDanTransaksi();
                    break;
                case 0:
                    berjalan = false;
                    System.out.println("Terima kasih telah menggunakan sistem SnapRent!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid. Silakan coba lagi.");
            }
        }
        scanner.close();
    }

    private static void menuTambahDevice() {
        System.out.println("\n--- TAMBAH UNIT DEVICE BARU ---");
        System.out.println("1. Kamera");
        System.out.println("2. iPhone");
        System.out.print("Pilih jenis device: ");
        int jenis = bacaAngka();

        System.out.print("ID Device (misal CAM-03 / IPH-03): ");
        String id = scanner.nextLine();
        System.out.print("Merk: ");
        String merk = scanner.nextLine();
        System.out.print("Seri/Model: ");
        String seri = scanner.nextLine();
        System.out.print("Harga Sewa Harian (Rp): ");
        double harga = bacaDesimal();

        try {
            if (jenis == 1) {
                System.out.print("Tipe Sensor (Full-Frame/APS-C): ");
                String sensor = scanner.nextLine();
                System.out.print("Resolusi (MP): ");
                int mp = bacaAngka();
                System.out.print("Lensa Bawaan: ");
                String lensa = scanner.nextLine();

                Device kameraBaru = DeviceFactory.buatKamera(id, merk, seri, harga, sensor, mp, lensa);
                rentalSystem.tambahDevice(kameraBaru);
                System.out.println("Unit Kamera berhasil ditambahkan ke katalog!");
            } else if (jenis == 2) {
                System.out.print("Kapasitas Storage (GB): ");
                int storage = bacaAngka();
                System.out.print("Battery Health (%): ");
                int bh = bacaAngka();
                System.out.print("Warna: ");
                String warna = scanner.nextLine();

                Device iphoneBaru = DeviceFactory.buatIPhone(id, merk, seri, harga, storage, bh, warna);
                rentalSystem.tambahDevice(iphoneBaru);
                System.out.println("Unit iPhone berhasil ditambahkan ke katalog!");
            } else {
                System.out.println("Jenis device tidak dikenali.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Gagal menambah unit: " + e.getMessage());
        }
    }

    private static void menuBuatTransaksi() {
        System.out.println("\n--- TRANSAKSI PENYEWAAN BARU ---");
        System.out.print("Nama Pelanggan: ");
        String nama = scanner.nextLine();
        System.out.print("No. Telepon: ");
        String noHp = scanner.nextLine();
        System.out.print("NIK KTP: ");
        String nik = scanner.nextLine();
        System.out.print("Alamat: ");
        String alamat = scanner.nextLine();

        Pelanggan penyewa = new Pelanggan("PLG-" + System.currentTimeMillis() % 1000, nama, noHp, nik, alamat);
        rentalSystem.tambahUser(penyewa);

        System.out.print("Durasi Sewa (hari): ");
        int durasi = bacaAngka();
        System.out.print("Nominal Uang Jaminan / Deposit (Rp): ");
        double deposit = bacaDesimal();

        System.out.println("\nPilih Skema Tarif (Strategy Pattern):");
        System.out.println("1. Tarif Reguler (Harga Normal)");
        System.out.println("2. Tarif Paket Konten (Diskon 15% untuk sewa >= 3 hari)");
        System.out.print("Pilihan tarif [1-2]: ");
        int pilihTarif = bacaAngka();
        StrategiTarif strategi = (pilihTarif == 2) ? new TarifPaketKonten(15.0) : new TarifReguler();

        System.out.println("\nPilih Metode Pembayaran:");
        System.out.println("1. QRIS Instan");
        System.out.println("2. Transfer Bank BCA");
        System.out.print("Pilihan pembayaran [1-2]: ");
        int pilihBayar = bacaAngka();
        MetodePembayaran metode = (pilihBayar == 2)
                ? new BayarTransfer("BCA", "8820192837")
                : new BayarQRIS("SNAPRENT-ID");

        String idTrx = String.format("TRX-%03d", counterTrx++);
        try {
            TransaksiSewa trx = new TransaksiSewa(idTrx, penyewa, durasi, deposit, strategi, metode);

            rentalSystem.tampilkanKatalog();
            boolean tambahLagi = true;
            while (tambahLagi) {
                System.out.print("Masukkan ID Device yang ingin disewa (misal CAM-01): ");
                String idDev = scanner.nextLine();
                Device dev = rentalSystem.cariDevice(idDev);

                if (dev == null) {
                    System.out.println("ID Device tidak ditemukan.");
                } else {
                    try {
                        trx.tambahDevice(dev);
                        System.out.println("Berhasil menambahkan: " + dev.getMerk() + " " + dev.getSeri());
                    } catch (IllegalStateException e) {
                        System.out.println("Peringatan: " + e.getMessage());
                    }
                }

                System.out.print("Tambah unit lain dalam transaksi ini? (y/n): ");
                String lanjut = scanner.nextLine();
                tambahLagi = lanjut.equalsIgnoreCase("y");
            }

            rentalSystem.buatTransaksi(trx);
        } catch (IllegalArgumentException e) {
            System.out.println("Gagal membuat transaksi: " + e.getMessage());
        }
    }

    private static void menuPengembalian() {
        System.out.println("\n--- PENGEMBALIAN & INSPEKSI UNIT ---");
        System.out.print("Masukkan ID Transaksi (misal TRX-001): ");
        String idTrx = scanner.nextLine();

        System.out.print("Jumlah hari keterlambatan (0 jika tepat waktu): ");
        int telat = bacaAngka();

        System.out.print("Apakah kondisi fisik semua unit aman? (y/n): ");
        boolean aman = scanner.nextLine().equalsIgnoreCase("y");

        String catatan = "Kondisi mulus & lengkap";
        if (!aman) {
            System.out.print("Masukkan catatan kerusakan (misal: Lensa berjamur / Layar retak): ");
            catatan = scanner.nextLine();
        }

        rentalSystem.prosesKembali(idTrx, telat, aman, catatan);
    }

    private static void tampilkanUserDanTransaksi() {
        System.out.println("\n--- DAFTAR USER TERDAFTAR ---");
        for (User u : rentalSystem.getDaftarUser()) {
            System.out.println("- [" + u.getIdUser() + "] " + u.getNama() + " | " + u.tampilkanRole());
        }

        System.out.println("\n--- RIWAYAT TRANSAKSI ---");
        if (rentalSystem.getDaftarTransaksi().isEmpty()) {
            System.out.println("Belum ada transaksi.");
        } else {
            for (TransaksiSewa t : rentalSystem.getDaftarTransaksi()) {
                String status = t.isSudahSelesai() ? "SELESAI" : "AKTIF DISEWA";
                System.out.println("- [" + t.getIdTransaksi() + "] Penyewa: " + t.getPelanggan().getNama()
                        + " | Jumlah Unit: " + t.getDaftarDevice().size() + " | Status: " + status);
            }
        }
    }

    private static int bacaAngka() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Input harus berupa angka, ulangi: ");
            }
        }
    }

    private static double bacaDesimal() {
        while (true) {
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Input harus berupa nominal angka, ulangi: ");
            }
        }
    }
}