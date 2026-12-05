import java.util.Scanner;

public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao() {
    }

    public SachThamKhao(String maSach, String ngayNhap, double donGia,
                        int soLuong, String nhaXuatBan, double thue) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.thue = thue;
        tinhThanhTien();
    }

    @Override
    public void Nhap(Scanner sc) {
        super.Nhap(sc);
        System.out.print("Nhap tien thue: ");
        thue = sc.nextDouble();
        sc.nextLine();
        tinhThanhTien();
    }

    @Override
    public void tinhThanhTien() {
        this.thanhTien = soLuong * donGia + thue;
    }

    @Override
    public void Xuat() {
        super.Xuat();
        System.out.println("Thue: " + thue);
        System.out.println("Thanh tien: " + thanhTien);
        System.out.println("--------------------");
    }
}