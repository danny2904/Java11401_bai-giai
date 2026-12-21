package model;

/**
 * Bàn của quán ăn — lớp giữ từ buổi 3–4, buổi 9 dùng lại để dựng nhánh Bàn trên cayThucDon.
 * Khu vực để không dấu: "trong nha" / "san vuon" (cây trên giao diện hiện "Trong nha" / "San vuon").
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

    public String getMaBan() {
        // TODO: hoàn thiện
        return "";
    }

    public String getKhuVuc() {
        // TODO: hoàn thiện
        return "";
    }

    public int getSucChua() {
        // TODO: hoàn thiện
        return 0;
    }

    public boolean isDangPhucVu() {
        // TODO: hoàn thiện
        return false;
    }

    public void setDangPhucVu(boolean dangPhucVu) {
        // TODO: hoàn thiện
    }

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

    @Override
    public int hashCode() {
        // TODO: hoàn thiện
        return 0;
    }
}
