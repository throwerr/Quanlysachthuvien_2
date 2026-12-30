import java.io.IOException;
import java.util.Date;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {
    private static final Scanner nhap = new Scanner(System.in);

    private static String nhapChuoi(String thongBao) {
        System.out.print(thongBao);
        if (!nhap.hasNextLine()) {
            throw new IllegalStateException("Da het du lieu nhap.");
        }
        return nhap.nextLine().trim();
    }

    private static int nhapSoNguyen(String thongBao) {
        while (true) {
            try {
                return Integer.parseInt(nhapChuoi(thongBao));
            } catch (NumberFormatException loi) {
                System.out.println("Vui long nhap so nguyen, vi du 2024.");
            }
        }
    }

    private static double nhapSoThuc(String thongBao) {
        while (true) {
            try {
                double giaTri = Double.parseDouble(nhapChuoi(thongBao));
                if (!Double.isFinite(giaTri)) {
                    throw new NumberFormatException();
                }
                return giaTri;
            } catch (NumberFormatException loi) {
                System.out.println("Vui long nhap so hop le, dung dau cham cho phan thap phan.");
            }
        }
    }

    private static Sach nhapSach() {
        int loai = nhapSoNguyen("Loai sach (1: giao khoa, 2: tham khao): ");
        if (loai != 1 && loai != 2) {
            throw new IllegalArgumentException("Loai sach chi nhan 1 hoac 2.");
        }
        String ma = nhapChuoi("Ma sach: ");
        String tieuDe = nhapChuoi("Tieu de: ");
        String tacGia = nhapChuoi("Tac gia: ");
        int nam = nhapSoNguyen("Nam xuat ban: ");
        Date ngayNhap = Sach.chuyenNgay(nhapChuoi("Ngay nhap (dd/MM/yyyy): "));
        String nxb = nhapChuoi("Nha xuat ban: ");
        double gia = nhapSoThuc("Don gia: ");
        int soLuong = nhapSoNguyen("So luong: ");
        switch (loai) {
            case 1:
                int tinhTrang = nhapSoNguyen("Tinh trang (1: moi, 0: cu): ");
                if (tinhTrang != 0 && tinhTrang != 1) {
                    throw new IllegalArgumentException("Tinh trang chi nhan 0 hoac 1.");
                }
                return new SachGiaoKhoa(ma, tieuDe, tacGia, nam, ngayNhap, nxb, gia, soLuong, tinhTrang == 1);
            case 2:
                double thue = nhapSoThuc("Tien thue (so tien, khong phai %): ");
                return new SachThamKhao(ma, tieuDe, tacGia, nam, ngayNhap, nxb, gia, soLuong, thue);
            default:
                throw new IllegalArgumentException("Loai sach chi nhan 1 hoac 2.");
        }
    }

    private static void nhapNhieuSach(DSSach ds) {
        int n = nhapSoNguyen("So dau sach can nhap: ");
        if (n <= 0) {
            throw new IllegalArgumentException("So dau sach phai lon hon 0.");
        }
        int daNhap = 0;
        while (daNhap < n) {
            System.out.println("Nhap sach thu " + (daNhap + 1) + ":");
            try {
                ds.themSach(nhapSach());
                daNhap++;
            } catch (IllegalArgumentException loi) {
                System.out.println("Loi: " + loi.getMessage() + " Vui long nhap lai sach nay.");
            }
        }
        System.out.println("Da them " + n + " dau sach.");
    }

    private static void inMenu() {
        System.out.println("\n===== QUAN LY SACH =====");
        System.out.println("1. Them sach");
        System.out.println("2. Sua sach theo ma");
        System.out.println("3. Xoa sach theo ma");
        System.out.println("4. Tim sach theo ma");
        System.out.println("5. Hien thi danh sach");
        System.out.println("6. Thong ke tong tien tung loai va tat ca");
        System.out.println("7. Trung binh don gia sach tham khao");
        System.out.println("8. Xuat sach giao khoa theo nha xuat ban");
        System.out.println("9. Ghi SACH.TXT");
        System.out.println("10. Doc SACH.TXT (thay danh sach hien tai)");
        System.out.println("11. Nhap nhieu sach");
        System.out.println("12. Phan loai gia va ton kho");
        System.out.println("0. Thoat");
    }

    public static void main(String[] args) {
        DSSach ds = new DSSach();
        boolean tiepTuc = true;
        while (tiepTuc) {
            inMenu();
            try {
                int chon = nhapSoNguyen("Chon: ");
                switch (chon) {
                    case 1:
                        ds.themSach(nhapSach());
                        System.out.println("Da them sach.");
                        break;
                    case 2:
                        String maSua = nhapChuoi("Ma sach can sua: ");
                        System.out.println("Sach hien tai: " + ds.timKiemSach(maSua));
                        System.out.println("Nhap thong tin thay the:");
                        ds.suaSach(maSua, nhapSach());
                        System.out.println("Da sua sach.");
                        break;
                    case 3:
                        ds.xoaSach(nhapChuoi("Ma sach can xoa: "));
                        System.out.println("Da xoa sach.");
                        break;
                    case 4:
                        System.out.println(ds.timKiemSach(nhapChuoi("Ma sach can tim: ")));
                        break;
                    case 5:
                        ds.hienThi();
                        break;
                    case 6:
                        System.out.println("Tong tien giao khoa: " + ds.tongTienGiaoKhoa());
                        System.out.println("Tong tien tham khao: " + ds.tongTienThamKhao());
                        System.out.println("Tong tien tat ca: " + ds.tongTienTatCa());
                        System.out.println("Tong so luong: " + ds.tongSoLuong());
                        System.out.println("Gia tri nhap kho (don gia x so luong): " + ds.tongGiaTriNhapKho());
                        System.out.println("Phi van chuyen (5%): " + ds.tongPhiVanChuyen());
                        System.out.println("Tong tien nhap kho: " + ds.tongTienNhapKho());
                        break;
                    case 7:
                        System.out.println("Trung binh don gia STK: " + ds.trungBinhDonGiaThamKhao());
                        break;
                    case 8:
                        ds.xuatGiaoKhoaTheoNXB(nhapChuoi("Nha xuat ban: "));
                        break;
                    case 9:
                        ds.ghiFile("SACH.TXT");
                        System.out.println("Da ghi file.");
                        break;
                    case 10:
                        ds.docFile("SACH.TXT");
                        System.out.println("Da doc " + ds.soSach() + " dau sach.");
                        break;
                    case 11:
                        nhapNhieuSach(ds);
                        break;
                    case 12:
                        ds.hienThiPhanLoai();
                        break;
                    case 0:
                        tiepTuc = false;
                        break;
                    default:
                        System.out.println("Chuc nang khong hop le.");
                }
            } catch (IOException loi) {
                System.out.println("Loi file: " + loi.getMessage());
            } catch (IllegalArgumentException loi) {
                System.out.println("Loi du lieu: " + loi.getMessage());
            } catch (NoSuchElementException loi) {
                System.out.println("Loi: " + loi.getMessage());
            } catch (IllegalStateException loi) {
                System.out.println(loi.getMessage() + " Ket thuc chuong trinh.");
                break;
            }
        }
        nhap.close();
    }
}
