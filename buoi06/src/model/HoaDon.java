package model;

/**
 * Buổi 6, Bài tập 5 — hoá đơn đã đổi sang mẫu Strategy.
 * HoaDon giữ một ChinhSachGiamGia (giao diện), mặc định khách thường 0%;
 * setChinhSach(...) đổi chính sách lúc chạy: khách thường, VIP hay giờ vàng.
 * giamGia() = chinhSach.giamGia(this); thanhTien() = tongTien - giamGia().
 */
public class HoaDon {
    private double tongTien;
    private ChinhSachGiamGia chinhSach = new KhachThuongGiamGia();

    public HoaDon() {
        // TODO: hoàn thiện
    }

    public HoaDon(double tongTien) {
        // TODO: hoàn thiện
    }

    public HoaDon(double tongTien, ChinhSachGiamGia chinhSach) {
        // TODO: hoàn thiện
    }

    public double getTongTien() { /* TODO: hoàn thiện */ return 0; }
    public ChinhSachGiamGia getChinhSach() { /* TODO: hoàn thiện */ return null; }

    public void setTongTien(double tongTien) { /* TODO: hoàn thiện */ }

    public void setChinhSach(ChinhSachGiamGia chinhSach) {
        // TODO: hoàn thiện
    }

    /** Tiền giảm của hoá đơn theo chính sách đang gắn. */
    public double giamGia() {
        // TODO: hoàn thiện
        return 0;
    }

    /** Tiền khách phải trả sau giảm giá. */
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
