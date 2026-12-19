public class SanPham {
    private String ma;
    private String ten;
    private int namBH;
    private float gia;
    private int soLuong;
    private String danhMuc;

    public SanPham(String ma, String ten, int namBH, float gia, int soLuong, String danhMuc) {
        this.ma = ma;
        this.ten = ten;
        this.namBH = namBH;
        this.gia = gia;
        this.soLuong = soLuong;
        this.danhMuc = danhMuc;
    }

    public String getMa() {
        return ma;
    }

    public String getTen() {
        return ten;
    }

    public int getNamBH() {
        return namBH;
    }

    public float getGia() {
        return gia;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public String getDanhMuc() {
        return danhMuc;
    }

    public void setMa(String ma) {
        this.ma = ma;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public void setNamBH(int namBH) {
        this.namBH = namBH;
    }

    public void setGia(float gia) {
        this.gia = gia;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public void setDanhMuc(String danhMuc) {
        this.danhMuc = danhMuc;
    }
}
