package ui;

import model.Ban;
import model.DongMon;
import model.DoUong;
import model.DuLieuQuanAn;
import model.KhachHang;
import model.KhachThuong;
import model.KhachVIP;
import model.LuuTruDat;
import model.Mon;
import model.PhieuGoiMon;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JFileChooser;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.Font;
import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;

/**
 * Buổi 11 — cửa sổ chính dùng lưu trữ đối tượng: menu Tệp có "Lưu dữ liệu" và "Đọc dữ liệu",
 * mở JFileChooser (mặc định quanan.dat) rồi gọi LuuTruDat.luu / LuuTruDat.doc.
 * Ba bảng thực đơn, bàn, phiếu nạp từ DuLieuQuanAn. Tệp hỏng thì báo JOptionPane, ứng dụng không sập.
 * Khuôn như các cửa sổ khác: constructor gọi addControls() → addEvents() → fakeData().
 */
public class ManHinhChinh extends JFrame {

    private DuLieuQuanAn duLieu = new DuLieuQuanAn();

    private DefaultTableModel dtmMon;
    private DefaultTableModel dtmBan;
    private DefaultTableModel dtmPhieu;
    private JTable tblMon;
    private JTable tblBan;
    private JTable tblPhieu;
    private JMenuItem miLuu;
    private JMenuItem miDoc;
    private JMenuItem miThoat;
    private JLabel lblTrangThai;

    public ManHinhChinh(String title) {
        // TODO: hoàn thiện
    }

    /** Chạy riêng cửa sổ: java -cp out ui.ManHinhChinh */
    public static void main(String[] args) {
        // TODO: hoàn thiện
    }

    public void showWindow() {
        // TODO: hoàn thiện
    }

    // ------------------------------------------------------------------ giao diện
    private void addControls() {
        // TODO: hoàn thiện
    }

    // ------------------------------------------------------------------ sự kiện
    private void addEvents() {
        // TODO: hoàn thiện
    }

    private void xuLyLuu() {
        // TODO: hoàn thiện
    }

    private void xuLyDoc() {
        // TODO: hoàn thiện
    }

    // ------------------------------------------------------------------ dữ liệu mẫu
    private void fakeData() {
        // TODO: hoàn thiện
    }

    /** Nạp lại ba bảng từ duLieu sau khi fakeData hoặc đọc tệp. */
    private void napLaiBang() {
        // TODO: hoàn thiện
    }
}
