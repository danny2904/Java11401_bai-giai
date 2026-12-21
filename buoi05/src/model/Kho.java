package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Buổi 5, Bài tập 5 — lớp generic Kho<T>: một kho chứa danh sách kiểu T.
 * Cùng một lớp dùng lại cho Mon, Ban, KhachHang... mà vẫn kiểm kiểu ngay lúc biên dịch.
 */
public class Kho<T> {
    private final List<T> ds = new ArrayList<>();

    public void them(T item) {
        // TODO: hoàn thiện
    }

    public T lay(int i) {
        // TODO: hoàn thiện
        return null;
    }

    /** Trả bản sao danh sách để nơi gọi không sửa được danh sách bên trong kho. */
    public List<T> layTatCa() {
        // TODO: hoàn thiện
        return null;
    }

    public int kichThuoc() {
        // TODO: hoàn thiện
        return 0;
    }

    public boolean xoa(T item) {
        // TODO: hoàn thiện
        return false;
    }

    public boolean rong() {
        // TODO: hoàn thiện
        return false;
    }

    public boolean co(T item) {
        // TODO: hoàn thiện
        return false;
    }
}
