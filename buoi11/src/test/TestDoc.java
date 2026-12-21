package test;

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

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Buổi 11 — lớp có main chạy thử cả năm bài đọc ghi tệp:
 *   1. thucdon.txt     — FileOutputStream / FileInputStream, chép từng byte sang thucdon2.txt;
 *   2. thucdon.txt     — BufferedOutputStream / BufferedInputStream, flush rồi close;
 *   3. data/phieu.dat  — DataOutputStream / DataInputStream (writeUTF, writeDouble, writeBoolean);
 *   4. data/mon.dat    — ObjectOutputStream / ObjectInputStream cho ArrayList<Mon>;
 *   5. quanan.dat      — LuuTruDat.luu / doc với DuLieuQuanAn bằng try-with-resources.
 * Chạy tại thư mục gốc QuanLyQuanAn: javac -d out src/model/*.java src/ui/*.java src/test/*.java
 * rồi java -cp out test.TestDoc
 */
public class TestDoc {

    private static final File THU_MUC_DATA = new File("data");
    private static final String TEP_QUANAN = "quanan.dat";

    public static void main(String[] args) {
        // TODO: hoàn thiện
    }

    /** Tạo thư mục data bằng lớp File nếu chưa có. */
    private static void chuanBiThuMuc() {
        // TODO: hoàn thiện
    }

    // ------------------------------------------------------------------ Bài tập 1
    private static void bai1VanBan() throws IOException {
        // TODO: hoàn thiện
    }

    /** Đọc trọn tệp bằng FileInputStream theo khối byte rồi giải mã UTF-8 để in. */
    private static String docVanBan(File tep) throws IOException {
        // TODO: hoàn thiện
        return "";
    }

    private static int demDong(File tep) throws IOException {
        // TODO: hoàn thiện
        return 0;
    }

    // ------------------------------------------------------------------ Bài tập 2
    private static void bai2BoDem() throws IOException {
        // TODO: hoàn thiện
    }

    // ------------------------------------------------------------------ Bài tập 3
    private static void bai3DataStream() throws IOException {
        // TODO: hoàn thiện
    }

    // ------------------------------------------------------------------ Bài tập 4
    @SuppressWarnings("unchecked")
    private static void bai4ObjectStream() throws IOException, ClassNotFoundException {
        // TODO: hoàn thiện
    }

    // ------------------------------------------------------------------ Bài tập 5
    private static void bai5QuanAnDat() throws IOException, ClassNotFoundException {
        // TODO: hoàn thiện
    }

    // ------------------------------------------------------------------ dữ liệu mẫu
    /** Dữ liệu mẫu dùng chung cho Bài tập 3 và 5: 12 món, 6 bàn, 4 phiếu. */
    static DuLieuQuanAn duLieuMau() {
        // TODO: hoàn thiện
        return null;
    }
}
