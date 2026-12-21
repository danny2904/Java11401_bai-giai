package model;

public class NhanVien extends Nguoi {
    private String ca;

    public NhanVien() {
    }

    public NhanVien(String ma, String ten, String ca) {
        // TODO: super(ma, ten); gan ca; in mot dong [NhanVien] khoi tao
    }

    public String getCa() { return ca; }

    @Override
    public String toString() {
        // TODO: super.toString() + " - " + ca
        return "";
    }
}
