package test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import model.*;

/**
 * Buổi 6 — chạy thử cả năm bài tập của buổi 6 trên project QuanLyQuanAn.
 * Chạy tại thư mục gốc: javac -d out src/model/*.java src/test/*.java
 *                     java -cp out test.TestApp
 * Lưu ý: bài 4 chờ 5 giây, bài 5 đếm ngược 3 giây nên chương trình chạy khoảng 8 giây.
 */
public class TestApp {

    // ------------------------------------------------------------------ Bài tập 1

    /**
     * Đọc số lượng từ chuỗi: không phải số thì bắt NumberFormatException và trả về 0;
     * số âm thì ném IllegalArgumentException cho nơi gọi tự xử.
     */
    public static int docSoLuong(String s) {
        // TODO: hoàn thiện
        return 0;
    }

    // ------------------------------------------------------------------ Bài tập 2
    // Bảy chức năng của menu thực đơn: mỗi chức năng một phương thức static.

    static void themMon(List<Mon> ds, Map<String, Mon> monTheoMa, Mon m) {
        // TODO: hoàn thiện
    }

    static void inDanhSach(List<Mon> ds) {
        // TODO: hoàn thiện
    }

    static boolean kiemTraRong(List<Mon> ds) {
        // TODO: hoàn thiện
        return false;
    }

    static int soLuongMon(List<Mon> ds) {
        // TODO: hoàn thiện
        return 0;
    }

    static Mon timMonTheoMa(Map<String, Mon> monTheoMa, String ma) {
        // TODO: hoàn thiện
        return null;
    }

    static void suaGiaTheoMa(Map<String, Mon> monTheoMa, String ma, double giaMoi) {
        // TODO: hoàn thiện
    }

    static void inMonNgungBan(List<Mon> ds) {
        // TODO: hoàn thiện
    }

    static boolean xoaMonTheoMa(List<Mon> ds, Map<String, Mon> monTheoMa, String ma) {
        // TODO: hoàn thiện
        return false;
    }

    static void lamRong(List<Mon> ds, Map<String, Mon> monTheoMa) {
        // TODO: hoàn thiện
    }

    // ------------------------------------------------------------------ Bài tập 4

    /** Hai luồng tăng DemGio.dem không có synchronized — kết quả có thể nhỏ hơn 2000. */
    static class DemKhongDongBo implements Runnable {
        @Override
        public void run() {
            // TODO: hoàn thiện
        }
    }

    /** Hai luồng tăng DemGio.dem qua hàm static synchronized — luôn đủ 2000. */
    static class DemCoDongBo implements Runnable {
        @Override
        public void run() {
            // TODO: hoàn thiện
        }
    }

    public static void main(String[] args) throws InterruptedException {
        // TODO: hoàn thiện
    }

    /** Bài tập 1: ngoại lệ cho quán ăn. */
    static void baiTap1() {
        // TODO: hoàn thiện
    }

    /** Bài tập 2: quản lý thực đơn bằng ArrayList và HashMap. */
    static void baiTap2() {
        // TODO: hoàn thiện
    }

    /** Bài tập 3: lọc và thống kê thực đơn bằng Stream. */
    static void baiTap3() {
        // TODO: hoàn thiện
    }

    /** Bài tập 4: luồng đọc hiểu và đồng hồ chờ món. */
    static void baiTap4() throws InterruptedException {
        // TODO: hoàn thiện
    }

    /** Bài tập 5: chính sách giảm giá (Strategy) và tổng hợp quán ăn. */
    static void baiTap5() throws InterruptedException {
        // TODO: hoàn thiện
    }
}
