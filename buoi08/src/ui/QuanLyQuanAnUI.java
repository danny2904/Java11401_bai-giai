package ui;

import model.Ban;
import model.DongMon;
import model.KhachHang;
import model.KhachThuong;
import model.KhachVIP;
import model.DoAn;
import model.DoUong;
import model.Mon;
import model.PhieuGoiMon;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * Buổi 8 — cửa sổ chính QuanLyQuanAnUI: năm layout, listener cho nút / ô chọn / ô nhập,
 * thanh menu + popup menu và bảng phiếu đa hình theo giamGia() của loại khách.
 *
 * Bài tập 1: BorderLayout — lblTieuDe NORTH, panelBen (BoxLayout Y_AXIS: bốn nút Thực đơn /
 *            Bàn / Phiếu / Báo cáo cùng lblTongTien) WEST, panelNut (FlowLayout) SOUTH,
 *            panelChinh ở CENTER dùng CardLayout cardNoiDung với bốn thẻ
 *            thucdon, ban, phieu, baocao; panelForm dùng GridLayout 3 x 2.
 * Bài tập 2: btnThem, btnXoa, btnTim, lblTrangThai; MỘT ActionListener dùng chung đọc
 *            e.getSource(); btnTim gọi timMonTheoMa() tra monTheoMa (HashMap<String, Mon>).
 * Bài tập 3: ItemListener cho cboSize (chỉ xử lý ItemEvent.SELECTED) và chkConBan;
 *            ActionListener cho txtMa (nhấn Enter là tra mã).
 * Bài tập 4: JMenuBar bốn menu (thucDonMenu có miThemMon, miXoaMon, miTimMon);
 *            JPopupMenu bốn mục gắn vào areaPhieu bằng setComponentPopupMenu.
 * Bài tập 5: KhachHang trừu tượng -> KhachThuong, KhachVIP; dsPhieu; veBangPhieu(areaPhieu, dsPhieu)
 *            tính cột Tien bằng p.getKhach().giamGia().
 *
 * Chạy: javac --release 21 -d out src/model/*.java src/ui/*.java src/test/*.java
 *       java -cp out test.TestQuanLyQuanAnUI
 */
public class QuanLyQuanAnUI extends JFrame {

    // --- Bài tập 4: thanh menu
    private JMenuBar thanhMenu = new JMenuBar();
    private JMenu thucDonMenu = new JMenu("Thuc don");
    private JMenu banMenu = new JMenu("Ban");
    private JMenu phieuMenu = new JMenu("Phieu");
    private JMenu baoCaoMenu = new JMenu("Bao cao");
    private JMenuItem miThemMon = new JMenuItem("Them mon");
    private JMenuItem miXoaMon = new JMenuItem("Xoa mon");
    private JMenuItem miTimMon = new JMenuItem("Tim mon");
    private JMenuItem miXemBan = new JMenuItem("Xem ban");
    private JMenuItem miXemPhieu = new JMenuItem("Xem phieu");
    private JMenuItem miThanhToan = new JMenuItem("Thanh toan");
    private JMenuItem miDoanhThu = new JMenuItem("Doanh thu");

    // --- Bài tập 4: popup menu cho areaPhieu
    private JPopupMenu popupPhieu = new JPopupMenu();
    private JMenuItem miPopupThemDong = new JMenuItem("Them dong mon");
    private JMenuItem miPopupBotDong = new JMenuItem("Bot dong dang chon");
    private JMenuItem miPopupGhiChu = new JMenuItem("Ghi chu cho mon");
    private JMenuItem miPopupXoaDong = new JMenuItem("Xoa dong");

