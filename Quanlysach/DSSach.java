import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.NoSuchElementException;

public class DSSach {
    private ArrayList<Sach> danhSach = new ArrayList<>();

    private int timViTri(String maSach) {
        if (maSach == null) {
            return -1;
        }
        for (int i = 0; i < danhSach.size(); i++) {
            if (danhSach.get(i).getMaSach().equalsIgnoreCase(maSach.trim())) {
                return i;
            }
        }
        return -1;
    }

    public void themSach(Sach sach) {
        if (sach == null) {
            throw new IllegalArgumentException("Sach khong duoc null.");
        }
        if (timViTri(sach.getMaSach()) != -1) {
            throw new IllegalArgumentException("Ma sach da ton tai.");
        }
        danhSach.add(sach);
    }
    // Nap chong: cung ten, khac danh sach tham so.

    public void themSach(String ma, String tieuDe, String tacGia, int nam,
                         Date ngayNhap, String nxb, double gia, int soLuong, boolean moi) {
        themSach(new SachGiaoKhoa(ma, tieuDe, tacGia, nam, ngayNhap, nxb, gia, soLuong, moi));
    }

    public void themSach(String ma, String tieuDe, String tacGia, int nam,
                         Date ngayNhap, String nxb, double gia, int soLuong, double thue) {
        themSach(new SachThamKhao(ma, tieuDe, tacGia, nam, ngayNhap, nxb, gia, soLuong, thue));
    }

    public Sach timKiemSach(String maSach) {
        int viTri = timViTri(maSach);
        if (viTri == -1) {
            throw new NoSuchElementException("Khong tim thay sach: " + maSach);
        }
        return danhSach.get(viTri);
    }

    public void suaSach(String maCu, Sach sachMoi) {
        int viTri = timViTri(maCu);
        if (viTri == -1) {
            throw new NoSuchElementException("Khong tim thay sach: " + maCu);
        }
        if (sachMoi == null) {
            throw new IllegalArgumentException("Sach moi khong duoc null.");
        }
        int viTriTrung = timViTri(sachMoi.getMaSach());
        if (viTriTrung != -1 && viTriTrung != viTri) {
            throw new IllegalArgumentException("Ma sach moi da ton tai.");
        }
        danhSach.set(viTri, sachMoi);
    }

    public void xoaSach(String maSach) {
        int viTri = timViTri(maSach);
        if (viTri == -1) {
            throw new NoSuchElementException("Khong tim thay sach: " + maSach);
        }
        danhSach.remove(viTri);
    }

    public int soSach() {
        return danhSach.size();
    }

    public void hienThi() {
        if (danhSach.isEmpty()) {
            System.out.println("Danh sach dang rong.");
            return;
        }
        for (Sach sach : danhSach) {
            sach.hienThiThongTin();
        }
    }

    public long tongSoLuong() {
        long tong = 0;
        for (Sach sach : danhSach) {
            tong += sach.getSoLuong();
        }
        return tong;
    }

    public double tongGiaTriNhapKho() {
        double tong = 0;
        for (Sach sach : danhSach) {
            tong += sach.tinhGiaTriNhapKho();
        }
        return tong;
    }

    public double tongPhiVanChuyen() {
        double tong = 0;
        for (Sach sach : danhSach) {
            tong += sach.tinhPhiVanChuyen();
        }
        return tong;
    }

    public double tongTienNhapKho() {
        return tongGiaTriNhapKho() + tongPhiVanChuyen();
    }

    public void hienThiPhanLoai() {
        if (danhSach.isEmpty()) {
            System.out.println("Danh sach dang rong.");
            return;
        }
        for (Sach sach : danhSach) {
            System.out.println(sach.getMaSach() + " | " + sach.getTieuDe()
                    + " | Gia: " + sach.phanLoaiGia()
                    + " | Ton kho: " + sach.phanLoaiTonKho());
        }
    }

    public double tongTienGiaoKhoa() {
        double tong = 0;
        for (Sach sach : danhSach) {
            if (sach instanceof SachGiaoKhoa) {
                tong += sach.tinhThanhTien();
            }
        }
        return tong;
    }

    public double tongTienThamKhao() {
        double tong = 0;
        for (Sach sach : danhSach) {
            if (sach instanceof SachThamKhao) {
                tong += sach.tinhThanhTien();
            }
        }
        return tong;
    }

