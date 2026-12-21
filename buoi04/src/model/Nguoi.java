package model;

public class Nguoi {
    protected String ma;
    protected String ten;

    public Nguoi() {
    }

    public Nguoi(String ma, String ten) {
        // TODO: gan ma, ten; in mot dong cho biet Nguoi dang chay
    }

    public String getMa() { return ma; }
    public String getTen() { return ten; }

    public void inTen() {
        // TODO: in ten
    }

    @Override
    public String toString() {
        // TODO: "ma - ten"
        return "";
    }

    @Override
    public boolean equals(Object o) {
        // TODO: equals theo ma (this == o -> true; instanceof; ep kieu; so ma co kiem tra null)
        return false;
    }
}
