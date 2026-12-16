package model;

public class Admin extends User {
    private String kodeStaff;
    private String shift;

    public Admin(String idUser, String nama, String noTelepon, String kodeStaff, String shift) {
        super(idUser, nama, noTelepon);
        this.kodeStaff = kodeStaff;
        this.shift = shift;
    }

    public String getKodeStaff() {
        return kodeStaff;
    }

    public String getShift() {
        return shift;
    }

    @Override
    public String tampilkanRole() {
        return "Admin Staff [" + kodeStaff + "] - Shift " + shift;
    }
}