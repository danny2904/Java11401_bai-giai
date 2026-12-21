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

    // getter, setter, getDem, toString giu nhu Bai tap 4a

    // TODO: @Override equals(Object o) so theo ma (this == o -> true; instanceof; ep kieu; so ma co kiem tra null)

    public void inThongTin() {
        // TODO: in bang getter
    }
}
