package model;

/**
 * Buổi 6 — một dòng món trong phiếu gọi món.
 * donGia chép vào dòng ngay lúc gọi nên sửa giá thực đơn sau không làm sai phiếu cũ.
 * Chưa dùng: chưa học ghi tệp (Serializable) hay ngày giờ (LocalDateTime) nên để đơn giản.
 */
public class DongMon {
    private String maMon;
    private String tenMon;
    private int soLuong;
    private double donGia;

    public DongMon(String maMon, String tenMon, int soLuong, double donGia) {
        // TODO: hoàn thiện
    }

    public String getMaMon() { /* TODO: hoàn thiện */ return ""; }
    public String getTenMon() { /* TODO: hoàn thiện */ return ""; }
    public int getSoLuong() { /* TODO: hoàn thiện */ return 0; }
    public double getDonGia() { /* TODO: hoàn thiện */ return 0; }

    /** Thành tiền của dòng: số lượng nhân đơn giá. */
    public double getThanhTien() {
        // TODO: hoàn thiện
        return 0;
    }

    @Override
    public String toString() {
        // TODO: hoàn thiện
        return "";
    }
}
