package model;

import java.text.DecimalFormat;

/**
 * Buổi 7 — lớp trừu tượng Mon của ứng dụng quản lý món ăn (đúng hướng buổi 5).
 *
 * Bốn thuộc tính private: ma, ten (String); giaGoc (double); conBan (boolean).
 * Getter cho từng thuộc tính; setter kiểm tra ràng buộc: dữ liệu sai thì in thông báo
 * và GIỮ giá trị cũ (cùng cách chọn ở buổi 3). Constructor gọi setter ngay.
 * tinhGia() là phương thức trừu tượng: DoAn trả giá gốc, DoUong nhân hệ số size.
 */
public abstract class Mon {

    /** Định dạng tiền dùng chung khi in giá: 45000 -> 45,000. */
    public static final DecimalFormat TIEN = new DecimalFormat("#,###");

    private String ma;
    private String ten;
    private double giaGoc;
    private boolean conBan;

    public Mon() {
        // TODO: hoàn thiện
    }

    public Mon(String ma, String ten, double giaGoc) {
        // TODO: hoàn thiện
    }

    public String getMa() {
        // TODO: hoàn thiện
        return "";
    }

    public String getTen() {
        // TODO: hoàn thiện
        return "";
    }

    public double getGiaGoc() {
        // TODO: hoàn thiện
        return 0;
    }

    public boolean isConBan() {
        // TODO: hoàn thiện
        return false;
    }

    /** Mã món không được rỗng. */
    public void setMa(String ma) {
        // TODO: hoàn thiện
    }

    /** Tên món không được rỗng. */
    public void setTen(String ten) {
        // TODO: hoàn thiện
    }

    /** Giá gốc phải lớn hơn 0. */
    public void setGiaGoc(double giaGoc) {
        // TODO: hoàn thiện
    }

    public void setConBan(boolean conBan) {
        // TODO: hoàn thiện
    }

    /** Giá bán của một món — mỗi lớp con tự tính. */
    public abstract double tinhGia();

    /** Một dòng món cho areaThucDon. */
    @Override
    public String toString() {
        // TODO: hoàn thiện
        return "";
    }

    /** Hai món trùng nhau khi cùng mã. */
    @Override
    public boolean equals(Object o) {
        // TODO: hoàn thiện
        return false;
    }

    @Override
    public int hashCode() {
        // TODO: hoàn thiện
        return 0;
    }
}
