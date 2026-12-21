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
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeCellRenderer;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * Buổi 9 — cửa sổ chính QuanLyQuanAnUI ghép đủ: JTree thực đơn / bàn bên trái,
 * JTable món và JTable phiếu bên phải, form thêm món, hộp thoại JOptionPane,
 * JSplitPane chia khung và JFileChooser chọn tệp.
 *
 * Bài tập 1: xacNhanXoa(String doiTuong) dùng showConfirmDialog YES_NO_OPTION, gắn vào
 *            nút Xoá và nút Thoát; showMessageDialog "Da xoa mon M03"; nút Tìm showInputDialog.
 * Bài tập 2: JSplitPane ngang (cây | phải), phải chia dọc bằng JSplitPane (tableMon trên,
 *            form dưới), dividerLocation 300, oneTouchExpandable, resizeWeight 0.7.
 * Bài tập 3: dtmMon 4 cột Ma, Ten, Loai, Gia nạp 12 món bằng napBangThucDon gọi m.tinhGia();
 *            dtmPhieu 4 cột Mon, So luong, Don gia, Thanh tien; bấm dòng tableMon thì đổ
 *            mã, tên, giá lên form; nút Xoá kiểm tra dòng đang chọn rồi hỏi xacNhanXoa.
 * Bài tập 4: cayThucDon gốc "Quan an" → nMon (nDoAn, nDoUong) / nBan (nTrong, nSan),
 *            mỗi nút lá giữ cả đối tượng Mon / Ban; TreeSelectionListener lọc dtmMon khi
 *            bấm nút nhóm (getLevel() == 2).
 * Bài tập 5: ghép cây + bảng + form, nút Chon tep mở JFileChooser lọc *.dat.
 *
 * Chạy: javac --release 21 -d out src/model/*.java src/ui/*.java src/test/*.java
 *       java -cp out test.TestQuanLyQuanAnUI
 */
public class QuanLyQuanAnUI extends JFrame {

    // --- thanh menu (giữ từ buổi 8)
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

    // --- popup menu cho bảng phiếu (giữ từ buổi 8, buổi 9 gắn vào tablePhieu)
    private JPopupMenu popupPhieu = new JPopupMenu();
    private JMenuItem miPopupThemDong = new JMenuItem("Them dong mon");
    private JMenuItem miPopupBotDong = new JMenuItem("Bot dong dang chon");
    private JMenuItem miPopupGhiChu = new JMenuItem("Ghi chu cho mon");
    private JMenuItem miPopupXoaDong = new JMenuItem("Xoa dong");

    // --- Bài tập 2: hai thanh chia
    private JSplitPane splitNgang;
    private JSplitPane splitPhai;

    // --- Bài tập 4: cây thực đơn và bàn
    private DefaultMutableTreeNode goc;
    private DefaultMutableTreeNode nMon, nDoAn, nDoUong;
    private DefaultMutableTreeNode nBan, nTrong, nSan;
    private JTree treeThucDon;

    // --- Bài tập 3: hai bảng
    private DefaultTableModel dtmMon;
    private JTable tableMon;
    private DefaultTableModel dtmPhieu;
    private JTable tablePhieu;

    // --- form thêm món
    private JPanel panelForm = new JPanel(new BorderLayout(6, 4));
    private JTextField txtMa = new JTextField(6);
    private JTextField txtTen = new JTextField(14);
    private JTextField txtGia = new JTextField(7);
    private JRadioButton rdoDoAn = new JRadioButton("Do an");
    private JRadioButton rdoDoUong = new JRadioButton("Do uong", true);
    private ButtonGroup nhomLoai = new ButtonGroup();
    private JComboBox<String> cboSize = new JComboBox<>(new String[]{"S", "M", "L"});
    private JCheckBox chkConBan = new JCheckBox("Con ban", true);
    private JSlider sliderGiam = new JSlider(0, 50, 0);

