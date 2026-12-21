package model;

/**
 * Buổi 8 — khách VIP: giảm 10% trên tổng tiền phiếu, giamGia() trả 0.10.
 */
public class KhachVIP extends KhachHang {

    /** Tỉ lệ giảm của khách VIP. */
    public static final double TI_LE_GIAM = 0.10;

    public KhachVIP() {
        // TODO: hoàn thiện
    }

    public KhachVIP(String ma, String ten, String sdt, int diem) {
        // TODO: hoàn thiện
    }

    @Override
    public double giamGia() {
        // TODO: hoàn thiện
        return 0;
    }

    @Override
    public String loaiKhach() {
        // TODO: hoàn thiện
        return "";
    }
}