    public double tongTienTatCa() {
        double tong = 0;
        for (Sach sach : danhSach) {
            tong += sach.tinhThanhTien();
        }
        return tong;
    }

    public double trungBinhDonGiaThamKhao() {
        double tong = 0;
        int dem = 0;
        for (Sach sach : danhSach) {
            if (sach instanceof SachThamKhao) {
                tong += sach.getDonGia();
                dem++;
            }
        }
        if (dem == 0) {
            throw new IllegalArgumentException("Chua co sach tham khao de tinh trung binh.");
        }
        return tong / dem;
    }

    public void xuatGiaoKhoaTheoNXB(String nhaXuatBan) {
        if (nhaXuatBan == null || nhaXuatBan.trim().isEmpty()) {
            throw new IllegalArgumentException("Nha xuat ban khong duoc rong.");
        }
        boolean timThay = false;
        for (Sach sach : danhSach) {
            if (sach instanceof SachGiaoKhoa
                    && sach.getNhaXuatBan().equalsIgnoreCase(nhaXuatBan.trim())) {
                sach.hienThiThongTin();
                timThay = true;
            }
        }
        if (!timThay) {
            throw new NoSuchElementException("Khong co sach giao khoa cua nha xuat ban nay.");
        }
    }

    public void ghiFile(String tenFile) throws IOException {
        BufferedWriter ghi = new BufferedWriter(new FileWriter(tenFile));
        try {
            SimpleDateFormat dinhDang = new SimpleDateFormat("dd/MM/yyyy");
            for (Sach sach : danhSach) {
                String loai;
                String rieng;
                if (sach instanceof SachGiaoKhoa) {
                    loai = "GK";
                    SachGiaoKhoa sgk = (SachGiaoKhoa) sach;
                    rieng = String.valueOf(sgk.isMoi());
                } else if (sach instanceof SachThamKhao) {
                    loai = "TK";
                    SachThamKhao stk = (SachThamKhao) sach;
                    rieng = String.valueOf(stk.getThue());
                } else {
                    throw new IOException("Loai sach chua ho tro ghi file.");
                }
                ghi.write(loai + ";" + sach.getMaSach() + ";" + sach.getTieuDe()
                        + ";" + sach.getTacGia() + ";" + sach.getNamXuatBan()
                        + ";" + dinhDang.format(sach.getNgayNhap()) + ";" + sach.getNhaXuatBan()
                        + ";" + sach.getDonGia() + ";" + sach.getSoLuong() + ";" + rieng);
                ghi.newLine();
            }
        } finally {
            ghi.close();
        }
    }

    public void docFile(String tenFile) throws IOException {
        DSSach tam = new DSSach();
        BufferedReader doc = new BufferedReader(new FileReader(tenFile));
        try {
            String dong;
            int soDong = 0;
            while ((dong = doc.readLine()) != null) {
                soDong++;
                try {
                    String[] cot = dong.split(";", -1);
                    if (cot.length != 10) {
                        throw new IllegalArgumentException("Moi dong phai co 10 cot.");
                    }
                    int nam = Integer.parseInt(cot[4].trim());
                    Date ngayNhap = Sach.chuyenNgay(cot[5].trim());
                    double gia = Double.parseDouble(cot[7].trim());
                    int soLuong = Integer.parseInt(cot[8].trim());
                    Sach sach;
                    if (cot[0].equals("GK")) {
                        if (!cot[9].equals("true") && !cot[9].equals("false")) {
                            throw new IllegalArgumentException("Tinh trang phai la true hoac false.");
                        }
                        sach = new SachGiaoKhoa(cot[1], cot[2], cot[3], nam, ngayNhap, cot[6],
                                gia, soLuong, Boolean.parseBoolean(cot[9]));
                    } else if (cot[0].equals("TK")) {
                        double thue = Double.parseDouble(cot[9].trim());
                        sach = new SachThamKhao(cot[1], cot[2], cot[3], nam, ngayNhap, cot[6], gia, soLuong, thue);
                    } else {
                        throw new IllegalArgumentException("Loai sach phai la GK hoac TK.");
                    }
                    tam.themSach(sach);
                } catch (IllegalArgumentException loi) {
                    throw new IOException("Du lieu loi tai dong " + soDong + ": " + loi.getMessage(), loi);
                }
            }
        } finally {
            doc.close();
        }
        danhSach = tam.danhSach;
    }
}
