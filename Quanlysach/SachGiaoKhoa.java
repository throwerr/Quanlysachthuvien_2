import java.util.Scanner;

public class SachGiaoKhoa extends Sach {
    private String tinhTrang;

    public SachGiaoKhoa() {
    }

    public SachGiaoKhoa(String maSach, String ngayNhap, double donGia,
                        int soLuong, String nhaXuatBan, String tinhTrang) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.tinhTrang = tinhTrang;
        tinhThanhTien(); // Tự động tính tiền khi khởi tạo có tham số
    }

    @Override
    public void Nhap(Scanner sc) {
        super.Nhap(sc);
        do {
            System.out.print("Nhap tinh trang (moi/cu): ");
            tinhTrang = sc.nextLine();
        } while (!tinhTrang.equalsIgnoreCase("moi")
                && !tinhTrang.equalsIgnoreCase("cu"));
        tinhThanhTien(); // Tính tiền ngay sau khi nhập xong
    }

    @Override
    public void tinhThanhTien() {
        if (tinhTrang.equalsIgnoreCase("moi")) {
            this.thanhTien = soLuong * donGia;
        } else {
            this.thanhTien = soLuong * donGia * 0.5;
        }
    }

    @Override
    public void Xuat() {
        super.Xuat();
        System.out.println("Tinh trang: " + tinhTrang);
        System.out.println("Thanh tien: " + thanhTien);
        System.out.println("--------------------");
    }
}