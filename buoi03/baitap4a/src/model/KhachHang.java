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
        setTen(ten);
        setSdt(sdt);
        setDiem(diem);
    }

    // getter, setter, getDem giu nhu Bai tap 3

    // TODO: @Override toString() -> ma + " - " + ten + " - " + sdt + " - " + diem + " diem"

    public void inThongTin() {
        // TODO: in bang getter
    }
}
