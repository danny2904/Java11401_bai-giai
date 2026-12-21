package model;

public class Mon {
    protected String ma;
    protected String ten;
    protected double giaGoc;
    protected boolean conBan;

    public Mon() {
    }

    public Mon(String ma, String ten, double giaGoc, boolean conBan) {
        // TODO: gan du bon thuoc tinh; in mot dong [Mon] khoi tao
    }

    public String getMa() { return ma; }
    public String getTen() { return ten; }
    public double getGiaGoc() { return giaGoc; }
    public boolean isConBan() { return conBan; }

    public void inMon() {
        // TODO: in ma - ten
    }

    // TODO: ba ban nap chong inGia(): inGia(); inGia(double heSo); inGia(String nhan)
    public void inGia() {
    }

    @Override
    public String toString() {
        // TODO: ma - ten - giaGoc
        return "";
    }

    @Override
    public boolean equals(Object o) {
        // TODO: equals theo ma
        return false;
    }
}
