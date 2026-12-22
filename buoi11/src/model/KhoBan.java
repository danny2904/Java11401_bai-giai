package model;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

/**
 * Buổi 11 — lớp kho của bảng ban: đọc/ghi danh sách bàn xuống quanan.db.
 * luuDanhSach dùng INSERT OR REPLACE + addBatch/executeBatch;
 * docDanhSach chạy SELECT * FROM ban rồi đọc từng cột thành Ban.
 */
public class KhoBan {

    /** Ghi cả danh sách bàn vào bảng ban (INSERT OR REPLACE theo soBan). */
    public void luuDanhSach(Connection conn, List<Ban> ds) throws SQLException {
        // TODO: hoàn thiện
    }

    /** Đọc bảng ban thành List<Ban>, sắp theo soBan. */
    public List<Ban> docDanhSach(Connection conn) throws SQLException {
        // TODO: hoàn thiện
        return null;
    }
}