    // --- thanh nút ở đáy
    private JPanel panelNut = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 4));
    private JButton btnThem = new JButton("Them mon");
    private JButton btnXoa = new JButton("Xoa mon");
    private JButton btnTim = new JButton("Tim mon");
    private JButton btnThoat = new JButton("Thoat");
    private JButton btnChonTep = new JButton("Chon tep");
    private JLabel lblTrangThai = new JLabel("San sang");

    // --- dữ liệu
    private ArrayList<Mon> dsMon = new ArrayList<Mon>();
    private HashMap<String, Mon> monTheoMa = new HashMap<String, Mon>();
    private ArrayList<KhachHang> dsKhach = new ArrayList<KhachHang>();
    private ArrayList<Ban> dsBan = new ArrayList<Ban>();
    private ArrayList<PhieuGoiMon> dsPhieu = new ArrayList<PhieuGoiMon>();
    private PhieuGoiMon phieuDangMo;

    /** Hai danh sách song song với hai cột đầu của tableMon: dòng thứ i ứng với phần tử thứ i. */
    private ArrayList<Mon> dsMonDangXem = new ArrayList<Mon>();
    private ArrayList<Ban> dsBanDangXem = new ArrayList<Ban>();
    private boolean dangXemBan = false;
    /** Đang đổ dữ liệu lên form thì các listener của ô chọn không được ghi đè lblTrangThai. */
    private boolean dangDoDuLieu = false;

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

    /** Nút cây hiện "ma - ten" cho nút lá là Mon, "ma ban - suc chua" cho nút lá là Ban. */
    private static class CayRenderer extends DefaultTreeCellRenderer {
        @Override
        public Component getTreeCellRendererComponent(JTree tree, Object value, boolean sel,
                boolean expanded, boolean leaf, int row, boolean hasFocus) {
            super.getTreeCellRendererComponent(tree, value, sel, expanded, leaf, row, hasFocus);
            if (value instanceof DefaultMutableTreeNode) {
                Object uo = ((DefaultMutableTreeNode) value).getUserObject();
                if (uo instanceof Mon) {
                    Mon m = (Mon) uo;
                    setText(m.getMa() + " - " + m.getTen());
                } else if (uo instanceof Ban) {
                    Ban b = (Ban) uo;
                    setText(b.getMaBan() + " - " + b.getSucChua() + " cho");
                }
            }
            return this;
        }
    }

    // ------------------------------------------------------------------ sự kiện
    private void addEvents() {
        // TODO: hoàn thiện
    }

    // ------------------------------------------------------------------ Bài tập 1: hộp thoại
    /** Hỏi xác nhận trước khi xoá — YES mới trả về true. */
    private boolean xacNhanXoa(String doiTuong) {
        // TODO: hoàn thiện
        return false;
    }

    private void thoat() {
        // TODO: hoàn thiện
    }

    /** Nút Tim: showInputDialog hỏi mã món; bấm Cancel hoặc X trả về null nên phải kiểm tra. */
    private void timMon() {
        // TODO: hoàn thiện
    }

    // ------------------------------------------------------------------ Bài tập 4: cây
    /** Dựng lại cây từ dsMon và dsBan; nút lá giữ CẢ đối tượng Mon / Ban. */
    private void dungCay() {
        // TODO: hoàn thiện
    }

    /**
     * Nút gốc (getLevel() 0) và hai nhánh Mon, Ban (getLevel() 1): KHÔNG đổi bảng.
     * Bốn nút nhóm (getLevel() == 2): lọc bảng theo nhóm. Nút lá (getLevel() == 3):
     * lọc nhóm của nó rồi chọn luôn dòng tương ứng trong bảng.
     */
    private void xuLyChonCay() {
        // TODO: hoàn thiện
    }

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

    // ------------------------------------------------------------------ Bài tập 3: hai bảng
    /** Nạp lại toàn bộ 12 món của dsMon vào dtmMon — cột Gia gọi m.tinhGia(). */
    private void napBangThucDon() {
        // TODO: hoàn thiện
    }

    /** Nạp dtmMon bốn cột Ma, Ten, Loai, Gia; nhom == null là cả 12 món. */
    private void napBangTheoNhom(String nhom) {
        // TODO: hoàn thiện
    }

    /** Bấm nhóm Trong nha / San vuon: tableMon hiện các bàn theo khu vực. */
    private void napBangBan(String khuVuc) {
        // TODO: hoàn thiện
    }

    /** Nạp dtmPhieu từ danh sách DongMon của một phiếu. */
    private void napBangPhieu(PhieuGoiMon p) {
        // TODO: hoàn thiện
    }

    /** Chọn dòng i của tableMon; i chưa chọn thì getSelectedRow() trả -1. */
    private void chonDongTheoMa(String ma) {
        // TODO: hoàn thiện
    }

    /** Bấm dòng tableMon: đổ mã, tên, giá (và các ô chọn) lên panelForm. */
    private void doDuLieuLenForm() {
        // TODO: hoàn thiện
    }

    // ------------------------------------------------------------------ xử lý nút
    private void themMon() {
        // TODO: hoàn thiện
    }

    /**
     * Nút Xoá: chưa chọn dòng nào thì báo "Chua chon mon nao"; chọn rồi thì hỏi
     * xacNhanXoa trước khi dtmMon.removeRow(row), xong báo "Da xoa mon <ma>".
     */
    private void xoaMon() {
        // TODO: hoàn thiện
    }

    /** Nhấn Enter trong txtMa: rỗng thì báo, có mã thì tra monTheoMa. */
    private void traTheoTxtMa() {
        // TODO: hoàn thiện
    }

    // ------------------------------------------------------------------ popup trên bảng phiếu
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

    // ------------------------------------------------------------------ Bài tập 5: chọn tệp
    /** Nút Chon tep: showSaveDialog, lọc *.dat, in tên tệp ra lblTrangThai. */
    private void chonTep() {
        // TODO: hoàn thiện
    }

    private void thongBaoThanhToan() {
        // TODO: hoàn thiện
    }

    private String tienCaQuan() {
        // TODO: hoàn thiện
        return "";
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
