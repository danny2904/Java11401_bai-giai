package model;

public class DoAn extends Mon {
    private String phanLoai;

    public DoAn() {
    }

    public DoAn(String ma, String ten, double giaGoc) {
        // TODO: super(ma, ten, giaGoc, true); gan phanLoai
    }

    public DoAn(String ma, String ten, double giaGoc, String phanLoai) {
        // TODO: super(...); gan phanLoai
    }

    public String getPhanLoai() { return phanLoai; }

    @Override
    public String toString() {
        // TODO: super.toString() + " - " + phanLoai
        return "";
    }
}
