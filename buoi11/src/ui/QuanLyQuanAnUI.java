package ui;

import model.Ban;
import model.BaoCao;
import model.DoAn;
import model.DoUong;
import model.DongMon;
import model.KhachHang;
import model.KhachThuong;
import model.KhachVIP;
import model.KhoCSDL;
import model.Mon;
import model.PhieuGoiMon;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.JTree;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Buổi 9–10 — cửa sổ chính của ứng dụng quản lý món ăn.
 * Bên trái là cây thực đơn / bàn; bên phải là bảng thực đơn kèm form và thanh nút.
 * Hai nút Lưu CSDL / Đọc CSDL gọi KhoCSDL (JDBC SQLite) và bắt SQLException để ứng dụng
 * không sập khi thiếu jar sqlite-jdbc. Khuôn: constructor gọi addControls() → addEvents() → fakeData().
 */
public class QuanLyQuanAnUI extends JFrame {

    private final ArrayList<Mon> dsMon = new ArrayList<Mon>();
    private final ArrayList<Ban> dsBan = new ArrayList<Ban>();
    private final ArrayList<PhieuGoiMon> dsPhieu = new ArrayList<PhieuGoiMon>();

    /** Các món đang hiện trên bảng (có thể đã lọc theo nhánh cây). */
    private final ArrayList<Mon> dsHienThi = new ArrayList<Mon>();

    private DefaultTableModel dtmMon;
    private JTable tblMon;
    private JTree cayThucDon;
    private JTextField txtMa;
    private JTextField txtTen;
    private JTextField txtGia;
    private JComboBox<String> cboLoai;
    private JComboBox<String> cboSize;
    private JButton btnThem;
    private JButton btnXoa;
    private JButton btnLuuCSDL;
    private JButton btnDocCSDL;
    private JMenuItem miThem;
    private JMenuItem miXoa;
    private JMenuItem miLuuCSDL;
    private JMenuItem miDocCSDL;
    private JMenuItem miTopMon;
    private JMenuItem miThoat;
    private JLabel lblTrangThai;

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

    private JMenuBar taoThanhMenu() {
        // TODO: hoàn thiện
        return null;
    }

    // ------------------------------------------------------------------ sự kiện
    private void addEvents() {
        // TODO: hoàn thiện
    }

    // ------------------------------------------------------------------ thêm / xoá
    private void themMon() {
        // TODO: hoàn thiện
    }

    private void xoaMon() {
        // TODO: hoàn thiện
    }

    private void doLenForm() {
        // TODO: hoàn thiện
    }

    // ------------------------------------------------------------------ JDBC
    private void luuCSDL() {
        // TODO: hoàn thiện
    }

    private void docCSDL() {
        // TODO: hoàn thiện
    }

    // ------------------------------------------------------------------ báo cáo Stream
    private void baoCaoTopMon() {
        // TODO: hoàn thiện
    }

    private String tenMon(String ma) {
        // TODO: hoàn thiện
        return "";
    }

    // ------------------------------------------------------------------ cây và bảng
    private void locTheoCay() {
        // TODO: hoàn thiện
    }

    private String loaiCua(Mon m) {
        // TODO: hoàn thiện
        return "";
    }

    private void napBangMon() {
        // TODO: hoàn thiện
    }

    // ------------------------------------------------------------------ dữ liệu mẫu
    private void fakeData() {
        // TODO: hoàn thiện
    }
}
