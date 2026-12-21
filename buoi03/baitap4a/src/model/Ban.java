package model;

public class Ban {
    private static final int SO_CHO_MAC_DINH = 2;
    private String maBan;
    private String khuVuc;
    private int sucChua;
    private boolean dangPhucVu;

    public Ban() {
        this("B00", "trong nha", SO_CHO_MAC_DINH);
    }

    public Ban(String maBan, String khuVuc, int sucChua) {
        this.maBan = maBan;
        this.khuVuc = khuVuc;
        this.sucChua = sucChua;   // Bai tap 2: goi setter de kiem tra
        this.dangPhucVu = false;
    }

    // getter + setter giu nhu Bai tap 2

    // TODO: @Override toString() -> maBan + " - " + khuVuc + " - " + sucChua + " cho"

    public void inThongTin() {
        // TODO: in bang getter
    }
}
