package test;

/**
 * Buổi 6, Bài tập 4 — đồng hồ chờ món: in 5 về 1 mỗi giây rồi báo món đã sẵn sàng.
 * run() của Runnable chạy trên luồng mới khi gọi Thread.start(); nếu gọi run() trực tiếp
 * thì nó chạy trên luồng chính như một lời gọi phương thức bình thường.
 * Biến static dem dùng cho phần đếm: tangDem() có synchronized nên an toàn khi hai luồng cùng gọi.
 */
public class DemGio implements Runnable {
    /** Biến đếm dùng chung cho hai luồng ở bài tập 4 — mỗi luồng tăng 1000 lần. */
    public static int dem = 0;

    private String nhan;

    public DemGio() {
        // TODO: hoàn thiện
    }

    public DemGio(String nhan) {
        // TODO: hoàn thiện
    }

    /** Tăng biến dem an toàn cho nhiều luồng: cả phương thức static synchronized khoá DemGio.class. */
    public static synchronized void tangDem() {
        // TODO: hoàn thiện
    }

    @Override
    public void run() {
        // TODO: hoàn thiện
    }
}
