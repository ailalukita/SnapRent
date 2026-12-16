# SnapRent — Sistem Penyewaan Kamera & iPhone

Proyek Ujian Akhir Semester (UAS) mata kuliah **Pemrograman Berbasis Objek (PBO)** yang mengimplementasikan sistem manajemen penyewaan device berupa kamera  dan iPhone berbasis konsol (*Command Line Interface*) menggunakan bahasa pemrograman Java.

---

# Deskripsi Tugas & Solusi yang Dikembangkan

Dalam proyek akhir ini, diminta untuk merancang dan membangun aplikasi berbasis PBO yang mensimulasikan alur bisnis nyata dengan menerapkan minimal 10 kelas, relasi antar-kelas (*inheritance*, *realization*, *composition*, *aggregation*, *association*, dan *dependency*), koleksi dinamis, validasi berbasis *exception*, serta *design pattern*.

Sebagai solusi, dikembangkan **SnapRent** yang mendigitalisasi tiga proses bisnis utama operasional rental perangkat:
1. **Manajemen Inventaris (Alur 1):** Menampilkan katalog perangkat beserta spesifikasi teknis dan status ketersediaan (`TERSEDIA` / `DISEWA`), serta menambahkan unit baru (`Kamera` atau `IPhone`) ke dalam sistem melalui `DeviceFactory`.
2. **Transaksi Penyewaan & Pembayaran (Alur 2):** Mencatat data penyewa, mendukung pemilihan lebih dari satu unit perangkat dalam satu kode transaksi (`TRX-XXX`), menghitung total tagihan berdasarkan durasi sewa, komponen biaya spesifik perangkat, pilihan skema tarif (`Reguler` atau `Paket Konten` diskon 15%), serta uang jaminan (*deposit*), lalu memverifikasi pembayaran melalui `QRIS` atau `Transfer Bank`.
3. **Pengembalian & Inspeksi Kondisi (Alur 3):** Memeriksa keterlambatan pengembalian (denda Rp150.000/hari) dan kondisi fisik unit (denda kerusakan kamera Rp350.000 dan iPhone Rp500.000), memulihkan status unit menjadi tersedia, serta menghitung sisa pengembalian deposit atau selisih kekurangan denda.

---

# Arsitektur & Struktur Package

Sistem diorganisasikan ke dalam **5 package** yang terdiri dari **18 komponen** (15 *class* termasuk 2 *abstract class*, serta 3 *interface*):

```text
src/
├── MainApp.java                  # Entry point aplikasi & antarmuka menu CLI
├── model/
│   ├── User.java                 # Abstract superclass pengguna sistem
│   ├── Admin.java                # Subclass petugas operasional
│   ├── Pelanggan.java            # Subclass penyewa perangkat
│   ├── Device.java               # Abstract superclass perangkat sewaan
│   ├── Kamera.java               # Subclass unit kamera + inspeksi kondisi
│   └── IPhone.java               # Subclass unit iPhone + inspeksi kondisi
├── pattern/
│   └── DeviceFactory.java        # Factory Pattern untuk instansiasi perangkat
├── service/
│   ├── InspeksiKondisi.java      # Interface aturan denda kerusakan fisik
│   ├── StrategiTarif.java        # Interface Strategy Pattern skema tarif
│   ├── TarifReguler.java         # Implementasi tarif sewa normal
│   ├── TarifPaketKonten.java     # Implementasi diskon 15% (sewa >= 3 hari)
│   ├── MetodePembayaran.java     # Interface Strategy Pattern kanal pembayaran
│   ├── BayarQRIS.java            # Implementasi pembayaran instan QRIS
│   └── BayarTransfer.java        # Implementasi pembayaran transfer bank
└── transaction/
    ├── DetailInspeksi.java       # Kalkulasi denda keterlambatan & kerusakan
    ├── TransaksiSewa.java        # Pengelola siklus transaksi penyewaan
    └── RentalSystem.java         # Pengelola koleksi inventaris, user, & transaksi