    // --- Bài tập 1: năm layout
    private JLabel lblTieuDe = new JLabel("QUAN LY QUAN AN - THUC DON");
    private JPanel panelBen = new JPanel();
    private JPanel panelNut = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 4));
    private JPanel panelChinh = new JPanel();
    private CardLayout cardNoiDung = new CardLayout();
    private JButton btnThucDon = new JButton("Thuc don");
    private JButton btnBan = new JButton("Ban");
    private JButton btnPhieu = new JButton("Phieu");
    private JButton btnBaoCao = new JButton("Bao cao");
    private JLabel lblTongTien = new JLabel("Tong tien: 0 d");

    // --- Bài tập 1: panelForm GridLayout 3 x 2 (ba nhãn + ba ô nhập)
    private JPanel panelForm = new JPanel(new GridLayout(3, 2, 4, 4));
    private JTextField txtMa = new JTextField("U05", 6);
    private JTextField txtTen = new JTextField("Tra vai", 14);
    private JTextField txtGia = new JTextField("32000", 7);

    // --- Bài tập 3: ô chọn trong thẻ Thực đơn
    private JRadioButton rdoDoAn = new JRadioButton("Do an");
    private JRadioButton rdoDoUong = new JRadioButton("Do uong", true);
    private ButtonGroup nhomLoai = new ButtonGroup();
    private JComboBox<String> cboSize = new JComboBox<>(new String[]{"S", "M", "L"});
    private JCheckBox chkConBan = new JCheckBox("Con ban", true);

    // --- Bài tập 2: thanh nút và nhãn trạng thái
    private JButton btnThem = new JButton("Them");
    private JButton btnXoa = new JButton("Xoa");
    private JButton btnTim = new JButton("Tim");
    private JLabel lblTrangThai = new JLabel("San sang");

    // --- bốn thẻ của cardNoiDung
    private JTextArea areaThucDon = new JTextArea(8, 30);
    private JTextArea areaBan = new JTextArea(8, 30);
    private JTextArea areaPhieu = new JTextArea(8, 30);
    private JTextArea areaBaoCao = new JTextArea(8, 30);

    // --- dữ liệu
    private ArrayList<Mon> dsMon = new ArrayList<Mon>();
    private HashMap<String, Mon> monTheoMa = new HashMap<String, Mon>();
    private ArrayList<KhachHang> dsKhach = new ArrayList<KhachHang>();
    private ArrayList<Ban> dsBan = new ArrayList<Ban>();
    private ArrayList<PhieuGoiMon> dsPhieu = new ArrayList<PhieuGoiMon>();
    private PhieuGoiMon phieuDangMo;

    public QuanLyQuanAnUI(String title) {
        // TODO: hoàn thiện
    }

    public void showWindow() {
        // TODO: hoàn thiện
    }

    // ------------------------------------------------------------------ giao diện
    private void addControls() {
        // TODO: hoàn thiện
    }

    /** Thẻ Thực đơn: panelForm (GridLayout 3 x 2) + hàng ô chọn + areaThucDon. */
    private JPanel taoTheThucDon() {
        // TODO: hoàn thiện
        return null;
    }

    /** Một thẻ chỉ có vùng chữ (Bàn / Phiếu / Báo cáo). */
    private JPanel taoThe(JTextArea area) {
        // TODO: hoàn thiện
        return null;
    }

    // ------------------------------------------------------------------ sự kiện
    private void addEvents() {
        // TODO: hoàn thiện
    }

    // ------------------------------------------------------------------ xử lý nút / ô nhập
    /** Nút Them: đọc panelForm, chặn mã trùng / giá <= 0 rồi thêm vào dsMon + monTheoMa. */
    private void themMon() {
        // TODO: hoàn thiện
    }

    /** Nút Xoa: xoá món có mã đang gõ trong txtMa. */
    private void xoaMon() {
        // TODO: hoàn thiện
    }

    /** Nút Tim: tra monTheoMa theo mã trong txtMa. */
    private void timMonTheoMa() {
        // TODO: hoàn thiện
    }

    /** Nhấn Enter trong txtMa: rỗng thì báo, có mã thì tra như nút Tim. */
    private void traTheoTxtMa() {
        // TODO: hoàn thiện
    }

    /** Nối thêm một mẩu vào sau dòng trạng thái đang có (để còn thấy "Ban vua bam: ..."). */
    private void noiTrangThai(String them) {
        // TODO: hoàn thiện
    }

    // ------------------------------------------------------------------ popup
    private void popupThemDongMon() {
        // TODO: hoàn thiện
    }

    private void popupBotDongDangChon() {
        // TODO: hoàn thiện
    }

    private void popupGhiChuChoMon() {
        // TODO: hoàn thiện
    }

    private void popupXoaDong() {
        // TODO: hoàn thiện
    }

    private void thongBaoThanhToan() {
        // TODO: hoàn thiện
    }

    // ------------------------------------------------------------------ hiển thị
    /** Nhóm của món lấy theo lớp thực (đa hình): Do uong hay Do an. */
    private static String nhomCua(Mon m) {
        // TODO: hoàn thiện
        return "";
    }

    /** Size chỉ có ở DoUong; DoAn trả "-". */
    private static String sizeCua(Mon m) {
        // TODO: hoàn thiện
        return "";
    }

    /** Bảng chữ của thẻ Thực đơn: một dòng mỗi món trong dsMon. */
    private void hienThiThucDon() {
        // TODO: hoàn thiện
    }

    /** Thẻ Bàn: danh sách bàn của quán. */
    private void hienThiBan() {
        // TODO: hoàn thiện
    }

    /**
     * Bài tập 5 — bảng phiếu đa hình: cột Tien tính bằng p.getKhach().giamGia().
     * Cùng một vòng for nhưng KhachThuong (0%) và KhachVIP (10%) cho hai số khác nhau.
     */
    private void veBangPhieu(JTextArea area, ArrayList<PhieuGoiMon> ds) {
        // TODO: hoàn thiện
    }

    /** Thẻ Báo cáo: doanh thu tạm tính theo từng loại khách. */
    private void hienThiBaoCao() {
        // TODO: hoàn thiện
    }

    private void capNhatTongTien() {
        // TODO: hoàn thiện
    }

    // ------------------------------------------------------------------ dữ liệu mẫu
    private void fakeData() {
        // TODO: hoàn thiện
    }

    private void themMonVaoDs(String ma, String ten, String loai, String size, double gia) {
        // TODO: hoàn thiện
    }

    /** Dòng món chép đơn giá lúc gọi: donGia = m.tinhGia() của món trong thực đơn. */
    private DongMon dongMon(String maMon, int soLuong, String ghiChu) {
        // TODO: hoàn thiện
        return null;
    }
}
