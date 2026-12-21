package model;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Buổi 10 — lớp có main để chạy thử SQLite trên quanan.db.
 * Bài tập 1: mở kết nối bằng try-with-resources, in tên sản phẩm CSDL và phiên bản driver
 * từ metadata, tạo bảng mon bằng CREATE TABLE IF NOT EXISTS (chạy lại lần hai không lỗi).
 * Bài tập 2: tạo thêm bảng ban, phieu; chèn 4 món, 2 bàn, 2 phiếu; sửa giá, đổi dangPhucVu,
 * xoá món, rồi SELECT giá >= 30000 giảm dần và SELECT đồ uống size S.
 */
public class KetNoi {

    public static final String URL = KhoCSDL.URL;

    public static void main(String[] args) {
        // TODO: hoàn thiện
    }

    /** Bài tập 1–2: tạo ba bảng mon, ban, phieu; chạy lại lần hai không báo lỗi. */
    private static void taoBang(Connection conn) throws SQLException {
        // TODO: hoàn thiện
    }

    // ------------------------------------------------------------------ bảng mon
    private static void goiThuBangMon(Connection conn) throws SQLException {
        // TODO: hoàn thiện
    }

    private static void themMon(Connection conn, String ma, String ten, String loai,
                                long giaGoc, String size) throws SQLException {
        String sql = "INSERT OR REPLACE INTO mon (ma, ten, loai, giaGoc, size) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, ma);
            ps.setString(2, ten);
            ps.setString(3, loai);
            ps.setLong(4, giaGoc);
            ps.setString(5, size);
            ps.executeUpdate();
        }
    }

    private static void suaGia(Connection conn, String ma, long giaMoi) throws SQLException {
        // TODO: hoàn thiện
    }

    private static void xoaMon(Connection conn, String ma) throws SQLException {
        // TODO: hoàn thiện
    }

    // ------------------------------------------------------------------ bảng ban
    private static void goiThuBangBan(Connection conn) throws SQLException {
        // TODO: hoàn thiện
    }

    private static void themBan(Connection conn, String ma, String khuVuc, int sucChua)
            throws SQLException {
        String sql = "INSERT OR REPLACE INTO ban (ma, khuVuc, sucChua, dangPhucVu) VALUES (?, ?, ?, 0)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, ma);
            ps.setString(2, khuVuc);
            ps.setInt(3, sucChua);
            ps.executeUpdate();
        }
    }

    private static void capNhatDangPhucVu(Connection conn, String ma, int dangPhucVu)
            throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(
                "UPDATE ban SET dangPhucVu = ? WHERE ma = ?")) {
            ps.setInt(1, dangPhucVu);
            ps.setString(2, ma);
            ps.executeUpdate();
        }
    }

    // ------------------------------------------------------------------ bảng phieu
    private static void goiThuBangPhieu(Connection conn) throws SQLException {
        // TODO: hoàn thiện
    }

    private static void themPhieu(Connection conn, String ma, String maBan, String maKhach,
                                  String thoiDiem, double tongTien, String trangThai)
            throws SQLException {
        String sql = "INSERT OR REPLACE INTO phieu (ma, maBan, maKhach, thoiDiem, tongTien, trang_thai) "
                + "VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, ma);
            ps.setString(2, maBan);
            ps.setString(3, maKhach);
            ps.setString(4, thoiDiem);
            ps.setDouble(5, tongTien);
            ps.setString(6, trangThai);
            ps.executeUpdate();
        }
    }

    // ------------------------------------------------------------------ in kết quả
    /** Chạy SELECT bằng PreparedStatement rồi in từng dòng ra console. */
    private static void inBang(Connection conn, String sql, Object... thamSo) throws SQLException {
        // TODO: hoàn thiện
    }

    private static void inKetQua(ResultSet rs) throws SQLException {
        // TODO: hoàn thiện
    }
}
