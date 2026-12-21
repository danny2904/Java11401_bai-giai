package ui;

import model.DoAn;
import model.DoUong;
import model.Mon;

import javax.swing.*;
import java.awt.*;

/**
 * Buổi 7 — cửa sổ thêm món của ứng dụng QuanLyQuanAn (Bài tập 1 → 5).
 *
 * Bài tập 1: khung JFrame "Quan ly quan an", 820x560, panelForm ở NORTH,
 *            panelDanhSach ở CENTER; main gọi SwingUtilities.invokeLater.
 * Bài tập 2: thêm txtMa, txtTen, txtGia, btnThem, lblKetQua.
 * Bài tập 3: areaThucDon (setEditable(false)) trong JScrollPane; chkConBan;
 *            rdoDoAn/rdoDoUong gom trong buttonGroupDoAnDoUong; lblLoai, lblTrangThai.
 * Bài tập 4: cboSize, sliderGiam, lblSize, lblGiam.
 * Bài tập 5: themMon() chọn lớp con (radio Đồ ăn/Đồ uống -> new DoAn / new DoUong), đặt conBan
 *            rồi append một dòng vào areaThucDon; sliderGiam chỉ luyện ChangeListener.
 *
 * Chạy: javac --release 21 -d out src/model/*.java src/ui/*.java src/test/*.java
 *       java -cp out test.TestThemMonUI
 */
public class ThemMonUI extends JFrame {

    // --- Bài tập 2
    private JTextField txtMa = new JTextField(5);
    private JTextField txtTen = new JTextField(12);
    private JTextField txtGia = new JTextField(7);
    private JButton btnThem = new JButton("Them mon");
    private JLabel lblKetQua = new JLabel(" ");

    // --- Bài tập 3
    private JTextArea areaThucDon = new JTextArea(8, 30);
    private JCheckBox chkConBan = new JCheckBox("Con ban", true);
    private JRadioButton rdoDoAn = new JRadioButton("Do an", true);
    private JRadioButton rdoDoUong = new JRadioButton("Do uong");
    private ButtonGroup buttonGroupDoAnDoUong = new ButtonGroup();
    private JLabel lblLoai = new JLabel("Loai: Do an");
    private JLabel lblTrangThai = new JLabel("Con ban");

    // --- Bài tập 4
    private JComboBox<String> cboSize = new JComboBox<>(new String[]{"S", "M", "L"});
    private JSlider sliderGiam = new JSlider(0, 50, 0);
    private JLabel lblSize = new JLabel("Size: S");
    private JLabel lblGiam = new JLabel("Giam 0%");

    // --- hai JPanel của Bài tập 1
    private JPanel panelForm = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
    private JPanel panelDanhSach = new JPanel(new BorderLayout());

    public ThemMonUI() {
        // TODO: hoàn thiện
    }

    /** Bài tập 1: mở cửa sổ trên luồng sự kiện của Swing. */
    public static void main(String[] args) {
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

    private void capNhatLoai() {
        // TODO: hoàn thiện
    }

    /**
     * Bài tập 5: đọc form, tạo đối tượng lớp con đúng loại (DoAn / DoUong — biến kiểu Mon),
     * đặt conBan rồi append một dòng vào areaThucDon.
     * Giá trống hoặc không phải số -> "Gia phai la so"; dữ liệu sai -> "Du lieu khong hop le".
     */
    private void themMon() {
        // TODO: hoàn thiện
    }
}
