import java.util.ArrayList;
import java.util.Scanner;

public class DSSach {
    private ArrayList<Sach> danhSach = new ArrayList<>();

    // 1. Thêm mới sách
    public void themSach(Scanner sc) {
        System.out.print("Chon loai sach muon them (1 - Sach Giao Khoa, 2 - Sach Tham Khao): ");
        int loai = sc.nextInt();
        sc.nextLine();

        Sach s;
        if (loai == 1) {
            s = new SachGiaoKhoa();
        } else if (loai == 2) {
            s = new SachThamKhao();
        } else {
            System.out.println("Lua chon khong hop le!");
            return;
        }

        s.Nhap(sc);
        danhSach.add(s);
        System.out.println("-> Them sach thanh cong!");
    }

    // 2. Xóa sách theo mã
    public void xoaSach(Scanner sc) {
        System.out.print("Nhap ma sach can xoa: ");
        String ma = sc.nextLine();

        for (int i = 0; i < danhSach.size(); i++) {
            if (danhSach.get(i).getMaSach().equalsIgnoreCase(ma)) {
                danhSach.remove(i);
                System.out.println("-> Da xoa sach co ma: " + ma);
                return;
            }
        }
        System.out.println("-> Khong tim thay ma sach nay!");
    }

    // 3. Cập nhật thông tin sách theo mã
    public void capNhatSach(Scanner sc) {
        System.out.print("Nhap ma sach can cap nhat: ");
        String ma = sc.nextLine();

        for (Sach s : danhSach) {
            if (s.getMaSach().equalsIgnoreCase(ma)) {
                System.out.println("Nhap thong tin moi cho sach:");
                s.Nhap(sc); // Tự động gọi đúng hàm Nhap() của lớp con tương ứng
                System.out.println("-> Cap nhat thanh cong!");
                return;
            }
        }
        System.out.println("-> Khong tim thay ma sach nay!");
    }

    // 4. Xuất toàn bộ danh sách
    public void xuatDanhSach() {
        if (danhSach.isEmpty()) {
            System.out.println("Danh sach rong!");
            return;
        }
        System.out.println("\n===== DANH SACH SACH TRONG THU VIEN =====");
        for (Sach s : danhSach) {
            s.Xuat();
        }
    }

    // 5. Thống kê số lượng và tổng thành tiền theo từng loại sách
    public void thongKeTheoLoai() {
        int soLuongSGK = 0, soLuongSTK = 0;
        double tongTienSGK = 0, tongTienSTK = 0;

        for (Sach s : danhSach) {
            if (s instanceof SachGiaoKhoa) {
                soLuongSGK++;
                tongTienSGK += s.getThanhTien();
            } else if (s instanceof SachThamKhao) {
                soLuongSTK++;
                tongTienSTK += s.getThanhTien();
            }
        }

        System.out.println("\n===== THONG KE THEO LOAI SACH =====");
        System.out.println("1. Sach Giao Khoa: " + soLuongSGK + " dau sach | Tong thanh tien: " + tongTienSGK);
        System.out.println("2. Sach Tham Khao: " + soLuongSTK + " dau sach | Tong thanh tien: " + tongTienSTK);
    }
}
