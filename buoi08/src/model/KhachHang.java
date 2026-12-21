package model;

/**
 * Buổi 8 — lớp TRỪU TƯỢNG của khách hàng trong ứng dụng quản lý món ăn.
 *
 * Thuộc tính private (ma, ten, sdt, diem), getter/setter, constructor có và không đối số,
 * toString(). giamGia() là phương thức trừu tượng: KhachThuong và KhachVIP tự khai triển,
 * nên ArrayList<KhachHang> chứa được cả hai loại và vòng for gọi k.giamGia() ra đúng lớp con.
 */
public abstract class KhachHang {

    private String ma;
    private String ten;
    private String sdt;
    private int diem;

    public KhachHang() {
        // TODO: hoàn thiện
    }

    public KhachHang(String ma, String ten, String sdt, int diem) {
        // TODO: hoàn thiện
    }

    public String getMa() {
        // TODO: hoàn thiện
        return "";
    }

    public void setMa(String ma) {
        // TODO: hoàn thiện
    }

    public String getTen() {
        // TODO: hoàn thiện
        return "";
    }

    public void setTen(String ten) {
        // TODO: hoàn thiện
    }

    public String getSdt() {
        // TODO: hoàn thiện
        return "";
    }

    public void setSdt(String sdt) {
        // TODO: hoàn thiện
    }

    public int getDiem() {
        // TODO: hoàn thiện
        return 0;
    }

    public void setDiem(int diem) {
        // TODO: hoàn thiện
    }

    /** Tỉ lệ giảm giá của khách: KhachThuong trả 0.0, KhachVIP trả 0.10. */
    public abstract double giamGia();

    /** Tên loại khách để in bảng phiếu (đa hình: lớp con trả tên riêng). */
    public abstract String loaiKhach();

    @Override
    public String toString() {
        // TODO: hoàn thiện
        return "";
    }
}
