package test;

import model.Ban;
import model.BaoCao;
import model.DongMon;
import model.HoaDon;
import model.KhachHang;
import model.KhachThuong;
import model.KhachVIP;
import model.PhieuGoiMon;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Buổi 10, Bài tập 5–7 — chạy main để in bảng doanh thu theo ngày, số khách theo đầu số,
 * top món bán chạy, bàn nhiều lượt và khách quen; kèm bốn ca JUnit 5 cho
 * BaoCao.doanhThuTheoNgay (hai hoá đơn cùng ngày, một hoá đơn, danh sách rỗng, danh sách null).
 */
public class TestBaoCao {

    private List<HoaDon> hoaDons;

    @BeforeEach
    void napDuLieu() {
        // TODO: hoàn thiện
    }

    @Test
    void congDonHaiHoaDonCungNgay() {
        // TODO: hoàn thiện
    }

    @Test
    void motHoaDonMotNgay() {
        // TODO: hoàn thiện
    }

    @Test
    void danhSachRongTraMapRong() {
        // TODO: hoàn thiện
    }

    @Test
    void danhSachNullThiNemNgoaiLe() {
        // TODO: hoàn thiện
    }

    // ------------------------------------------------------------------ chạy thử console
    public static void main(String[] args) {
        // TODO: hoàn thiện
    }

    private static void inDoanhThuTheoNgay(List<HoaDon> hoaDons, List<PhieuGoiMon> phieus) {
        // TODO: hoàn thiện
    }

    private static void inKhachTheoDauSo() {
        // TODO: hoàn thiện
    }

    private static void inTopMon(List<PhieuGoiMon> phieus) {
        // TODO: hoàn thiện
    }

    private static void inBanNhieuLuot(List<PhieuGoiMon> phieus) {
        // TODO: hoàn thiện
    }

    private static void inKhachQuen(List<PhieuGoiMon> phieus) {
        // TODO: hoàn thiện
    }

    private static Map<String, String> tenTheoMa(List<PhieuGoiMon> phieus) {
        // TODO: hoàn thiện
        return null;
    }

    /** Bốn phiếu mẫu: hai phiếu cùng bàn B1 trong hôm nay, một phiếu hôm qua, một phiếu chưa thanh toán. */
    static List<PhieuGoiMon> phieuMau(LocalDate homNay) {
        // TODO: hoàn thiện
        return null;
    }
}
