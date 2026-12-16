package pattern;

import model.IPhone;
import model.Kamera;

public class DeviceFactory {
    public static Kamera buatKamera(String id, String merk, String seri, double harga,
                                    String sensor, int mp, String lensa) {
        return new Kamera(id, merk, seri, harga, sensor, mp, lensa);
    }

    public static IPhone buatIPhone(String id, String merk, String seri, double harga,
                                    int storage, int bh, String warna) {
        return new IPhone(id, merk, seri, harga, storage, bh, warna);
    }
}