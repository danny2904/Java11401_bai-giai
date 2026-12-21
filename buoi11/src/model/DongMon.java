package model;

import java.io.Serializable;

/**
 * Buổi 8, 10 — một dòng trong phiếu gọi món.
 * donGia chép vào dòng lúc gọi món nên sửa giá thực đơn sau không làm sai phiếu cũ.
 */
public class DongMon implements Serializable {
    private static final long serialVersionUID = 1L;

    private String maMon;
    private String tenMon;
    private int soLuong;
    private double donGia;
    private String ghiChu;

    public DongMon() {
        // TODO: hoàn thiện
    }

    public DongMon(String maMon, String tenMon, int soLuong, double donGia, String ghiChu) {
        // TODO: hoàn thiện
    }

    public String getMaMon() {
        // TODO: hoàn thiện
        return "";
    }

    public void setMaMon(String maMon) {
        // TODO: hoàn thiện
    }

    public String getTenMon() {
        // TODO: hoàn thiện
        return "";
    }

    public void setTenMon(String tenMon) {
        // TODO: hoàn thiện
    }

    public int getSoLuong() {
        // TODO: hoàn thiện
        return 0;
    }

    /** Số lượng phải lớn hơn 0; sai thì ném IllegalArgumentException. */
    public void setSoLuong(int soLuong) {
        // TODO: hoàn thiện
    }

    public double getDonGia() {
        // TODO: hoàn thiện
        return 0;
    }

    public void setDonGia(double donGia) {
        // TODO: hoàn thiện
    }

    public String getGhiChu() {
        // TODO: hoàn thiện
        return "";
    }

    public void setGhiChu(String ghiChu) {
        // TODO: hoàn thiện
    }

    /** Thành tiền của dòng: số lượng nhân đơn giá. */
    public double getThanhTien() {
        // TODO: hoàn thiện
        return 0;
    }

    @Override
    public String toString() {
        // TODO: hoàn thiện
        return "";
    }
}
