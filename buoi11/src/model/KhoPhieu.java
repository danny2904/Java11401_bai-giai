package model;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

/**
 * Buổi 11 — lớp kho của bảng dongmon và bảng phieu: lưu dòng món, thêm cả phiếu trong một transaction,
 * báo cáo doanh thu theo khoảng ngày bằng JOIN + GROUP BY.
 */
public class KhoPhieu {

    /** Ghi một dòng món vào bảng dongmon (mã dòng = maPhieu + "-" + maMon). */
    public void luuDong(Connection conn, String maPhieu, DongMon d) throws SQLException {
        // TODO: hoàn thiện
    }

    /** Thêm phiếu + các dòng món trong một transaction: commit hết hoặc rollback hết. */
    public void luuCaPhieu(Connection conn, PhieuGoiMon p, List<DongMon> dsDong) throws SQLException {
        // TODO: hoàn thiện
    }

    /** Doanh thu từng ngày trong khoảng [tuNgay, denNgay]: mỗi phần tử là {ngay, doanhThu}. */
    public List<String[]> doanhThuTheoKhoang(Connection conn, String tuNgay, String denNgay)
            throws SQLException {
        // TODO: hoàn thiện
        return null;
    }
}
