package model;

import java.io.Serializable;

/**
 * Buổi 8 — khách thường: không giảm giá, giamGia() trả 0.0.
 */
public class KhachThuong extends KhachHang {
    private static final long serialVersionUID = 1L;

    public KhachThuong() {
        // TODO: hoàn thiện
    }

    public KhachThuong(String ma, String ten, String sdt) {
        // TODO: hoàn thiện
    }

    @Override
    public double giamGia() {
        // TODO: hoàn thiện
        return 0;
    }
}
