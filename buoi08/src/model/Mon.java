package model;

import java.text.DecimalFormat;

/**
 * Buổi 7 — Bài tập 5: lớp Mon đóng gói của ứng dụng quản lý món ăn.
 *
 * Bảy thuộc tính private: ma, ten, loai, size (String); giaGoc (double);
 * conBan (boolean); giamGia (int — phần trăm, 0..50).
 * Mỗi setter kiểm tra ràng buộc: dữ liệu sai thì in thông báo và GIỮ giá trị cũ
 * (cùng cách chọn ở buổi 3, câu C2 — đơn giản, chương trình không sập).
 * Constructor đủ tham số gọi setter ngay nên dữ liệu sai bị chặn từ đầu.
 */
public class Mon {

    /** Định dạng tiền dùng chung khi in giá: 45000 -> 45,000. */
    public static final DecimalFormat TIEN = new DecimalFormat("#,###");

    private String ma;
    private String ten;
    private String loai;      // "Do an" hoac "Do uong"
    private String size;      // "S", "M", "L"
    private double giaGoc;
    private boolean conBan;
    private int giamGia;      // % giam rieng cua mon, 0..50

    public Mon() {
        // TODO: hoàn thiện
    }

    public Mon(String ma, String ten, String loai, String size, double giaGoc) {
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

    public String getLoai() {
        // TODO: hoàn thiện
        return "";
    }

    public String getSize() {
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

    public int getGiamGia() {
        // TODO: hoàn thiện
        return 0;
    }

    /** Mã món không được rỗng. */
    public void setMa(String ma) {
        // TODO: hoàn thiện
    }

    /** Tên món không được rỗng. */
    public void setTen(String ten) {
        // TODO: hoàn thiện
    }

    /** Loại chỉ nhận "Do an" hoặc "Do uong". */
    public void setLoai(String loai) {
        // TODO: hoàn thiện
    }

    /** Size chỉ nhận S, M hoặc L. */
    public void setSize(String size) {
        // TODO: hoàn thiện
    }

    /** Giá gốc phải lớn hơn 0. */
    public void setGiaGoc(double giaGoc) {
        // TODO: hoàn thiện
    }

    public void setConBan(boolean conBan) {
        // TODO: hoàn thiện
    }

    /** Giảm giá riêng của món: 0..50 (%). */
    public void setGiamGia(int giamGia) {
        // TODO: hoàn thiện
    }

    /**
     * Giá bán của một món: giá gốc nhân hệ số size nếu là đồ uống
     * (S x1,0 · M x1,2 · L x1,5), rồi trừ phần giảm giá riêng của món.
     * Đồ ăn giữ đúng giá gốc.
     */
    public double tinhGia() {
        // TODO: hoàn thiện
        return 0;
    }

    /** Một dòng món cho areaThucDon và lblTrangThai. */
    @Override
    public String toString() {
        // TODO: hoàn thiện
        return "";
    }

    /** Hai món trùng nhau khi cùng mã — dùng để chặn mã trùng và tra HashMap. */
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
