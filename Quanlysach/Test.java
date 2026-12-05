import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DSSach ds = new DSSach();
        int chon;

        do {
            System.out.println("\n========= QUAN LY THU VIEN =========");
            System.out.println("1. Them moi sach");
            System.out.println("2. Xoa sach theo ma");
            System.out.println("3. Cap nhat sach theo ma");
            System.out.println("4. Xuat danh sach sach");
            System.out.println("5. Thong ke theo loai sach");
            System.out.println("0. Thoat");
            System.out.print("Chon chuc nang: ");
            chon = sc.nextInt();
            sc.nextLine();

            switch (chon) {
                case 1:
                    ds.themSach(sc);
                    break;
                case 2:
                    ds.xoaSach(sc);
                    break;
                case 3:
                    ds.capNhatSach(sc);
                    break;
                case 4:
                    ds.xuatDanhSach();
                    break;
                case 5:
                    ds.thongKeTheoLoai();
                    break;
                case 0:
                    System.out.println("Da thoat chuong trinh.");
                    break;
                default:
                    System.out.println("Chuc nang khong hop le!");
            }
        } while (chon != 0);

        sc.close();
    }
}