package test;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 * Buổi 11 — lớp có main chạy thử các thao tác CSDL của cả buổi:
 *   Bài tập 1: tạo bảng ban, phieu trong quanan.db; chèn 6 bàn + 4 phiếu mẫu; SELECT COUNT(*);
 *   Bài tập 2: thêm/sửa/xoá bàn bằng PreparedStatement, in số dòng executeUpdate();
 *   Bài tập 3: KhoBan.docDanhSach / luuDanhSach;
 *   Bài tập 4: tạo bảng dongmon kèm khoá ngoại; JOIN doanh thu theo khoảng ngày.
 * Chạy tại thư mục gốc QuanLyQuanAn:
 *   javac -cp "lib/*" -d out src/model/*.java src/test/TestDoc.java
 *   java -cp "out:lib/*" test.TestDoc
 */
public class TestDoc {

    public static final String URL = "jdbc:sqlite:quanan.db";

    public static void main(String[] args) throws Exception {
        try (Connection conn = DriverManager.getConnection(URL)) {
            // TODO: hoàn thiện
        }
    }
}
