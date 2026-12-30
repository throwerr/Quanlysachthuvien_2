import java.util.Date;

public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao(String maSach, String tieuDe, String tacGia, int namXuatBan,
                       Date ngayNhap, String nhaXuatBan, double donGia, int soLuong, double thue) {
        super(maSach, tieuDe, tacGia, namXuatBan, ngayNhap, nhaXuatBan, donGia, soLuong);
        setThue(thue);
    }

    public double getThue() {
        return thue;
    }

    public void setThue(double thue) {
        if (!Double.isFinite(thue) || thue < 0) {
            throw new IllegalArgumentException("Thue phai la so tien khong am.");
        }
        this.thue = thue;
    }

    @Override
    public double tinhThanhTien() {
        return getSoLuong() * getDonGia() + thue;
    }

    @Override
    public String toString() {
        return "[STK] " + super.toString() + " | Thue: " + thue
                + " | Thanh tien: " + tinhThanhTien();
    }
}
