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
        this.sucChua = sucChua;
        this.dangPhucVu = false;
    }

    public String getMaBan() { return maBan; }
    public String getKhuVuc() { return khuVuc; }
    public int getSucChua() { return sucChua; }
    public boolean isDangPhucVu() { return dangPhucVu; }

    public void setDangPhucVu(boolean dangPhucVu) { this.dangPhucVu = dangPhucVu; }

    @Override
    public String toString() {
        // TODO: maBan - khuVuc - sucChua " cho"
        return "";
    }

    @Override
    public boolean equals(Object o) {
        // TODO: equals theo maBan
        return false;
    }
}
