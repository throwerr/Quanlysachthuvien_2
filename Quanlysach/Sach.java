import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public abstract class Sach implements ITinhTien {
    private String maSach;
    private String tieuDe;
    private String tacGia;
    private int namXuatBan;
    private Date ngayNhap;
    private String nhaXuatBan;
    private double donGia;
    private int soLuong;

    public Sach(String maSach, String tieuDe, String tacGia, int namXuatBan,
                Date ngayNhap, String nhaXuatBan, double donGia, int soLuong) {
        setMaSach(maSach);
        setTieuDe(tieuDe);
        setTacGia(tacGia);
        setNamXuatBan(namXuatBan);
        setNgayNhap(ngayNhap);
        setNhaXuatBan(nhaXuatBan);
        setDonGia(donGia);
        setSoLuong(soLuong);
    }

    private String kiemTraChuoi(String giaTri, String tenTruong) {
        if (giaTri == null || giaTri.trim().isEmpty()) {
            throw new IllegalArgumentException(tenTruong + " khong duoc rong.");
        }
        if (giaTri.contains(";") || giaTri.contains("\n") || giaTri.contains("\r")) {
            throw new IllegalArgumentException(tenTruong + " khong duoc chua dau ; hoac xuong dong.");
        }
        return giaTri.trim();
    }

    public String getMaSach() {
        return maSach;
    }

    public void setMaSach(String maSach) {
        this.maSach = kiemTraChuoi(maSach, "Ma sach");
    }

    public String getTieuDe() {
        return tieuDe;
    }

    public void setTieuDe(String tieuDe) {
        this.tieuDe = kiemTraChuoi(tieuDe, "Tieu de");
    }

    public String getTacGia() {
        return tacGia;
    }

    public void setTacGia(String tacGia) {
        this.tacGia = kiemTraChuoi(tacGia, "Tac gia");
    }

    public int getNamXuatBan() {
        return namXuatBan;
    }

    public void setNamXuatBan(int namXuatBan) {
        int namHienTai = Calendar.getInstance().get(Calendar.YEAR);
        if (namXuatBan < 1500 || namXuatBan > namHienTai) {
            throw new IllegalArgumentException("Nam xuat ban phai tu 1500 den nam hien tai.");
        }
        this.namXuatBan = namXuatBan;
    }

    public Date getNgayNhap() {
        return new Date(ngayNhap.getTime());
    }

    public void setNgayNhap(Date ngayNhap) {
        if (ngayNhap == null) {
            throw new IllegalArgumentException("Ngay nhap khong duoc null.");
        }
        this.ngayNhap = new Date(ngayNhap.getTime());
    }

    public static Date chuyenNgay(String chuoi) {
        if (chuoi == null) {
            throw new IllegalArgumentException("Ngay nhap khong duoc rong.");
        }
        SimpleDateFormat dinhDang = new SimpleDateFormat("dd/MM/yyyy");
        dinhDang.setLenient(false);
        try {
            Date ngay = dinhDang.parse(chuoi);
            if (!dinhDang.format(ngay).equals(chuoi)) {
                throw new IllegalArgumentException("Ngay phai dung dd/MM/yyyy.");
            }
            return ngay;
        } catch (ParseException loi) {
            throw new IllegalArgumentException("Ngay khong hop le, can nhap dd/MM/yyyy.");
        }
    }

    public String getNhaXuatBan() {
        return nhaXuatBan;
    }

    public void setNhaXuatBan(String nhaXuatBan) {
        this.nhaXuatBan = kiemTraChuoi(nhaXuatBan, "Nha xuat ban");
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        if (!Double.isFinite(donGia) || donGia <= 0) {
            throw new IllegalArgumentException("Don gia phai lon hon 0.");
        }
        this.donGia = donGia;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        if (soLuong < 0) {
            throw new IllegalArgumentException("So luong khong duoc am.");
        }
        this.soLuong = soLuong;
    }
    // Gia tri nhap kho theo bai tuan 3, chua tinh giam gia hoac thue.

    public double tinhGiaTriNhapKho() {
        return donGia * soLuong;
    }

    public double tinhPhiVanChuyen() {
        return tinhGiaTriNhapKho() * 0.05;
    }

    public double tinhTongTienNhapKho() {
        return tinhGiaTriNhapKho() + tinhPhiVanChuyen();
    }

    public String phanLoaiGia() {
        if (donGia < 50000) {
            return "Thap";
        } else if (donGia <= 100000) {
            return "Trung binh";
        } else if (donGia <= 200000) {
            return "Cao";
        }
        return "Dac biet";
    }

    public String phanLoaiTonKho() {
        if (soLuong == 0) {
            return "Het sach";
        } else if (soLuong <= 5) {
            return "Sap het";
        } else if (soLuong <= 20) {
            return "Con it";
        }
        return "Con nhieu";
    }

    public void hienThiThongTin() {
        System.out.println(this);
    }

    @Override
    public abstract double tinhThanhTien();
    @Override
    public String toString() {
        SimpleDateFormat dinhDang = new SimpleDateFormat("dd/MM/yyyy");
        return maSach + " | " + tieuDe + " | Tac gia: " + tacGia
                + " | Nam: " + namXuatBan + " | Ngay nhap: " + dinhDang.format(ngayNhap)
                + " | NXB: " + nhaXuatBan + " | Gia: " + donGia + " | SL: " + soLuong;
    }
}
