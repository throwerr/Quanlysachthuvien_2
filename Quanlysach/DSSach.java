import java.util.ArrayList;
public class DSSach {
    private ArrayList<Sach> danhSach = new ArrayList<>();
    public void themSach(Sach sach) {
        danhSach.add(sach);
    }
    public void themSach(String maSach, String ngayNhap, double donGia,
                         int soLuong, String nhaXuatBan, double thue) {
        SachThamKhao sach = new SachThamKhao(
            maSach, ngayNhap, donGia, soLuong, nhaXuatBan, thue
        );
        danhSach.add(sach);
    }
    public void themSach(String maSach, String ngayNhap, double donGia,
                         int soLuong, String nhaXuatBan, String tinhTrang) {
        SachGiaoKhoa sach = new SachGiaoKhoa(
            maSach, ngayNhap, donGia, soLuong, nhaXuatBan, tinhTrang
        );
        danhSach.add(sach);
    }

    public double tinhTongThanhTien() {
        double tong = 0;

        for (Sach sach : danhSach) {
            sach.tinhThanhTien();
            tong = tong + sach.getThanhTien();
        }

        return tong;
    }
}
