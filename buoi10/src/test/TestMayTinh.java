package test;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Buổi 10 — ba ca JUnit 5 mẫu của deck cho lớp MayTinh.
 * MayTinh là ví dụ nhỏ trong bài học (không phải lớp nghiệp vụ của ứng dụng),
 * giữ gọn trong tệp test này để cây tệp khớp phiếu.
 */
public class TestMayTinh {

    static class MayTinh {
        public int cong(int a, int b) {
            // TODO: hoàn thiện
            return 0;
        }

        public int chia(int a, int b) {
            // TODO: hoàn thiện
            return 0;
        }
    }

    private final MayTinh mt = new MayTinh();

    @Test
    void congThuong() {
        // TODO: hoàn thiện
    }

    @Test
    void chiaHet() {
        // TODO: hoàn thiện
    }

    @Test
    void chiaChoKhongThiNemNgoaiLe() {
        // TODO: hoàn thiện
    }
}
