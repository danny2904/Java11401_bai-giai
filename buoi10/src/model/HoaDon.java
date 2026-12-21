package model;

import java.time.LocalDateTime;

/**
 * Buổi 10 — hoá đơn đã chốt của quán: mã, thời điểm thanh toán, tổng tiền
 * và phiếu gọi món gốc. BaoCao dùng thoiDiemTT để gom doanh thu theo ngày.
 */
public class HoaDon {

    private String ma;
    private LocalDateTime thoiDiemTT;
    private double tongTien;
    private PhieuGoiMon phieu;

    public HoaDon() {
        // TODO: hoàn thiện
    }

    public HoaDon(String ma, LocalDateTime thoiDiemTT, double tongTien) {
        // TODO: hoàn thiện
    }

    public HoaDon(String ma, LocalDateTime thoiDiemTT, double tongTien, PhieuGoiMon phieu) {
        // TODO: hoàn thiện
    }

    public String getMa() {
        // TODO: hoàn thiện
        return "";
    }

    public void setMa(String ma) {
        // TODO: hoàn thiện
    }

    public LocalDateTime getThoiDiemTT() {
        // TODO: hoàn thiện
        return null;
    }

    public void setThoiDiemTT(LocalDateTime thoiDiemTT) {
        // TODO: hoàn thiện
    }

    public double getTongTien() {
        // TODO: hoàn thiện
        return 0;
    }

    public void setTongTien(double tongTien) {
        // TODO: hoàn thiện
    }

    public PhieuGoiMon getPhieu() {
        // TODO: hoàn thiện
        return null;
    }

    public void setPhieu(PhieuGoiMon phieu) {
        // TODO: hoàn thiện
    }

    @Override
    public String toString() {
        // TODO: hoàn thiện
        return "";
    }
}
