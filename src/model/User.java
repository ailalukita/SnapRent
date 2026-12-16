package model;

public abstract class User {
    private String idUser;
    private String nama;
    private String noTelepon;

    public User(String idUser, String nama, String noTelepon) {
        this.idUser = idUser;
        this.nama = nama;
        this.noTelepon = noTelepon;
    }

    public String getIdUser() {
        return idUser;
    }

    public String getNama() {
        return nama;
    }

    public String getNoTelepon() {
        return noTelepon;
    }

    public abstract String tampilkanRole();
}