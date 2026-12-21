package model;

/**
 * Buổi 4–5 — lớp trừu tượng của một món trong thực đơn.
 * Bài tập 2: tinhGia() là phương thức trừu tượng; DoAn trả giá gốc, DoUong nhân hệ số size.
 * Bài tập 4: implements Comparable<Mon> để Collections.sort() sắp theo tinhGia(),
 * giá bằng nhau thì so tên bỏ hoa thường bằng compareToIgnoreCase.
 */
public abstract class Mon implements Comparable<Mon> {
    protected String ma;
    protected String ten;
    protected double giaGoc;
    protected boolean conBan;

    public Mon() {
        // TODO: hoàn thiện
    }

    public Mon(String ma, String ten, double giaGoc) {
        // TODO: hoàn thiện
    }

    public Mon(String ma, String ten, double giaGoc, boolean conBan) {
        // TODO: hoàn thiện
    }

    public String getMa() { /* TODO: hoàn thiện */ return ""; }
    public String getTen() { /* TODO: hoàn thiện */ return ""; }
    public double getGiaGoc() { /* TODO: hoàn thiện */ return 0; }
    public boolean isConBan() { /* TODO: hoàn thiện */ return false; }

    public void setTen(String ten) { /* TODO: hoàn thiện */ }
    public void setGiaGoc(double giaGoc) { /* TODO: hoàn thiện */ }
    public void setConBan(boolean conBan) { /* TODO: hoàn thiện */ }

    /** Giá bán thật của món — lớp con bắt buộc cài đặt. */
    public abstract double tinhGia();

    public void inMon() {
        // TODO: hoàn thiện
    }

    // --- Bài tập 4 buổi 4: ba bản inGia() nạp chồng, giữ lại cho đủ cây lớp ---
    public void inGia() {
        // TODO: hoàn thiện
    }

    public void inGia(double heSo) {
        // TODO: hoàn thiện
    }

    public void inGia(String nhan) {
        // TODO: hoàn thiện
    }

    @Override
    public String toString() {
        // TODO: hoàn thiện
        return "";
    }

    /** Sắp tăng dần theo giá bán; hoà giá thì so tên không phân biệt hoa thường. */
    @Override
    public int compareTo(Mon khac) {
        // TODO: hoàn thiện
        return 0;
    }

    @Override
    public boolean equals(Object o) {
        // TODO: hoàn thiện
        return false;
    }
}
