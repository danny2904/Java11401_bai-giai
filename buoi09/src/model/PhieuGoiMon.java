package model;

import java.util.ArrayList;

/**
 * Buổi 8 — phiếu gọi món của một bàn: giữ Ban, KhachHang và danh sách DongMon.
 * tinhTienSauGiam() gọi khach.giamGia() — đa hình: KhachThuong 0% , KhachVIP 10%.
 */
public class PhieuGoiMon {

    private String ma;
    private Ban ban;
    private KhachHang khach;
    private ArrayList<DongMon> dong;
    private boolean daThanhToan;

    public PhieuGoiMon() {
        // TODO: hoàn thiện
    }

    public PhieuGoiMon(String ma) {
        // TODO: hoàn thiện
    }

    public PhieuGoiMon(String ma, Ban ban, KhachHang khach) {
        // TODO: hoàn thiện
    }

    public String getMa() {
        // TODO: hoàn thiện
        return "";
    }

    public void setMa(String ma) {
        // TODO: hoàn thiện
    }

    public Ban getBan() {
        // TODO: hoàn thiện
        return null;
    }

    public void setBan(Ban ban) {
        // TODO: hoàn thiện
    }

    public KhachHang getKhach() {
        // TODO: hoàn thiện
        return null;
    }

    public void setKhach(KhachHang khach) {
        // TODO: hoàn thiện
    }

    public ArrayList<DongMon> getDong() {
        // TODO: hoàn thiện
        return null;
    }

    public boolean isDaThanhToan() {
        // TODO: hoàn thiện
        return false;
    }

    public void setDaThanhToan(boolean daThanhToan) {
        // TODO: hoàn thiện
    }

    /** Thêm một dòng món; dòng null thì ném IllegalArgumentException. */
    public void themDong(DongMon d) {
        // TODO: hoàn thiện
    }

    public void xoaDong(DongMon d) {
        // TODO: hoàn thiện
    }

    /** Tổng tiền các dòng món của phiếu (chưa giảm giá). */
    public double tinhTienPhieu() {
        // TODO: hoàn thiện
        return 0;
    }

    /** Tiền phiếu sau khi trừ giảm giá của loại khách — gọi KhachHang.giamGia() (đa hình). */
    public double tinhTienSauGiam() {
        // TODO: hoàn thiện
        return 0;
    }

    /** Tên bàn để in bảng phiếu; phiếu chưa gán bàn trả "?". */
    public String tenBan() {
        // TODO: hoàn thiện
        return "";
    }

    @Override
    public String toString() {
        // TODO: hoàn thiện
        return "";
    }
}
