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

    // getter, setter, getDem, toString giu nhu Bai tap 4a

    // TODO: @Override equals(Object o) so theo ma (this == o -> true; instanceof; ep kieu; so ma co kiem tra null)

    public void inThongTin() {
        // TODO: in bang getter
    }
}
