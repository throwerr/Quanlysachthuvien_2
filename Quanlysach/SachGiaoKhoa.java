import java.util.Date;

public class SachGiaoKhoa extends Sach {
    private boolean moi;

    public SachGiaoKhoa(String maSach, String tieuDe, String tacGia, int namXuatBan,
                       Date ngayNhap, String nhaXuatBan, double donGia, int soLuong, boolean moi) {
        super(maSach, tieuDe, tacGia, namXuatBan, ngayNhap, nhaXuatBan, donGia, soLuong);
        setMoi(moi);
    }

    public boolean isMoi() {
        return moi;
    }

    public void setMoi(boolean moi) {
        this.moi = moi;
    }

    @Override
    public double tinhThanhTien() {
        if (moi) {
            return getSoLuong() * getDonGia();
        }
        return getSoLuong() * getDonGia() * 0.5;
    }

    @Override
    public String toString() {
        String tinhTrang = "Cu";
        if (moi) {
            tinhTrang = "Moi";
        }
        return "[SGK] " + super.toString() + " | " + tinhTrang
                + " | Thanh tien: " + tinhThanhTien();
    }
}
