package model;

public class Mon {
    private String ma;
    private String ten;
    private double gia;
    private boolean conBan;

    public Mon() {
    }

    public Mon(String ma, String ten) {
        this(ma, ten, 0);
    }

    public Mon(String ma, String ten, double gia) {
        this.ma = ma;
        this.ten = ten;
        this.gia = gia;   // Bai tap 2: goi setter de kiem tra
        this.conBan = true;
    }

    // getter + setter giu nhu Bai tap 2

    // TODO: @Override toString() -> ma + " - " + ten + " - " + gia

    public void inThongTin() {
        // TODO: in bang getter
    }
}
