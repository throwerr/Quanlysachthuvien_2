import java.util.Scanner;
public class Test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DSSach ds = new DSSach();
        int chon;

        do {
            System.out.println("\n1. Tao truoc mot doi tuong Sach roi them vao thu vien");
            System.out.println("2. Tao va them SachThamKhao");
            System.out.println("3. Tao va them SachGiaoKhoa");
            System.out.println("4. Tinh tong thanh tien cac sach");
            System.out.println("0. Thoat");
            System.out.print("Chon: ");
            chon = sc.nextInt();
            sc.nextLine();

            if (chon == 1) {
                System.out.println("Chon loai sach: 1. Sach giao khoa  2. Sach tham khao");
                int loaiSach = sc.nextInt();
                sc.nextLine();

                Sach sachCoSan = null;
                if (loaiSach == 1) {
                    sachCoSan = new SachGiaoKhoa();
                } else if (loaiSach == 2) {
                    sachCoSan = new SachThamKhao();
                }

                if (sachCoSan != null) {
                    sachCoSan.Nhap(sc);
                    ds.themSach(sachCoSan);
                    System.out.println("Da them sach.");
                } else {
                    System.out.println("Loai sach khong hop le.");
                }
            } else if (chon == 2) {
                System.out.print("Ma sach: ");
                String ma = sc.nextLine();

                System.out.print("Ngay nhap: ");
                String ngay = sc.nextLine();

                System.out.print("Don gia: ");
                double donGia = sc.nextDouble();

                System.out.print("So luong: ");
                int soLuong = sc.nextInt();
                sc.nextLine();

                System.out.print("Nha xuat ban: ");
                String nhaXuatBan = sc.nextLine();

                System.out.print("Thue: ");
                double thue = sc.nextDouble();
                sc.nextLine();

                ds.themSach(ma, ngay, donGia, soLuong, nhaXuatBan, thue);
                System.out.println("Da them sach tham khao.");
            } else if (chon == 3) {
                System.out.print("Ma sach: ");
                String ma = sc.nextLine();

                System.out.print("Ngay nhap: ");
                String ngay = sc.nextLine();

                System.out.print("Don gia: ");
                double donGia = sc.nextDouble();

                System.out.print("So luong: ");
                int soLuong = sc.nextInt();
                sc.nextLine();

                System.out.print("Nha xuat ban: ");
                String nhaXuatBan = sc.nextLine();

                System.out.print("Tinh trang (moi/cu): ");
                String tinhTrang = sc.nextLine();

                ds.themSach(
                    ma, ngay, donGia, soLuong, nhaXuatBan, tinhTrang
                );
                System.out.println("Da them sach giao khoa.");
            } else if (chon == 4) {
                System.out.println(
                    "Tong thanh tien: " + ds.tinhTongThanhTien()
                );
            } else if (chon != 0) {
                System.out.println("Lua chon khong hop le.");
            }
        } while (chon != 0);

        sc.close();
    }
}
