package model;

/**
 * Buổi 5, Bài tập 3 — hoá đơn của một khách: thanhTien() = tongTien * (1 - khach.giamGia()).
 * (Buổi 6 sẽ đổi sang mẫu Strategy với interface ChinhSachGiamGia.)
 */
public class HoaDon {
    private double tongTien;
    private KhachHang khach;

    public HoaDon() {
        // TODO: hoàn thiện
    }

    public HoaDon(double tongTien, KhachHang khach) {
        // TODO: hoàn thiện
    }

    public double getTongTien() { /* TODO: hoàn thiện */ return 0; }
    public KhachHang getKhach() { /* TODO: hoàn thiện */ return null; }

    public void setTongTien(double tongTien) { /* TODO: hoàn thiện */ }
    public void setKhach(KhachHang khach) { /* TODO: hoàn thiện */ }

    /** Tiền khách phải trả sau khi trừ mức giảm của loại khách. */
    public double thanhTien() {
        // TODO: hoàn thiện
        return 0;
    }

    @Override
    public String toString() {
        // TODO: hoàn thiện
        return "";
    }
}
