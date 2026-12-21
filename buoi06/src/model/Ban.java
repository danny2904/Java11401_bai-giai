package model;

/**
 * Buổi 3–4 — bàn của quán: mã bàn, khu vực, sức chứa, đang phục vụ. Giữ từ buổi 4, buổi 5 không sửa.
 */
public class Ban {
    private static final int SO_CHO_MAC_DINH = 2;
    private String maBan;
    private String khuVuc;
    private int sucChua;
    private boolean dangPhucVu;

    public Ban() {
        // TODO: hoàn thiện
    }

    public Ban(String maBan, String khuVuc, int sucChua) {
        // TODO: hoàn thiện
    }

    public String getMaBan() { /* TODO: hoàn thiện */ return ""; }
    public String getKhuVuc() { /* TODO: hoàn thiện */ return ""; }
    public int getSucChua() { /* TODO: hoàn thiện */ return 0; }
    public boolean isDangPhucVu() { /* TODO: hoàn thiện */ return false; }

    public void setDangPhucVu(boolean dangPhucVu) { /* TODO: hoàn thiện */ }

    @Override
    public String toString() {
        // TODO: hoàn thiện
        return "";
    }

    @Override
    public boolean equals(Object o) {
        // TODO: hoàn thiện
        return false;
    }
}
