package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Buổi 6, Bài tập 1 — phiếu gọi món của một bàn.
 * themMon(Mon, int) ném MonDaNgungBanException khi món ngừng bán và SoLuongKhongHopLeException
 * khi số lượng không dương; moPhieu(Ban) ném BanDangPhucVuException khi bàn đang phục vụ.
 */
public class PhieuGoiMon {
    private String ma;
    private Ban ban;
    private final List<DongMon> dong = new ArrayList<>();

    public PhieuGoiMon() {
        // TODO: hoàn thiện
    }

    public PhieuGoiMon(String ma) {
        // TODO: hoàn thiện
    }

    public String getMa() { /* TODO: hoàn thiện */ return ""; }
    public Ban getBan() { /* TODO: hoàn thiện */ return null; }
    public List<DongMon> getDong() { /* TODO: hoàn thiện */ return null; }

    /** Mở phiếu cho bàn còn trống; bàn đang phục vụ thì ném BanDangPhucVuException. */
    public void moPhieu(Ban ban) {
        // TODO: hoàn thiện
    }

    /** Thêm một dòng món: kiểm tra món còn bán và số lượng dương trước khi thêm. */
    public void themMon(Mon m, int soLuong) {
        // TODO: hoàn thiện
    }

    /** Tổng tiền các dòng của phiếu (chưa giảm giá). */
    public double tongTien() {
        // TODO: hoàn thiện
        return 0;
    }

    public int soDong() {
        // TODO: hoàn thiện
        return 0;
    }

    @Override
    public String toString() {
        // TODO: hoàn thiện
        return "";
    }
}
