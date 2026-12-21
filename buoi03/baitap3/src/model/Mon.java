package model;

public class Mon {
    private String ma;
    private String ten;
    private double gia;
    private boolean conBan;

    public Mon() {
    }

    public Mon(String ma, String ten) {
        this(ma, ten, 0);
    }

    public Mon(String ma, String ten, double gia) {
        // TODO: gan ma, goi setTen/setGia, conBan = true
    }

    // TODO: getter getMa, getTen, getGia, isConBan

    // TODO: setTen khong nhan rong; setGia chi nhan > 0; setter tu choi thi in thong bao va giu gia tri cu

    public void inThongTin() {
        // TODO: in bang getter
    }
}
