package model;

/**
 * Buổi 4–5 — đồ uống: có size S / M / L, hệ số 1,0 / 1,2 / 1,5.
 * Buổi 5, Bài tập 2: tinhGia() = giaGoc x heSoSize().
 */
public class DoUong extends Mon {
    private String size;

    public DoUong() {
        // TODO: hoàn thiện
    }

    public DoUong(String ma, String ten, double giaGoc, String size) {
        // TODO: hoàn thiện
    }

    public String getSize() { /* TODO: hoàn thiện */ return ""; }
    public void setSize(String size) { /* TODO: hoàn thiện */ }

    /** Hệ số theo size: S 1,0 — M 1,2 — L 1,5. Size khác S, M thì tính 1,5. */
    public double heSoSize() {
        // TODO: hoàn thiện
        return 0;
    }

    @Override
    public double tinhGia() {
        // TODO: hoàn thiện
        return 0;
    }

    @Override
    public String toString() {
        // TODO: hoàn thiện
        return "";
    }

    @Override
    public void inGia() {
        // TODO: hoàn thiện
    }
}
