package model;

public class KhachHang {
    private static int dem = 0;
    private String ma;
    private String ten;
    private String sdt;
    private int diem;

    public KhachHang() {
        dem++;
    }

    public KhachHang(String ma, String ten, String sdt, int diem) {
        dem++;
        this.ma = ma;
        this.ten = ten;
        this.sdt = sdt;
        this.diem = diem;   // Bai tap 2: goi setter de kiem tra
    }

    // getter, setter, getDem giu nhu Bai tap 3

    // TODO: @Override toString() -> ma + " - " + ten + " - " + sdt + " - " + diem + " diem"

    public void inThongTin() {
        // TODO: in bang getter
    }
}
