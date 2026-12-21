package model;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/**
 * Buổi 11 — lưu và đọc DuLieuQuanAn bằng luồng đối tượng; cả hai dùng try-with-resources
 * để luồng tự đóng khi rời khối try (kể cả khi có ngoại lệ).
 */
public class LuuTruDat {

    private LuuTruDat() {
        // TODO: hoàn thiện
    }

    /** Ghi trọn đối tượng DuLieuQuanAn vào tệp (mặc định quanan.dat). */
    public static void luu(String path, DuLieuQuanAn duLieu) throws IOException {
        // TODO: hoàn thiện
    }

    /** Đọc lại DuLieuQuanAn từ tệp; tệp thiếu hoặc hỏng thì ném IOException/ClassNotFoundException. */
    public static DuLieuQuanAn doc(String path) throws IOException, ClassNotFoundException {
        // TODO: hoàn thiện
        return null;
    }
}
