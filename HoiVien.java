package app_gymm;

public class HoiVien {
    private int id;
    private String ten;
    private String sdt;
    private String ngaySinh;
    private String goiTap;

    // Constructor
    public HoiVien(int id, String ten, String sdt, String ngaySinh, String goiTap) {
        this.id = id;
        this.ten = ten;
        this.sdt = sdt;
        this.ngaySinh = ngaySinh;
        this.goiTap = goiTap;
    }

    // Getter & Setter
    public int getId() {
        return id;
    }

    public void setId(int id) { // nếu muốn cho phép chỉnh sửa ID
        this.id = id;
    }

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public String getSdt() {
        return sdt;
    }

    public void setSdt(String sdt) {
        this.sdt = sdt;
    }

    public String getNgaySinh() {
        return ngaySinh;
    }

    public void setNgaySinh(String ngaySinh) {
        this.ngaySinh = ngaySinh;
    }

    public String getGoiTap() {
        return goiTap;
    }

    public void setGoiTap(String goiTap) {
        this.goiTap = goiTap;
    }

    // Dùng để debug/log
    @Override
    public String toString() {
        return "HoiVien{" +
                "id=" + id +
                ", ten='" + ten + '\'' +
                ", sdt='" + sdt + '\'' +
                ", ngaySinh='" + ngaySinh + '\'' +
                ", goiTap='" + goiTap + '\'' +
                '}';
    }
}
