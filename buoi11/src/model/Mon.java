package model;

import java.io.Serializable;
import java.text.DecimalFormat;
import java.util.ArrayList;

/**
 * Buổi 5–10 — lớp trừu tượng của một món trong ứng dụng quản lý món ăn.
 * Thuộc tính private + getter/setter, hai constructor, toString() một dòng ba cột;
 * tinhGia() trừu tượng để DoAn giữ giá gốc còn DoUong nhân hệ số size.
 */
public abstract class Mon implements Comparable<Mon>, Serializable {

    /** Định dạng tiền dùng chung: 45000 -> 45.000. */
    public static final DecimalFormat TIEN = new DecimalFormat("#,###");

    /** Hệ số size của đồ uống (DoUong dùng). */
    public static final double HE_SO_S = 1.0;
    public static final double HE_SO_M = 1.2;
    public static final double HE_SO_L = 1.5;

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

    public Mon(String ma, String ten, double giaGoc, boolean conBan) {
        // TODO: hoàn thiện
    }

    public String getMa() {
        // TODO: hoàn thiện
        return "";
    }

    public void setMa(String ma) {
        // TODO: hoàn thiện
    }

    public String getTen() {
        // TODO: hoàn thiện
        return "";
    }

    public void setTen(String ten) {
        // TODO: hoàn thiện
    }

    public double getGiaGoc() {
        // TODO: hoàn thiện
        return 0;
    }

    public void setGiaGoc(double giaGoc) {
        // TODO: hoàn thiện
    }

    public boolean isConBan() {
        // TODO: hoàn thiện
        return false;
    }

    public void setConBan(boolean conBan) {
        // TODO: hoàn thiện
    }

    /** Giá bán thật của món: DoAn giữ giá gốc, DoUong nhân hệ số size. */
    public abstract double tinhGia();

    /** Một dòng ba cột cách nhau bằng tab — in thẳng bằng System.out.println(m). */
    @Override
    public String toString() {
        // TODO: hoàn thiện
        return "";
    }

    /** Sắp xếp theo giá bán (Collections.sort): món rẻ hơn đứng trước. */
    @Override
    public int compareTo(Mon o) {
        // TODO: hoàn thiện
        return 0;
    }

    /** Dữ liệu mẫu 12 món (8 đồ ăn, 4 đồ uống, M03 ngừng bán) — dùng cho fakeData() của các cửa sổ. */
    public static ArrayList<Mon> danhSachMau() {
        // TODO: hoàn thiện
        return null;
    }
}
