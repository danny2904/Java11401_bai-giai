package ui;

import model.DoUong;
import model.Mon;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JSlider;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;

/**
 * Buổi 7 — form thêm món: nhập mã, tên, giá; chọn đồ ăn / đồ uống; chọn size, còn bán;
 * kéo slider giảm giá. Nút Thêm món đọc form rồi nối một dòng vào areaThucDon.
 * Khuôn: constructor gọi addControls() → addEvents().
 */
public class ThemMonUI extends JFrame {

    private JTextField txtMa;
    private JTextField txtTen;
    private JTextField txtGia;
    private JRadioButton rdoDoAn;
    private JRadioButton rdoDoUong;
    private JComboBox<String> cboSize;
    private JCheckBox chkConBan;
    private JSlider sliderGiam;
    private JLabel lblSize;
    private JLabel lblGiam;
    private JLabel lblKetQua;
    private JTextArea areaThucDon;
    private JButton btnThem;

    public ThemMonUI(String title) {
        // TODO: hoàn thiện
    }

    public void showWindow() {
        // TODO: hoàn thiện
    }

    private void addControls() {
        // TODO: hoàn thiện
    }

    private void addEvents() {
        // TODO: hoàn thiện
    }

    private void themMon() {
        // TODO: hoàn thiện
    }
}
