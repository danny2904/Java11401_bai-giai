package model;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

/**
 * Buổi 10 — các báo cáo bằng Stream cho ứng dụng quản lý món ăn.
 * Mỗi hàm lọc trước, chọn khoá gom, rồi cộng bằng collector; Map trả về là TreeMap
 * để khoá ra theo thứ tự tăng dần. Ngưỡng và số top đặt thành hằng số có tên.
 */
public class BaoCao {

    /** Bàn có từ 2 lượt thanh toán trở lên mới tính là bàn nhiều lượt. */
    public static final int SO_LUOT_NHIEU = 2;

    /** Số món mặc định của bảng top. */
    public static final int SO_MON_TOP = 5;

    /** Số khách quen mặc định khi in. */
    public static final int SO_KHACH_QUEN = 3;

    private BaoCao() {
        // TODO: hoàn thiện
    }

    /** Tổng doanh thu theo ngày từ danh sách hoá đơn; ngày tăng dần (TreeMap). */
    public static Map<LocalDate, Double> doanhThuTheoNgay(List<HoaDon> hoaDons) {
        // TODO: hoàn thiện
        return null;
    }

    /** Số phiếu đã thanh toán theo ngày; ngày tăng dần. */
    public static Map<LocalDate, Long> soPhieuTheoNgay(List<PhieuGoiMon> phieus) {
        // TODO: hoàn thiện
        return null;
    }

    /** Số khách theo ba số đầu điện thoại, tăng dần; bỏ qua sđt null hoặc ngắn hơn 3 số. */
    public static Map<String, Long> soKhachTheoDauSo(List<KhachHang> khachs) {
        // TODO: hoàn thiện
        return null;
    }

    /** Tiền của một phiếu, dùng cho Collectors.summingDouble(BaoCao::tienPhieu). */
    public static double tienPhieu(PhieuGoiMon p) {
        // TODO: hoàn thiện
        return 0;
    }

    /** Doanh thu theo mã món của các phiếu đã thanh toán (số lượng nhân đơn giá từng dòng). */
    public static Map<String, Double> doanhThuTheoMon(List<PhieuGoiMon> phieus) {
        // TODO: hoàn thiện
        return null;
    }

    /**
     * Top k món bán chạy theo tổng số lượng: lọc phiếu đã thanh toán, flatMap các dòng món,
     * gom theo mã món bằng summingInt, sắp giảm dần rồi limit(k).
     */
    public static List<Map.Entry<String, Integer>> topMonBanChay(List<PhieuGoiMon> phieus, int k) {
        // TODO: hoàn thiện
        return null;
    }

    /** Bàn có từ hai lượt thanh toán trở lên, nhiều lượt đứng trước. */
    public static List<Map.Entry<String, Long>> banNhieuLuot(List<PhieuGoiMon> phieus) {
        // TODO: hoàn thiện
        return null;
    }

    /** Doanh thu theo bàn của các phiếu đã thanh toán (in kèm bảng bàn nhiều lượt). */
    public static Map<String, Double> doanhThuTheoBan(List<PhieuGoiMon> phieus) {
        // TODO: hoàn thiện
        return null;
    }

    /** Tổng chi theo số điện thoại khách (các phiếu đã thanh toán). */
    public static Map<String, Double> tongChiTheoKhach(List<PhieuGoiMon> phieus) {
        // TODO: hoàn thiện
        return null;
    }

    /** Số lượt thanh toán theo số điện thoại khách, lấy ba khách nhiều lượt nhất. */
    public static List<Map.Entry<String, Long>> khachQuen(List<PhieuGoiMon> phieus) {
        // TODO: hoàn thiện
        return null;
    }
}
