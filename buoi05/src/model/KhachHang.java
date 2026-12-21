package model;

/**
 * Buổi 5, Bài tập 3 — lớp trừu tượng của khách hàng.
 * Kế thừa Nguoi (ma, ten), thêm sdt, diem; giamGia() để KhachThuong, KhachVIP tự cài.
 * implements HienThi: hienThi() in thông tin kèm mức giảm dạng phần trăm (gọi giamGia() của lớp con).
 */
public abstract class KhachHang extends Nguoi implements HienThi {
    private String sdt;
    private int diem;

    public KhachHang() {
        // TODO: hoàn thiện
    }

    public KhachHang(String ma, String ten, String sdt, int diem) {
        // TODO: hoàn thiện
    }

    public String getSdt() { /* TODO: hoàn thiện */ return ""; }
    public int getDiem() { /* TODO: hoàn thiện */ return 0; }

    public void setSdt(String sdt) { /* TODO: hoàn thiện */ }
    public void setDiem(int diem) { /* TODO: hoàn thiện */ }

    /** Mức giảm giá của khách: KhachThuong trả 0.0, KhachVIP trả 0.10. */
    public abstract double giamGia();

    @Override
    public void hienThi() {
        // TODO: hoàn thiện
    }

    @Override
    public String toString() {
        // TODO: hoàn thiện
        return "";
    }
}
