package model;

import java.io.Serializable;

/**
 * Buổi 4–5 — lớp con của Mon cho đồ uống: có size S/M/L, hệ số 1,0 / 1,2 / 1,5.
 */
public class DoUong extends Mon {
    private static final long serialVersionUID = 1L;

    private String size;

    public DoUong() {
        // TODO: hoàn thiện
    }

    public DoUong(String ma, String ten, double giaGoc, String size) {
        // TODO: hoàn thiện
    }

    public String getSize() {
        // TODO: hoàn thiện
        return "";
    }

    public void setSize(String size) {
        // TODO: hoàn thiện
    }

    @Override
    public double tinhGia() {
        // TODO: hoàn thiện
        return 0;
    }
}
