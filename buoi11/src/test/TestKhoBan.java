package test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.Ban;
import model.KhoBan;

/**
 * Buổi 11 — ba ca JUnit 5 cho KhoBan trên bản sao quanan.db:
 *   1. docDanhSach trả đủ 6 bàn;
 *   2. luuDanhSach thêm một bàn rồi docDanhSach lại thấy 7;
 *   3. INSERT trùng soBan ném SQLException (assertThrows).
 */
public class TestKhoBan {

    private Path fileTmp;
    private Connection conn;
    private final KhoBan khoBan = new KhoBan();

    @BeforeEach
    public void moBanSao() throws Exception {
        // TODO: sao chép quanan.db sang file tạm rồi nối jdbc:sqlite:fileTmp
    }

    @AfterEach
    public void don() throws Exception {
        // TODO: đóng conn, xoá file tạm
    }

    @Test
    public void docDuSauBan() throws Exception {
        // TODO: assertEquals(6, ...)
    }

    @Test
    public void luuRoiDocLai() throws Exception {
        // TODO: thêm một Ban rồi luuDanhSach, docDanhSach lại thấy 7
    }

    @Test
    public void trungKhoaChinhNenLoi() {
        // TODO: assertThrows(SQLException.class, ...) khi INSERT trùng soBan
    }
}
