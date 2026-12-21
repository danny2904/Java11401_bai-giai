package model;

public class DoUong extends Mon {
    private String size;

    public DoUong() {
    }

    public DoUong(String ma, String ten, double giaGoc, String size) {
        // TODO: super(ma, ten, giaGoc, true); gan size; in [DoUong] khoi tao
    }

    public String getSize() { return size; }

    @Override
    public String toString() {
        // TODO: super.toString() + " - " + size
        return "";
    }

    @Override
    public void inGia() {
        // TODO: ghi de inGia() cua Mon: in gia goc kem size
    }
}
