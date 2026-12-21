package model;

import java.io.Serializable;

/**
 * Buổi 8 — lớp trừu tượng của khách hàng: mã, tên, số điện thoại, điểm.
 * giamGia() trừu tượng để KhachThuong (0%) và KhachVIP (10%) tự khai triển.
 */
public abstract class KhachHang implements Serializable {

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

    /** Mức giảm giá của khách: KhachThuong trả 0.0, KhachVIP trả 0.10. */
    public abstract double giamGia();

    @Override
    public String toString() {
        // TODO: hoàn thiện
        return "";
    }
}
