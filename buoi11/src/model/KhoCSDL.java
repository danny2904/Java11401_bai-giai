package model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * Buổi 10 — lớp JDBC riêng của ứng dụng trên tệp quanan.db.
 * taoBang() tạo bảng mon; luuDanhSach(List<Mon>) ghi cả danh sách bằng PreparedStatement
 * và addBatch; docDanhSach() đọc lại thành List<Mon>. Kết nối đóng bằng try-with-resources.
 */
public class KhoCSDL {

    public static final String URL = "jdbc:sqlite:quanan.db";

    /** Hai giá trị của cột loai trong bảng mon. */
    public static final String LOAI_DO_AN = "Đồ ăn";
    public static final String LOAI_DO_UONG = "Đồ uống";

    private KhoCSDL() {
        // TODO: hoàn thiện
    }

    /** Tạo bảng mon nếu chưa có; chạy lại lần hai không báo lỗi. */
    public static void taoBang() throws SQLException {
        // TODO: hoàn thiện
    }

    /** Ghi đè từng món vào bảng mon bằng INSERT OR REPLACE + addBatch/executeBatch. */
    public static void luuDanhSach(List<Mon> ds) throws SQLException {
        // TODO: hoàn thiện
    }

    /** Đọc bảng mon thành List<Mon>; nhận cả loại "Đồ uống" lẫn "Do uong" trong quanan.db mẫu. */
    public static List<Mon> docDanhSach() throws SQLException {
        // TODO: hoàn thiện
        return null;
    }
}
