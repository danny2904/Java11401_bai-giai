package model;

public class KhachHang extends Nguoi {
    private String sdt;
    private int diem;

    public KhachHang() {
    }

    public KhachHang(String ma, String ten, String sdt, int diem) {
        // TODO: super(ma, ten); gan sdt, diem; in mot dong [KhachHang] khoi tao
    }

    public String getSdt() { return sdt; }
    public int getDiem() { return diem; }

    @Override
    public String toString() {
        // TODO: super.toString() + " - " + sdt + " - " + diem + " diem"
        return "";
    }
}
