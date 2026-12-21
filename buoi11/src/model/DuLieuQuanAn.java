package model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Buổi 11 — một đối tượng gốc gom cả thực đơn, sơ đồ bàn và phiếu gọi món để ghi
 * một lần vào quanan.dat bằng ObjectOutputStream (implements Serializable).
 */
public class DuLieuQuanAn implements Serializable {

    private static final long serialVersionUID = 1L;

    private List<Mon> dsMon;
    private List<Ban> dsBan;
    private List<PhieuGoiMon> dsPhieu;

    public DuLieuQuanAn() {
        // TODO: hoàn thiện
    }

    public DuLieuQuanAn(List<Mon> dsMon, List<Ban> dsBan, List<PhieuGoiMon> dsPhieu) {
        // TODO: hoàn thiện
    }

    public List<Mon> getDsMon() {
        // TODO: hoàn thiện
        return null;
    }

    public void setDsMon(List<Mon> dsMon) {
        // TODO: hoàn thiện
    }

    public List<Ban> getDsBan() {
        // TODO: hoàn thiện
        return null;
    }

    public void setDsBan(List<Ban> dsBan) {
        // TODO: hoàn thiện
    }

    public List<PhieuGoiMon> getDsPhieu() {
        // TODO: hoàn thiện
        return null;
    }

    public void setDsPhieu(List<PhieuGoiMon> dsPhieu) {
        // TODO: hoàn thiện
    }

    @Override
    public String toString() {
        // TODO: hoàn thiện
        return "";
    }
}
