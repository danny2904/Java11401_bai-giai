package model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Buổi 8, 10 — phiếu gọi món của một bàn: giữ tham chiếu Ban và KhachHang,
 * danh sách DongMon, cờ đã thanh toán và thời điểm thanh toán.
 * themDong chặn số lượng không dương bằng IllegalArgumentException;
 * thanhToan() trừ giảm giá của khách (giamGia() đa hình) rồi cộng VAT.
 */
public class PhieuGoiMon implements Serializable {
    private static final long serialVersionUID = 1L;

    /** Tỉ lệ giảm giá VIP tính trên tổng tiền phiếu. */
    public static final double TI_LE_GIAM_VIP = 0.10;

    /** Thuế giá trị giaGoc tăng tính trên tiền sau giảm giá. */
    public static final double THUE_VAT = 0.08;

    private String ma;
    private Ban ban;
    private KhachHang khach;
    private List<DongMon> dong;
    private boolean daThanhToan;
    private LocalDateTime thoiDiemTT;

    public PhieuGoiMon() {
        // TODO: hoàn thiện
    }

    public PhieuGoiMon(String ma) {
        // TODO: hoàn thiện
    }

    public PhieuGoiMon(String ma, Ban ban, KhachHang khach) {
        // TODO: hoàn thiện
    }

    public PhieuGoiMon(String ma, Ban ban, KhachHang khach, LocalDateTime thoiDiemTT) {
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

    public List<DongMon> getDong() {
        // TODO: hoàn thiện
        return null;
    }

    public void setDong(List<DongMon> dong) {
        // TODO: hoàn thiện
    }

    public boolean isDaThanhToan() {
        // TODO: hoàn thiện
        return false;
    }

    public void setDaThanhToan(boolean daThanhToan) {
        // TODO: hoàn thiện
    }

    public LocalDateTime getThoiDiemTT() {
        // TODO: hoàn thiện
        return null;
    }

    public void setThoiDiemTT(LocalDateTime thoiDiemTT) {
        // TODO: hoàn thiện
    }

    /** Thêm một dòng món; số lượng <= 0 thì ném IllegalArgumentException. */
    public void themDong(DongMon d) {
        // TODO: hoàn thiện
    }

    public void xoaDong(DongMon d) {
        // TODO: hoàn thiện
    }

    /** Tổng tiền các dòng món của phiếu (chưa giảm giá, chưa VAT). */
    public double tinhTienPhieu() {
        // TODO: hoàn thiện
        return 0;
    }

    /** Tên gọi khác của tinhTienPhieu() trong bảng phiếu. */
    public double getTongTien() {
        // TODO: hoàn thiện
        return 0;
    }

    /** Tiền giảm cho khách VIP: 10% tổng tiền phiếu. */
    public double giamGiaVIP() {
        // TODO: hoàn thiện
        return 0;
    }

    /** Tiền phải trả: tổng tiền trừ giảm giá của khách (0% hoặc 10%) rồi cộng VAT 8%. */
    public double thanhToan() {
        // TODO: hoàn thiện
        return 0;
    }

    @Override
    public String toString() {
        // TODO: hoàn thiện
        return "";
    }
}
