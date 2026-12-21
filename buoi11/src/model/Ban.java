package model;

import java.io.Serializable;

/**
 * Buổi 9–10 — bàn của quán ăn: số bàn, khu vực (trong nhà / sân vườn), sức chứa, đang phục vụ.
 */
public class Ban implements Serializable {
    private static final long serialVersionUID = 1L;

    private String soBan;
    private String khuVuc;
    private int sucChua;
    private boolean dangPhucVu;

    public Ban() {
        // TODO: hoàn thiện
    }

    public Ban(String soBan, String khuVuc, int sucChua) {
        // TODO: hoàn thiện
    }

    public String getSoBan() {
        // TODO: hoàn thiện
        return "";
    }

    public void setSoBan(String soBan) {
        // TODO: hoàn thiện
    }

    public String getKhuVuc() {
        // TODO: hoàn thiện
        return "";
    }

    public void setKhuVuc(String khuVuc) {
        // TODO: hoàn thiện
    }

    public int getSucChua() {
        // TODO: hoàn thiện
        return 0;
    }

    public void setSucChua(int sucChua) {
        // TODO: hoàn thiện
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
}
