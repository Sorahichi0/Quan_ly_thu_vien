import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
 class NguoiDung {
    private int id;
    private String tenDangNhap;
    private String matKhau;
    private String sdt;
    private String email;
    private String diaChi;

    public NguoiDung() {}

    public NguoiDung(int id, String tenDangNhap, String matKhau, String sdt, String email, String diaChi) {
        this.id = id;
        this.tenDangNhap = tenDangNhap;
        this.matKhau = matKhau;
        this.sdt = sdt;
        this.email = email;
        this.diaChi = diaChi;
    }

    public int getId() { return id; }
    public String getTenDangNhap() { return tenDangNhap; }
    public String getMatKhau() { return matKhau; }
    public String getSdt() { return sdt; }
    public String getEmail() { return email; }
    public String getDiaChi() { return diaChi; }

    public void setTenDangNhap(String ten) { this.tenDangNhap = ten; }
    public void setMatKhau(String mk) { this.matKhau = mk; }
    public void setSdt(String phone) { this.sdt = phone; }
    public void setEmail(String mail) { this.email = mail; }
    public void setDiaChi(String addr) { this.diaChi = addr; }
}

 public class QuanLyKhachHang1 { 
    public static QuanLyKhachHang1.Sach[] danhSachSach;
    public static int soLuongSach;
    public static QuanLyKhachHang1.DonHang[] danhSachDonHang;
    public static int soLuongDonHang;
    public static QuanLyKhachHang1 quanLyKhachHang;
    private ArrayList<NguoiDung> danhSachKhachHang = new ArrayList<>();
    

    public void hienThiDanhSach() {
        System.out.printf("\n+--------------------------------------------------------------------------------------------------------------------------------+\n");
        System.out.printf("|                                                 DANH SACH KHACH HANG                                                           |\n");
        System.out.printf("+--------------------------------------------------------------------------------------------------------------------------------+\n");
        System.out.printf("%-5s %-20s %-20s %-20s %-30s %-20s\n",
                "ID", "ten dang nhap", "mat khau", "sdt", "Email", "dia chi");
        for (NguoiDung nd : danhSachKhachHang) {
            System.out.printf("%-5d %-20s %-20s %-20s %-30s %-20s\n",
                    nd.getId(), nd.getTenDangNhap(), nd.getMatKhau(),
                    nd.getSdt(), nd.getEmail(), nd.getDiaChi());
        }
        System.out.println("+--------------------------------------------------------------------------------------------------------------------------------+");
    }

    private boolean kiemTraIDTrung(int id) {
        for (NguoiDung nd : danhSachKhachHang) {
            if (nd.getId() == id) return true;
        }
        return false;
    }

    public void themKhachHang(Scanner sc) {
        System.out.println("\n+-------------------------------+");
        System.out.println("|         THEM KHACH HANG       |");
        System.out.println("+-------------------------------+");

        int id;
        while (true) {
            try {
                System.out.print("Nhap ID (phai la so): ");
                id = Integer.parseInt(sc.nextLine());
                if (kiemTraIDTrung(id)) {
                    System.out.println("ID nay da ton tai! vui long nhap id khac.");
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.println("ID khong hop le! Vui long nhap so.");
            }
        }

        String tenDangNhap = nhapThongTin(sc, "2");
        String matKhau = nhapThongTin(sc, "Mật khẩu");
        String sdt = nhapThongTin(sc, "Số điện thoại");
        String email = nhapThongTin(sc, "Email");
        String diaChi = nhapThongTin(sc, "Địa chỉ");

        NguoiDung khachHang = new NguoiDung(id, tenDangNhap, matKhau, sdt, email, diaChi);
        danhSachKhachHang.add(khachHang);
        System.out.println("\nkhach hang da duoc them thanh cong!");
    }

    private String nhapThongTin(Scanner sc, String truong) {
        String duLieu;
        do {
            System.out.print("nhap " + truong + ": ");
            duLieu = sc.nextLine().trim();
            if (duLieu.isEmpty()) {
                System.out.println(truong + " khong duoc de trong!");
            }
        } while (duLieu.isEmpty());
        return duLieu;
    }

public void themKhachHang(NguoiDung khachHang) {
        danhSachKhachHang.add(khachHang);
    }

    public void suaKhachHang(Scanner sc) {
        if (danhSachKhachHang.isEmpty()) {
            System.out.println("khong co khach hang nao de sua.");
            return;
        }

        hienThiDanhSach();
        System.out.print("nhap id khach hang sua: ");
        int id = Integer.parseInt(sc.nextLine());

        for (NguoiDung kh : danhSachKhachHang) {
            if (kh.getId() == id) {
                System.out.print("ten dang nhap moi (bo trong neu khong doi): ");
                String ten = sc.nextLine();
                if (!ten.isEmpty()) kh.setTenDangNhap(ten);

                System.out.print("mat khau moi (bo trong neu khong doi): ");
                String mk = sc.nextLine();
                if (!mk.isEmpty()) kh.setMatKhau(mk);

                System.out.print("sdt moi (bo trong neu khong doi): ");
                String sdt = sc.nextLine();
                if (!sdt.isEmpty()) kh.setSdt(sdt);

                System.out.print("Email moi (bo trong neu khong doi): ");
                String email = sc.nextLine();
                if (!email.isEmpty()) kh.setEmail(email);

                System.out.print("dia chi moi (bo trong neu khong doi): ");
                String diaChi = sc.nextLine();
                if (!diaChi.isEmpty()) kh.setDiaChi(diaChi);

                System.out.println("khach hang da duoc cap nhap thanh cong!");
                return;
            }
        }

        System.out.println("ID khach hang nay khong hop le.");
    }

    public void xoaKhachHang(Scanner sc) {
        if (danhSachKhachHang.isEmpty()) {
            System.out.println("khong co khach hang nao de xoa.");
            return;
        }

        System.out.print("nhap id khach hang can xoa: ");
        int id = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < danhSachKhachHang.size(); i++) {
            if (danhSachKhachHang.get(i).getId() == id) {
                danhSachKhachHang.remove(i);
                System.out.println("khach hang da duoc xoa thanh cong!");
                return;
            }
        }

        System.out.println("ID khach hang khong hop le.");
    }
    
    // fix lỗi
    public void hienThiMenuQuanLy(Scanner sc) {
        while (true) {
            try {
                System.out.println("\n===== MENU QUAN LY KHACH HANG =====");
                hienThiDanhSach();
                System.out.println("1. them khach hang");
                System.out.println("2. sua khach hang");
                System.out.println("3. xoa khach hang");
                System.out.println("0. Quay lai");
                System.out.print("nhap lua chon: ");

                int luaChon = Integer.parseInt(sc.nextLine());
                switch (luaChon) {
                    case 1 -> themKhachHangTuBanPhim(sc);
                    case 2 -> suaKhachHang(sc);
                    case 3 -> xoaKhachHang(sc);
                    case 0 -> { 
                        return; 
                    }
                    default -> System.out.println("lua chon khong hop le!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so hop le!");
            }
        }
    }

    public void themKhachHangTuBanPhim(Scanner sc) {
        System.out.print("Nhap ID: ");
        int id = Integer.parseInt(sc.nextLine());
        System.out.print("Ten dang nhap: ");
        String ten = sc.nextLine();
        System.out.print("mat khau: ");
        String mk = sc.nextLine();
        System.out.print("SDT: ");
        String sdt = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("dia chi: ");
        String diaChi = sc.nextLine();

        NguoiDung nd = new NguoiDung(id, ten, mk, sdt, email, diaChi);
        themKhachHang(nd);
        System.out.println("Them khach hang thanh cong!");
    }

    public String dangNhapKH(Scanner sc) {
        while (true) {
            System.out.println("\n===== DANG NHAP KHACH HANG =====");
            System.out.print("Ten dang nhap: ");
            String ten = sc.nextLine();
            System.out.print("mat khau: ");
            String mk = sc.nextLine();

            for (NguoiDung kh : danhSachKhachHang) {
                if (kh.getTenDangNhap().equals(ten) && kh.getMatKhau().equals(mk)) {
                    System.out.println("dang nhap thanh cong!");
                    System.out.println("ID: " + kh.getId());
                    System.out.println("SDT: " + kh.getSdt());
                    System.out.println("Email: " + kh.getEmail());
                    System.out.println("dia chi: " + kh.getDiaChi());
                    return ten;
                }
            }

            System.out.println("Ten dang nhap hoac mat khau sai. vui long thu lai.");
        }
    }
     void capNhatThongTinCaNhan(Scanner sc, NguoiDung nguoiDung) {
    System.out.println("\n===== CAP NHAP THONG TIN CA NHAN =====");

    NguoiDung khachHang = null;
    for (NguoiDung kh : danhSachKhachHang) {
        if (kh.getTenDangNhap().equals(nguoiDung.getTenDangNhap())) {
            khachHang = kh;
            break;
        }
    }

    if (khachHang == null) {
        System.out.println("KHONG TIM THAY THONG TIN KHACH HANG.");
        return;
    }

    System.out.println("thong tin hien tai:");
    System.out.println("ID: " + khachHang.getId());
    System.out.println("Ten dang nhap: " + khachHang.getTenDangNhap());
    System.out.println("Mat khau: " + khachHang.getMatKhau());
    System.out.println("SDT: " + khachHang.getSdt());
    System.out.println("Email: " + khachHang.getEmail());
    System.out.println("dia chi: " + khachHang.getDiaChi());

    System.out.println("\ncap nhap thong tin ca nhan (bo trong neu khong doi):");

    System.out.print("ten dang nhap moi: ");
    String tendnmoi = sc.nextLine();
    if (!tendnmoi.isEmpty()) khachHang.setTenDangNhap(tendnmoi);

    // Cập nhật lại cho đối tượng nguoiDung đang đăng nhập
    nguoiDung.setTenDangNhap(khachHang.getTenDangNhap());

    System.out.print("mat khau moi: ");
    String mkMoi = sc.nextLine();
    if (!mkMoi.isEmpty()) khachHang.setMatKhau(mkMoi);

    System.out.print("SĐT moi: ");
    String sdtMoi = sc.nextLine();
    if (!sdtMoi.isEmpty()) khachHang.setSdt(sdtMoi);

    System.out.print("Email moi: ");
    String emailMoi = sc.nextLine();
    if (!emailMoi.isEmpty()) khachHang.setEmail(emailMoi);

    System.out.print("dia chi moi: ");
    String diaChiMoi = sc.nextLine();
    if (!diaChiMoi.isEmpty()) khachHang.setDiaChi(diaChiMoi);

    System.out.println("\ncap nhap thong tin thanh cong!");

    System.out.print("ban co muon cap nhap tiep? (y/n): ");
    String tiepTuc = sc.nextLine();
    if (tiepTuc.equalsIgnoreCase("y")) {
        // Lấy tên đăng nhập mới sau khi cập nhật
        quanLyKhachHang.capNhatThongTinCaNhan(sc, nguoiDung);
    } else {
        System.out.println("Nhập '0' để quay lại Menu Chính.");
        sc.nextLine(); // chờ người dùng nhấn Enter
    }
}
private int idCounter = 1; // Tăng tự động trong class QuanLyKhachHang

public void dangKy(Scanner sc) {
    System.out.println("\n===== DANG KY KHACH HANG =====");

    String tenDangNhap, matKhau, sdt, email, diaChi;

    do {
        System.out.print("nhap ten dang nhap: ");
        tenDangNhap = sc.nextLine();
        if (tenDangNhap.isEmpty()) System.out.println("ten dang nhap khong duoc de trong!");
    } while (tenDangNhap.isEmpty());

    do {
        System.out.print("Nhap mat khau: ");
        matKhau = sc.nextLine();
        if (matKhau.isEmpty()) System.out.println("mat khau khong duoc de trong!");
    } while (matKhau.isEmpty());

    do {
        System.out.print("Nhap so dien thoai: ");
        sdt = sc.nextLine();
        if (sdt.isEmpty()) System.out.println("sdt khong duoc de trong!");
    } while (sdt.isEmpty());

    do {
        System.out.print("Nhap email: ");
        email = sc.nextLine();
        if (email.isEmpty()) System.out.println("email khong duoc de trong!");
    } while (email.isEmpty());

    do {
        System.out.print("Nhap dia chi: ");
        diaChi = sc.nextLine();
        if (diaChi.isEmpty()) System.out.println("dia chi khong duoc de trong!");
    } while (diaChi.isEmpty());

    NguoiDung khachHang = new NguoiDung(idCounter++, tenDangNhap, matKhau, sdt, email, diaChi);
    themKhachHang(khachHang);

    System.out.println("\ndang ky thanh cong! Quay lai menu chinh.");
}


 public static class NhanVien {
  
    private String tenDangNhap;
    private String matKhau;
    private String sdt;
    private String email;
    private String diaChi;

    public NhanVien() {
        this( "long", "123", "0123456789", "long@gmail.com", "Yen Hoa");
    }

    public NhanVien( String ten, String mk, String phone, String mail, String addr) {
       
        this.tenDangNhap = ten;
        this.matKhau = mk;
        this.sdt = phone;
        this.email = mail;
        this.diaChi = addr;
    }

    public void dangKy(Scanner scanner) {
        System.out.println("\n+-----------------------------+");
        System.out.println("|      DANG KY NHAN VIEN      |");
        System.out.println("+-----------------------------+");

        System.out.print("Nhap ten dang nhap: ");
        tenDangNhap = scanner.nextLine();
        System.out.print("Nhap mat khau: ");
        matKhau = scanner.nextLine();
        System.out.print("Nhap so dien thoai: ");
        sdt = scanner.nextLine();
        System.out.print("Nhap email: ");
        email = scanner.nextLine();
        System.out.print("Nhap dia chi: ");
        diaChi = scanner.nextLine();

        System.out.println("\nDang ky thanh cong!");
    }

    public boolean dangNhap(Scanner scanner) {
        System.out.println("\n+-----------------------------+");
        System.out.println("|       DANG NHAP NHAN VIEN   |");
        System.out.println("+-----------------------------+");

        System.out.print("Nhap ten dang nhap: ");
        String tenNhap = scanner.nextLine();
        System.out.print("Nhap mat khau: ");
        String mkNhap = scanner.nextLine();

        if (tenNhap.equals(tenDangNhap) && mkNhap.equals(matKhau)) {
            System.out.println("Dang nhap thanh cong!");
            return true;
        } else {
            System.out.println("Dang nhap that bai. Ten dang nhap hoac mat khau sai.");
            return false;
        }
    }

    public String getTenDangNhap() {
        return tenDangNhap;
    }

    public String getSDT() {
        return sdt;
    }

    public String getEmail() {
        return email;
    }

    public String getDiaChi() {
        return diaChi;
    }
}
 class DonHang {
    private int maDonHang;
    private String tenDangNhap;
    private String thongTinSach;
    private float tongTien;
    private String trangThai;

    public DonHang() {
        this(0, "", "", 0f, "");
    }

    public DonHang(int ma, String ten, String thongTin, float tien, String trang) {
        this.maDonHang = ma;
        this.tenDangNhap = ten;
        this.thongTinSach = thongTin;
        this.tongTien = tien;
        this.trangThai = trang;
    }

    // Getter methods (tuỳ chọn nếu cần)
    public int getMaDonHang() {
        return maDonHang;
    }

    public String getTenDangNhap() {
        return tenDangNhap;
    }

    public String getThongTinSach() {
        return thongTinSach;
    }

    public float getTongTien() {
        return tongTien;
    }

    public String getTrangThai() {
        return trangThai;
    }
}
 class QuanLyDonHang {
    private final List<DonHang> danhSachDonHang;
    private final int MAX_DON_HANG = 100;
    private int maDonHangCounter = 1; // Thêm biến này

    public QuanLyDonHang() {
        danhSachDonHang = new ArrayList<>();
    }

    public void themDonHang(int maDonHang, String tenDangNhap, String thongTinDoUong, float tongTien, String trangthai) {
        if (danhSachDonHang.size() >= MAX_DON_HANG) {
            System.out.println("Khong the them don hang moi, danh sach da day.");
            return;
        }

        danhSachDonHang.add(new DonHang(maDonHang, tenDangNhap, thongTinDoUong, tongTien, trangthai));
        System.out.println("Don hang moi da duoc them thanh cong!");
    }

    public void hienThiDanhSach() {
        System.out.println("\n+-----------------------------------------------------------+");
        System.out.println("|                       DANH SACH DON HANG                  |");
        System.out.println("+-----------------------------------------------------------+");
        System.out.printf("%-15s%-20s%-15s%-15s\n", "Ma Don Hang", "Ten Dang Nhap", "Tong Tien", "Trang Thai");
        System.out.println("------------------------------------------------------------");

        for (DonHang dh : danhSachDonHang) {
            System.out.printf("%-15d%-20s%-15.2f%-15s\n", dh.maDonHang, dh.tenDangNhap, dh.tongTien, dh.trangThai);
        }
    }

    public void capNhatTrangThai(int maDonhang, String trangthaiMoi) {
        for (DonHang dh : danhSachDonHang) {
            if (dh.maDonHang == maDonhang) {
                dh.trangThai = trangthaiMoi;
                System.out.println("Cap nhat trang thai don hang " + maDonhang + " thanh " + trangthaiMoi);
                return;
            }
        }
        System.out.println("Khong tim thay don hang voi ma: " + maDonhang);
    }

    public void luaChonXuLyNhieuDonHang(Scanner scanner) {
        System.out.print("\nNhap cac ma don hang de cap nhat (cach nhau bang dau cach): ");
        String inputMaDonhang = scanner.nextLine();
        Scanner ss = new Scanner(inputMaDonhang);
        boolean hasUpdates = false;

        while (ss.hasNextInt()) {
            int ma = ss.nextInt();
            boolean maHopLe = false;
            for (DonHang dh : danhSachDonHang) {
                if (dh.maDonHang == ma) {
                    maHopLe = true;
                    break;
                }
            }

            if (!maHopLe) {
                System.out.println("Ma don hang " + ma + " khong ton tai. Vui long nhap lai.");
                continue;
            }

            System.out.print("Don hang ma: " + ma + "\nLua chon: 1 - Xac nhan don hang, 2 - Huy don hang: ");
            int luaChon = scanner.nextInt();
            scanner.nextLine(); // Đọc bỏ ký tự xuống dòng sau khi nhập số

            if (luaChon == 1) {
                capNhatTrangThai(ma, "Da xac nhan");
                hasUpdates = true;
            } else if (luaChon == 2) {
                capNhatTrangThai(ma, "Da xac nhan huy");
                hasUpdates = true;
            } else {
                System.out.println("Lua chon khong hop le. Bo qua don hang " + ma);
            }
        }

        if (hasUpdates) {
            hienThiDanhSach();
        } else {
            System.out.println("Khong co don hang nao duoc cap nhat.");
        }
    }

public void quayLaiVaCapNhat() {
        hienThiDanhSach();
    }

    public void hienThiDanhSachNguoiDung(String tenDangNhap) {
        System.out.println("\n+----------------------------------------------------------------------------------------------------------------------+\n");
        System.out.println("|                                                   THONG TIN DON HANG                                                 |");
        System.out.println("+----------------------------------------------------------------------------------------------------------------------+\n");
        System.out.printf("%-15s%-40s%-15s%-15s%-15s\n", "Ma Don Hang", "Thong Tin Do Uong", "Tong Tien", "Trang Thai", "Thanh toan");
        System.out.println("------------------------------------------------------------------------------------------------------------------------");

        boolean coDonHang = false;
        for (DonHang dh : danhSachDonHang) {
            if (dh.tenDangNhap.equals(tenDangNhap)) {
                coDonHang = true;
                System.out.printf("%-15d%-40s%-15.2f%-15s%-15s\n",
                        dh.maDonHang, dh.thongTinSach, dh.tongTien, dh.trangThai, "Thanh toan khi nhan hang (Mac dinh)");
            }
        }

        if (!coDonHang) {
            System.out.println("Khong co don hang nao cua nguoi dung nay.");
        }
    }

    public void huyDonHang(int maDonHang, String tenDangNhap) {
        boolean timThay = false;
        for (DonHang dh : danhSachDonHang) {
            if (dh.maDonHang == maDonHang && dh.tenDangNhap.equals(tenDangNhap)) {
                timThay = true;
                dh.trangThai = "DA HUY";
                System.out.println("\nDon hang " + maDonHang + " da duoc huy thanh cong.");
                System.out.println("Nhan Enter de xem danh sach cap nhat...");
                new Scanner(System.in).nextLine();
                hienThiDanhSachNguoiDung(tenDangNhap);
                return;
            }
        }

        if (!timThay) {
            System.out.println("Khong tim thay don hang voi ma nay hoac ban khong co quyen huy don nay.");
        }
    }

    public void baoCao() {
        float tongDoanhThu = 0;

        System.out.println("\n+------------------------------------------------------------------+");
        System.out.println("|               DANH SACH DON HANG DA XAC NHAN                     |");
        System.out.println("+------------------------------------------------------------------+");
        System.out.printf("%-15s%-20s%-15s%-15s\n", "Ma Don Hang", "Ten Dang Nhap", "Tong Tien", "Trang Thai");
        System.out.println("-------------------------------------------------------------------");

        for (DonHang dh : danhSachDonHang) {
            if ("Da xac nhan".equals(dh.trangThai)) {
                System.out.printf("%-15d%-20s%-15.2f%-15s\n", dh.maDonHang, dh.tenDangNhap, dh.tongTien, dh.trangThai);
                tongDoanhThu += dh.tongTien;
            }
        }

        System.out.println("\n+----------------------------------------------------------+");
        System.out.println("|                       BAO CAO DOANH THU                  |");
        System.out.println("+----------------------------------------------------------+");
        System.out.println("Tong doanh thu tu cac don hang da xac nhan: " + tongDoanhThu + " VND");
        System.out.println("+----------------------------------------------------------+");
    }

    public int getMaDonHang() {
        return maDonHangCounter++; // Tăng tự động mỗi lần gọi
    }
}

 class Sach {
    private String maSach;
    private String tenSach;
    private String moTa;
    private double gia;
    private String loaiSach;

    public Sach() {
    }

    public Sach(String ma, String ten, String mota, double gia, String loai) {
        this.maSach = ma;
        this.tenSach = ten;
        this.moTa = mota;
        this.gia = gia;
        this.loaiSach = loai;
    }

    public String getMaSach() {
        return maSach;
    }

    public String getTenSach() {
        return tenSach;
    }

    public String getMoTa() {
        return moTa;
    }

    public double getGia() {
        return gia;
    }

    public String getLoaiSach() {
        return loaiSach;
    }

    public void setTenSach(String ten) {
        this.tenSach = ten;
    }

    public void setMoTa(String mota) {
        this.moTa = mota;
    }

    public void setGia(double gia) {
        this.gia = gia;
    }

    public void setLoaiSach(String loai) {
        this.loaiSach = loai;
    }

    public void hienThiThongTin() {
        System.out.printf("| %-12s | %-15s | %-20s | %7.2f | %-13s |\n",
                maSach, tenSach, moTa, gia, loaiSach);
    }

    public void capNhatThongTin(String ten, String mota, double gia, String loai) {
        this.tenSach = ten;
        this.moTa = mota;
        this.gia = gia;
        this.loaiSach = loai;
    }
}
class QuanLySach {
    private static final int MAX_SACH = 100;
    private Sach[] danhSachSach;
    private int soLuongSach;

    public QuanLySach() {
        danhSachSach = new Sach[MAX_SACH];
        soLuongSach = 10;
        danhSachSach[0] = new Sach("001", "Lap Trinh C++", "Co ban den nang cao", 30000, "Lap Trinh");
        danhSachSach[1] = new Sach("002", "Java Can Ban", "Huong dan Java", 35000, "Lap Trinh");
        danhSachSach[2] = new Sach("003", "Python", "Ngon ngu linh hoat", 40000, "Lap Trinh");
        danhSachSach[3] = new Sach("004", "Kinh Te Hoc", "Co ban kinh te", 45000, "Kinh Te");
        danhSachSach[4] = new Sach("005", "Toan Hoc", "Toan lop 12", 50000, "Giao Khoa");
        danhSachSach[5] = new Sach("006", "Cau Truc DL", "Cau truc du lieu", 55000, "Lap Trinh");
        danhSachSach[6] = new Sach("007", "Lich Su", "Lich su Viet Nam", 20000, "Giao Khoa");
        danhSachSach[7] = new Sach("008", "Tieng Anh", "Giao trinh Tieng Anh", 45000, "Ngoai Ngu");
        danhSachSach[8] = new Sach("009", "Marketing", "Co ban ve marketing", 40000, "Kinh Te");
        danhSachSach[9] = new Sach("010", "SQL", "Ngon ngu SQL", 30000, "Lap Trinh");
    }

    public int getSoLuongSach() { return soLuongSach; }

    public void hienThiDanhSach() {
        if (soLuongSach == 0) {
            System.out.println("Danh sach sach trong.");
        } else {
            System.out.println("\n+--------------+-----------------+----------------------+---------+---------------+");
            System.out.println("| Ma Sach      | Ten Sach        | Mo Ta                | Gia     | Loai Sach     |");
            System.out.println("+--------------+-----------------+----------------------+---------+---------------+");

            for (int i = 0; i < soLuongSach; i++) {
                danhSachSach[i].hienThiThongTin();
            }

            System.out.println("+--------------+-----------------+----------------------+---------+---------------+");
        }
    }

    public void themSach(Scanner scanner) {
        System.out.print("Nhap Ma Sach: ");
        String maSach = scanner.nextLine();

        for (int i = 0; i < soLuongSach; i++) {
            if (danhSachSach[i].getMaSach().equals(maSach)) {
                System.out.println("Ma sach da ton tai!");
                return;
            }
        }

        System.out.print("Nhap Ten Sach: ");
        String tenSach = scanner.nextLine();
        System.out.print("Nhap Mo Ta: ");
        String moTa = scanner.nextLine();
        System.out.print("Nhap Gia: ");
        double gia = Double.parseDouble(scanner.nextLine());
        System.out.print("Nhap Loai Sach: ");
        String loai = scanner.nextLine();

        if (soLuongSach < MAX_SACH) {
            danhSachSach[soLuongSach++] = new Sach(maSach, tenSach, moTa, gia, loai);
            System.out.println("\nThem sach thanh cong!\n");
            hienThiDanhSach();
            System.out.println("So luong sach hien tai: " + soLuongSach);
        } else {
            System.out.println("Danh sach sach da day!");
        }
    }

    public void suaSach() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhap Ma Sach can sua: ");
        String ma = scanner.nextLine();

        boolean found = false;
        for (int i = 0; i < soLuongSach; i++) {
            if (danhSachSach[i].getMaSach().equals(ma)) {
                found = true;

                System.out.print("Nhap Ten Sach Moi (Enter de giu nguyen): ");
                String ten = scanner.nextLine();
                if (ten.isEmpty()) ten = danhSachSach[i].getTenSach();

                System.out.print("Nhap Mo Ta Moi (Enter de giu nguyen): ");
                String mota = scanner.nextLine();
                if (mota.isEmpty()) mota = danhSachSach[i].getMoTa();

                System.out.print("Nhap Gia Moi (Enter de giu nguyen): ");
                String giaInput = scanner.nextLine();
                double gia;
                if (!giaInput.isEmpty()) {
                    gia = Double.parseDouble(giaInput);
                } else {
                    gia = danhSachSach[i].getGia();
                }

                System.out.print("Nhap Loai Sach Moi (Enter de giu nguyen): ");
                String loai = scanner.nextLine();
                if (loai.isEmpty()) loai = danhSachSach[i].getLoaiSach();

                danhSachSach[i].capNhatThongTin(ten, mota, gia, loai);
                System.out.println("Sua sach thanh cong!\n");
                hienThiDanhSach();
                break;
            }
        }

        if (!found) {
            System.out.println("Ma sach khong tim thay!\n");
        }
    }

    public void xoaSach() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhap Ma Sach can xoa: ");
        String ma = scanner.nextLine();

        boolean found = false;
        for (int i = 0; i < soLuongSach; i++) {
            if (danhSachSach[i].getMaSach().equals(ma)) {
                found = true;
                for (int j = i; j < soLuongSach - 1; j++) {
                    danhSachSach[j] = danhSachSach[j + 1];
                }
                soLuongSach--;
                System.out.println("Xoa sach thanh cong!\n");
                hienThiDanhSach();
                break;
            }
        }

        if (!found) {
            System.out.println("Ma sach khong tim thay!\n");
        }
    }
    // Tìm kiếm sách theo loại
    public void timSach() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhap loai sach can tim (VD: Lap Trinh, Kinh Te, Ngoai Ngu): ");
        String loaiTimKiem = scanner.nextLine();

        boolean timThay = false;
        System.out.println("\nKet qua tim kiem:");
        for (int i = 0; i < soLuongSach; ++i) {
            if (danhSachSach[i].getLoaiSach().equalsIgnoreCase(loaiTimKiem)) {
                danhSachSach[i].hienThiThongTin();
                timThay = true;
            }
        }

        if (!timThay) {
            System.out.println("Khong tim thay sach thuoc loai '" + loaiTimKiem + "'.");
        }
    }

    // Đặt sách cho người dùng
    public void datSach(NguoiDung nguoiDung, QuanLyDonHang quanLyDonHang) {
        if (soLuongSach <= 0) {
            System.out.println("Danh sach sach trong, khong the dat sach.");
            return;
        }

        Scanner scanner = new Scanner(System.in);
        System.out.print("\nNhap ma sach can dat: ");
        String maSach = scanner.nextLine();

        System.out.print("Nhap so luong: ");
        int soLuong = Integer.parseInt(scanner.nextLine());

        if (soLuong <= 0) {
            System.out.println("So luong phai lon hon 0. Vui long nhap lai.");
            return;
        }

        // Tìm sách theo mã
        int index = -1;
        for (int i = 0; i < soLuongSach; ++i) {
            if (danhSachSach[i].getMaSach().equals(maSach)) {
                index = i;
                break;
            }
        }

        if (index != -1) {
            // Tạo thông tin đơn hàng
            double tongTien = danhSachSach[index].getGia() * soLuong;
            System.out.println("\nThong tin don hang:");
            System.out.println("Sach: " + danhSachSach[index].getTenSach());
            System.out.println("Gia: " + danhSachSach[index].getGia() + " VND");
            System.out.println("So luong: " + soLuong);
            System.out.println("Tong tien: " + tongTien + " VND");

            System.out.print("Xac nhan dat hang? (Y/N): ");
            char xacNhan = scanner.nextLine().charAt(0);

            if (xacNhan == 'Y' || xacNhan == 'y') {
                // Thêm vào danh sách đơn hàng
                int maDonHang = quanLyDonHang.getMaDonHang();
                String thongTinSach = danhSachSach[index].getTenSach() + " - " +
                        danhSachSach[index].getGia() + " VND - " + soLuong + " cuon";

                // Gọi phương thức thêm đơn hàng
                quanLyDonHang.themDonHang(maDonHang, nguoiDung.getTenDangNhap(), thongTinSach,(float) tongTien, "Cho xac nhan");

                System.out.println("\nDat sach thanh cong!");
                return;
            } else {
                System.out.println("\nDat sach da bi huy.");
                return;
            }
        } else {
            System.out.println("\nMa sach khong ton tai. Vui long thu lai.");
        }
    }
}
class PhieuNhap {
    int maPhieuNhap;
    int maNhaCungCap;
    int maHang;
    String tenHang;
    double giaTien;
    int soLuong;
    String ngayThangNhap;

    public PhieuNhap(int mpn, int mnc, int mh, String th, double gt, int sl, String ntn) {
        this.maPhieuNhap = mpn;
        this.maNhaCungCap = mnc;
        this.maHang = mh;
        this.tenHang = th;
        this.giaTien = gt;
        this.soLuong = sl;
        this.ngayThangNhap = ntn;
    }
}

class PhieuChi {
    int maPhieuChi;
    int maNhaCungCap;
    String tenHang;
    double donGia;
    int soLuong;
    double thanhTien;
    String ngayThangChi;
    String ngayThangNhap;

    public PhieuChi(int mpc, int mnc, String th, double dg, int sl, double tt, String ntc, String ntn) {
        this.maPhieuChi = mpc;
        this.maNhaCungCap = mnc;
        this.tenHang = th;
        this.donGia = dg;
        this.soLuong = sl;
        this.thanhTien = tt;
        this.ngayThangChi = ntc;
        this.ngayThangNhap = ntn;
    }
}

class QuanLyNhapHang {
    private static final int MAX_SIZE = 100;
    private PhieuNhap[] danhSachPhieuNhap = new PhieuNhap[MAX_SIZE];
    private PhieuChi[] danhSachPhieuChi = new PhieuChi[MAX_SIZE];
    private int soLuongPhieuNhap = 0;
    private int soLuongPhieuChi = 0;

    public boolean kiemTraTrungMaPhieuNhap(int maPhieuNhap) {
        for (int i = 0; i < soLuongPhieuNhap; i++) {
            if (danhSachPhieuNhap[i].maPhieuNhap == maPhieuNhap) {
                return true;
            }
        }
        return false;
    }

    public boolean kiemTraTrungMaPhieuChi(int maPhieuChi) {
        for (int i = 0; i < soLuongPhieuChi; i++) {
            if (danhSachPhieuChi[i].maPhieuChi == maPhieuChi) {
                return true;
            }
        }
        return false;
    }

public void hienThiDanhSachPhieuNhap() {
        System.out.println("\n+--------------------------------------------------------------------------------------------------------------------------------------------+");
        System.out.println("|                                                          DANH SACH PHIEU NHAP                                                              |");
        System.out.println("+--------------------------------------------------------------------------------------------------------------------------------------------+");
        System.out.printf("%-15s%-20s%-15s%-25s%-15s%-15s%-20s\n",
                "Ma Phieu Nhap", "Ma Nha Cung Cap", "Ma Hang", "Ten Hang Hoa", "Gia Tien", "So Luong", "Ngay Thang Nhap");
        System.out.println("+--------------------------------------------------------------------------------------------------------------------------------------------+");
        for (int i = 0; i < soLuongPhieuNhap; ++i) {
            PhieuNhap pn = danhSachPhieuNhap[i];
            System.out.printf("%-15d%-20d%-15d%-25s%-15.2f%-15d%-20s\n",
                    pn.maPhieuNhap, pn.maNhaCungCap, pn.maHang, pn.tenHang, pn.giaTien, pn.soLuong, pn.ngayThangNhap);
        }
        System.out.println("+--------------------------------------------------------------------------------------------------------------------------------------------+");
    }

    public void hienThiDanhSachPhieuChi() {
        System.out.println("\n+--------------------------------------------------------------------------------------------------------------------------------------------------+");
        System.out.println("|                                                      DANH SACH PHIEU CHI                                                                         |");
        System.out.println("+--------------------------------------------------------------------------------------------------------------------------------------------------+");
        System.out.printf("%-15s%-20s%-25s%-15s%-15s%-15s%-20s%-20s\n",
                "Ma Phieu Chi", "Ma Nha Cung Cap", "Ten Hang", "Don Gia", "So Luong", "Thanh Tien", "Ngay Thang Chi", "Ngay Thang Nhap");
        System.out.println("+--------------------------------------------------------------------------------------------------------------------------------------------------+");
        for (int i = 0; i < soLuongPhieuChi; ++i) {
            PhieuChi pc = danhSachPhieuChi[i];
            System.out.printf("%-15d%-20d%-25s%-15.2f%-15d%-15.2f%-20s%-20s\n",
                    pc.maPhieuChi, pc.maNhaCungCap, pc.tenHang, pc.donGia, pc.soLuong, pc.thanhTien, pc.ngayThangChi, pc.ngayThangNhap);
        }
        System.out.println("+--------------------------------------------------------------------------------------------------------------------------------------------------+");
    }

    public void themPhieuNhap(Scanner scanner) {
        if (soLuongPhieuNhap >= MAX_SIZE) {
            System.out.println("Khong the them phieu nhap moi. Da dat toi da.");
            return;
        }

        System.out.print("Nhap Ma Phieu Nhap: ");
        int maPhieuNhap = Integer.parseInt(scanner.nextLine());
        if (kiemTraTrungMaPhieuNhap(maPhieuNhap)) {
            System.out.println("Ma phieu nhap da ton tai. Vui long nhap ma khac.");
            themPhieuNhap(scanner);
            return;
        }

        System.out.print("Nhap Ma Nha Cung Cap: ");
        int maNhaCungCap = Integer.parseInt(scanner.nextLine());

        System.out.print("Nhap Ma Hang: ");
        int maHang = Integer.parseInt(scanner.nextLine());

        System.out.print("Nhap Ten Hang Hoa: ");
        String tenHang = scanner.nextLine();

        System.out.print("Nhap Gia Tien: ");
        double giaTien = Double.parseDouble(scanner.nextLine());

        System.out.print("Nhap So Luong: ");
        int soLuong = Integer.parseInt(scanner.nextLine());

        System.out.print("Nhap Ngay Thang Nhap (dd/mm/yyyy): ");
        String ngayThangNhap = scanner.nextLine();

        danhSachPhieuNhap[soLuongPhieuNhap++] = new PhieuNhap(maPhieuNhap, maNhaCungCap, maHang, tenHang, giaTien, soLuong, ngayThangNhap);
        System.out.println("Them phieu nhap thanh cong!");
    }

    public void themPhieuChi(Scanner scanner) {
        if (soLuongPhieuChi >= MAX_SIZE) {
            System.out.println("Khong the them phieu chi moi. Da dat toi da.");
            return;
        }

        System.out.print("Nhap Ma Phieu Chi: ");
        int maPhieuChi = Integer.parseInt(scanner.nextLine());
        if (kiemTraTrungMaPhieuChi(maPhieuChi)) {
            System.out.println("Ma phieu chi da ton tai. Vui long nhap ma khac.");
            themPhieuChi(scanner);
            return;
        }

        System.out.print("Nhap Ma Nha Cung Cap: ");
        int maNhaCungCap = Integer.parseInt(scanner.nextLine());

        System.out.print("Nhap Ten Hang: ");
        String tenHang = scanner.nextLine();

        System.out.print("Nhap Don Gia: ");
        double donGia = Double.parseDouble(scanner.nextLine());

        System.out.print("Nhap So Luong: ");
        int soLuong = Integer.parseInt(scanner.nextLine());

        System.out.print("Nhap Ngay Thang Chi (dd/mm/yyyy): ");
        String ngayThangChi = scanner.nextLine();

        System.out.print("Nhap Ngay Thang Nhap (dd/mm/yyyy): ");
        String ngayThangNhap = scanner.nextLine();

        double thanhTien = donGia * soLuong;
        danhSachPhieuChi[soLuongPhieuChi++] = new PhieuChi(maPhieuChi, maNhaCungCap, tenHang, donGia, soLuong, thanhTien, ngayThangChi, ngayThangNhap);
        System.out.println("Them phieu chi thanh cong!");
    }
    public void suaPhieuNhap(Scanner scanner) {
        System.out.print("Nhap ma phieu nhap can sua: ");
        int maPhieu = Integer.parseInt(scanner.nextLine());

        for (int i = 0; i < soLuongPhieuNhap; ++i) {
            if (danhSachPhieuNhap[i].maPhieuNhap == maPhieu) {
                System.out.println("\nNhap thong tin moi (de trong neu khong muon thay doi):");

                System.out.print("Nhap Ma Nha Cung Cap moi: ");
                String input = scanner.nextLine();
                if (!input.isEmpty()) danhSachPhieuNhap[i].maNhaCungCap = Integer.parseInt(input);

                System.out.print("Nhap Ma Hang moi: ");
                input = scanner.nextLine();
                if (!input.isEmpty()) danhSachPhieuNhap[i].maHang = Integer.parseInt(input);

                System.out.print("Nhap Ten Hang Hoa moi: ");
                input = scanner.nextLine();
                if (!input.isEmpty()) danhSachPhieuNhap[i].tenHang = input;

                System.out.print("Nhap Gia Tien moi: ");
                input = scanner.nextLine();
                if (!input.isEmpty()) danhSachPhieuNhap[i].giaTien = Double.parseDouble(input);

                System.out.print("Nhap So Luong moi: ");
                input = scanner.nextLine();
                if (!input.isEmpty()) danhSachPhieuNhap[i].soLuong = Integer.parseInt(input);

                System.out.print("Nhap Ngay Thang Nhap moi (dd/mm/yyyy): ");
                input = scanner.nextLine();
                if (!input.isEmpty()) danhSachPhieuNhap[i].ngayThangNhap = input;

                System.out.println("Sua phieu nhap thanh cong!");
                return;
            }
        }
        System.out.println("Khong tim thay ma phieu nhap.");
    }

    public void suaPhieuChi(Scanner scanner) {
        System.out.print("Nhap ma phieu chi can sua: ");
        int maPhieu = Integer.parseInt(scanner.nextLine());

        for (int i = 0; i < soLuongPhieuChi; ++i) {
            if (danhSachPhieuChi[i].maPhieuChi == maPhieu) {
                System.out.println("\nNhap thong tin moi (de trong neu khong muon thay doi):");

                System.out.print("Nhap Ma Nha Cung Cap moi: ");
                String input = scanner.nextLine();
                if (!input.isEmpty()) danhSachPhieuChi[i].maNhaCungCap = Integer.parseInt(input);

                System.out.print("Nhap Ten Hang moi: ");
                input = scanner.nextLine();
                if (!input.isEmpty()) danhSachPhieuChi[i].tenHang = input;

                System.out.print("Nhap Don Gia moi: ");
                input = scanner.nextLine();
                if (!input.isEmpty()) danhSachPhieuChi[i].donGia = Double.parseDouble(input);

                System.out.print("Nhap So Luong moi: ");
                input = scanner.nextLine();
                if (!input.isEmpty()) danhSachPhieuChi[i].soLuong = Integer.parseInt(input);

                System.out.print("Nhap Ngay Thang Chi moi (dd/mm/yyyy): ");
                input = scanner.nextLine();
                if (!input.isEmpty()) danhSachPhieuChi[i].ngayThangChi = input;

                System.out.print("Nhap Ngay Thang Nhap moi (dd/mm/yyyy): ");
                input = scanner.nextLine();
                if (!input.isEmpty()) danhSachPhieuChi[i].ngayThangNhap = input;

                danhSachPhieuChi[i].thanhTien = danhSachPhieuChi[i].donGia * danhSachPhieuChi[i].soLuong;
                System.out.println("Sua phieu chi thanh cong!");
                return;
            }
        }
        System.out.println("Khong tim thay ma phieu chi.");
    }

    public void xoaPhieuNhap(Scanner scanner) {
        System.out.print("Nhap ma phieu nhap can xoa: ");
        int maPhieu = scanner.nextInt();
        scanner.nextLine(); // Đọc bỏ ký tự xuống dòng sau khi nhập số
        for (int i = 0; i < soLuongPhieuNhap; i++) {
            if (danhSachPhieuNhap[i].maPhieuNhap == maPhieu) {
                for (int j = i; j < soLuongPhieuNhap - 1; j++) {
                    danhSachPhieuNhap[j] = danhSachPhieuNhap[j + 1];
                }
                soLuongPhieuNhap--;
                System.out.println("Xoa phieu nhap thanh cong!");
                return;
            }
        }
        System.out.println("Khong tim thay ma phieu nhap.");
    }

    public void xoaPhieuChi(Scanner scanner) {
        System.out.print("Nhap ma phieu chi can xoa: ");
        int maPhieu = scanner.nextInt();
        scanner.nextLine(); // Đọc bỏ ký tự xuống dòng sau khi nhập số
        for (int i = 0; i < soLuongPhieuChi; i++) {
            if (danhSachPhieuChi[i].maPhieuChi == maPhieu) {
                for (int j = i; j < soLuongPhieuChi - 1; j++) {
                    danhSachPhieuChi[j] = danhSachPhieuChi[j + 1];
                }
                soLuongPhieuChi--;
                System.out.println("Xoa phieu chi thanh cong!");
                return;
            }
        }
        System.out.println("Khong tim thay ma phieu chi.");
    }

    public void hienThiMenuQuanLyNhapHang(Scanner scanner) {
        danhSachPhieuNhap[soLuongPhieuNhap++] = new PhieuNhap(1, 201, 301, "Dac Nhan Tam", 85000.0, 10, "01/11/2024");
        danhSachPhieuNhap[soLuongPhieuNhap++] = new PhieuNhap(2, 202, 302, "Nha Gia Kim", 72000.0, 15, "02/11/2024");
        danhSachPhieuNhap[soLuongPhieuNhap++] = new PhieuNhap(3, 203, 303, "Tuoi Tre Dang Gia Bao Nhieu", 95000.0, 20, "03/11/2024");
        danhSachPhieuNhap[soLuongPhieuNhap++] = new PhieuNhap(4, 204, 304, "7 Thoi Quen Hieu Qua", 99000.0, 8, "04/11/2024");
        danhSachPhieuNhap[soLuongPhieuNhap++] = new PhieuNhap(5, 205, 305, "Quang Ga Di Ma Song", 67000.0, 25, "05/11/2024");

        danhSachPhieuChi[soLuongPhieuChi++] = new PhieuChi(1, 201, "Dac Nhan Tam", 85000.0, 5, 425000.0, "05/11/2024", "01/11/2024");
        danhSachPhieuChi[soLuongPhieuChi++] = new PhieuChi(2, 202, "Nha Gia Kim", 72000.0, 7, 504000.0, "06/11/2024", "02/11/2024");
        danhSachPhieuChi[soLuongPhieuChi++] = new PhieuChi(3, 203, "Tuoi Tre Dang Gia Bao Nhieu", 95000.0, 10, 950000.0, "07/11/2024", "03/11/2024");
        danhSachPhieuChi[soLuongPhieuChi++] = new PhieuChi(4, 204, "7 Thoi Quen Hieu Qua", 99000.0, 4, 396000.0, "08/11/2024", "04/11/2024");
        danhSachPhieuChi[soLuongPhieuChi++] = new PhieuChi(5, 205, "Quang Ga Di Ma Song", 67000.0, 12, 804000.0, "09/11/2024", "05/11/2024");

        int luaChon;
        do {
            hienThiDanhSachPhieuNhap();
            System.out.println();
            hienThiDanhSachPhieuChi();

            System.out.println("\n+------------------------------------------+");
            System.out.println("|           MENU QUAN LY NHAP HANG         |");
            System.out.println("+------------------------------------------+");
            System.out.println("| 1. Them Phieu Nhap                       |");
            System.out.println("| 2. Sua Phieu Nhap                        |");
            System.out.println("| 3. Xoa Phieu Nhap                        |");
            System.out.println("| 4. Them Phieu Chi                        |");
            System.out.println("| 5. Sua Phieu Chi                         |");
            System.out.println("| 6. Xoa Phieu Chi                         |");
            System.out.println("| 0. Quay Lai                              |");
            System.out.println("+------------------------------------------+");
            System.out.print("Nhap lua chon: ");

            luaChon = scanner.nextInt();
            scanner.nextLine(); // Đọc bỏ ký tự xuống dòng sau khi nhập số

            switch (luaChon) {
                case 1:
                    themPhieuNhap(scanner);
                    break;
                case 2:
                    suaPhieuNhap(scanner);
                    break;
                case 3:
                    xoaPhieuNhap(scanner);
                    break;
                case 4:
                    themPhieuChi(scanner);
                    break;
                case 5:
                    suaPhieuChi(scanner);
                    break;
                case 6:
                    xoaPhieuChi(scanner);
                    break;
                case 0:
                    System.out.println("Thoat menu quan ly nhap hang.");
                    break;
                default:
                    System.out.println("Lua chon khong hop le. Vui long chon lai.");
                    break;
            }
            System.out.println("\nNhan Enter de quay lai menu...");
            scanner.nextLine();
        } while (luaChon != 0);
    }}
     class MenuNhanVien {
    public void hienThiMenuNhanVien(QuanLyKhachHang1 quanLyKhachHang, NhanVien nhanVien, QuanLySach quanLySach, QuanLyDonHang quanLyDonHang, QuanLyNhapHang quanLyNhapHang, Scanner scanner) {
        int luaChon;

        do {
            System.out.println("\n+---------------------------------+");
            System.out.println("|        MENU NHAN VIEN           |");
            System.out.println("+---------------------------------+");
            System.out.println("| 1. Dang ky nhan vien            |");
            System.out.println("| 2. Dang nhap nhan vien          |");
            System.out.println("| 0. Quay lai                     |");
            System.out.println("+---------------------------------+");
            System.out.print("Nhap lua chon: ");
            luaChon = scanner.nextInt();
            scanner.nextLine(); // Đọc bỏ ký tự xuống dòng sau khi nhập số

            switch (luaChon) {
                case 1:
                    nhanVien.dangKy(scanner);
                    System.out.println("\nNhan Enter de quay lai menu...");
                    scanner.nextLine();
                    break;
                case 2:
                    if (nhanVien.dangNhap(scanner)) {
                        int chonMenuNV;
                        do {
                            System.out.println("\n+---------------------------------+");
                            System.out.println("|        MENU NHAN VIEN           |");
                            System.out.println("+---------------------------------+");
                            System.out.println("| 1. Quan ly khach hang           |");
                            System.out.println("| 2. Quan ly sach                 |");
                            System.out.println("| 3. Quan ly don hang             |");
                            System.out.println("| 4. Quan ly nhap hang            |");
                            System.out.println("| 5. Bao cao doanh thu            |");
                            System.out.println("| 0. Quay lai                     |");
                            System.out.println("+---------------------------------+");
                            System.out.print("Nhap lua chon: ");
                            chonMenuNV = scanner.nextInt();
                            scanner.nextLine(); // Đọc bỏ ký tự xuống dòng sau khi nhập số

                            switch (chonMenuNV) {
                                case 1:
                                      hienThiMenuQuanLy(scanner); {}
                                    System.out.println("\nNhan Enter de quay lai...");
                                    scanner.nextLine();
                                    break;
                                case 2:
                                    int chonSach;
                                    do {
                                        quanLySach.hienThiDanhSach();
                                        System.out.println("\n+---------------------------------+");
                                        System.out.println("| 1. Them sach                    |");
                                        System.out.println("| 2. Sua sach                     |");
                                        System.out.println("| 3. Xoa sach                     |");
                                        System.out.println("| 0. Quay lai                     |");
                                        System.out.println("+---------------------------------+");
                                        System.out.print("Nhap lua chon: ");
                                        chonSach = scanner.nextInt();
                                        scanner.nextLine(); // Đọc bỏ ký tự xuống dòng sau khi nhập số

                                        switch (chonSach) {
                                            case 1:
                                                quanLySach.themSach(scanner);
                                                break;
                                            case 2:
                                                quanLySach.suaSach();
                                                break;
                                            case 3:
                                                quanLySach.xoaSach();
                                                break;
                                            case 0:
                                                break;
                                            default:
                                                System.out.println("Lua chon khong hop le.");
                                        }

                                        if (chonSach != 0) {
                                            System.out.println("\nNhan Enter de tiep tuc...");
                                            scanner.nextLine();
                                        }
                                    } while (chonSach != 0);
                                    break;
                                case 3:
                                    int tiepTuc;
                                    do {
                                        quanLyDonHang.hienThiDanhSach();
                                        quanLyDonHang.luaChonXuLyNhieuDonHang(scanner);

                                        System.out.print("\nBan co muon tiep tuc cap nhat? (Nhap 0 de quay lai): ");
                                        tiepTuc = scanner.nextInt();
                                        scanner.nextLine(); // Đọc bỏ ký tự xuống dòng sau khi nhập số

                                        if (tiepTuc != 0) {
                                            quanLyDonHang.quayLaiVaCapNhat();
                                        }
                                    } while (tiepTuc != 0);
                                    break;
                                case 4:
                                    quanLyNhapHang.hienThiMenuQuanLyNhapHang(scanner);
                                    System.out.println("\nNhan Enter de quay lai...");
                                    scanner.nextLine();
                                    break;
                                case 5:
                                    quanLyDonHang.baoCao();
                                    System.out.println("\nNhan Enter de quay lai...");
                                    scanner.nextLine();
                                    break;
                                case 0:
                                    break;
                                default:
                                    System.out.println("Lua chon khong hop le. Vui long chon lai.");
                                    break;
                            }
                        } while (chonMenuNV != 0);
                    } else {
                        System.out.println("\nDang nhap that bai hoac da huy. Nhan Enter de quay lai menu...");
                        scanner.nextLine();
                    }
                    break;
                case 0:
                    System.out.println("Thoat khoi menu nhan vien.");
                    break;
                default:
                    System.out.println("Lua chon khong hop le. Vui long chon lai.");
                    System.out.println("\nNhan Enter de quay lai menu...");
                    scanner.nextLine();
                    break;
            }
        } while (luaChon != 0);
    }
}
 class MenuNguoiDung {

    public void hienThiMenuNguoiDung(NguoiDung nguoiDung, QuanLyKhachHang1 quanLyKhachHang, QuanLySach quanLySach,
                                      Sach[] danhSachSach, int soLuongSach, DonHang[] danhSachDonHang,
                                      int soLuongDonHang, QuanLyDonHang quanLyDonHang, Scanner scanner) {
        int luaChon;

        while (true) {
            System.out.println("\n+---------------------------------+");
            System.out.println("|        MENU NGUOI DUNG          |");
            System.out.println("+---------------------------------+");
            System.out.println("| 1. Dang ky khach hang           |");
            System.out.println("| 2. Dang nhap khach hang         |");
            System.out.println("| 3. Tim sach                     |");
            System.out.println("| 4. Thoat                        |");
            System.out.println("+---------------------------------+");
            System.out.print("Nhap lua chon: ");
            luaChon = scanner.nextInt();
            scanner.nextLine(); // Đọc bỏ ký tự xuống dòng sau khi nhập số

            switch (luaChon) {
                case 1:
                    // Đăng ký khách hàng
                    System.out.println("Dang ky khach hang...");
                    dangKy(quanLyKhachHang);
                    System.out.println("\nNhan Enter de quay lai menu...");
                    scanner.nextLine();
                    break;

                case 2:
                    // Đăng nhập khách hàng
                    String tenDangNhap = quanLyKhachHang.dangNhapKH(scanner); // Lấy tên đăng nhập sau khi đăng nhập
                    if (!tenDangNhap.isEmpty()) {
                        nguoiDung.setTenDangNhap(tenDangNhap); // Gán tên đăng nhập cho đối tượng NguoiDung

                        while (true) {
                            System.out.println("\n+---------------------------------+");
                            System.out.println("|        MENU DANG NHAP           |");
                            System.out.println("+---------------------------------+");
                            System.out.println("| 1. Tim sach                     |");
                            System.out.println("| 2. Cap nhat thong tin ca nhan   |");
                            System.out.println("| 3. Dat sach                     |");
                            System.out.println("| 4. Don hang                     |");
                            System.out.println("| 0. Quay lai                     |");
                            System.out.println("+---------------------------------+");
                            System.out.print("Nhap lua chon: ");
                            luaChon = scanner.nextInt();
                            scanner.nextLine(); // Đọc bỏ ký tự xuống dòng sau khi nhập số

                            switch (luaChon) {
                                case 1:
                                    // Tìm sách
                                    System.out.println("Tim sach...");
                                    quanLySach.hienThiDanhSach();
                                    quanLySach.timSach();
                                    System.out.println("\nNhan Enter de quay lai...");
                                    scanner.nextLine();
                                    break;

                                case 2:
                                    // Cập nhật thông tin cá nhân
                                    System.out.println("Cap nhat thong tin ca nhan...");
                                    quanLyKhachHang.capNhatThongTinCaNhan(scanner, nguoiDung);
                                    System.out.println("\nNhan Enter de quay lai...");
                                    scanner.nextLine();
                                    break;

                                case 3:
                                    // Đặt sách
                                    System.out.println("Dat sach...");
                                    quanLySach.hienThiDanhSach();
                                    quanLySach.datSach(nguoiDung, quanLyDonHang);
                                    System.out.println("\nNhan Enter de quay lai...");
                                    scanner.nextLine();
                                    break;

                                case 4:
                                    // Quản lý đơn hàng
                                    System.out.println("Quan ly don hang...");
                                    quanLyDonHang.hienThiDanhSachNguoiDung(nguoiDung.getTenDangNhap());
                                    System.out.print("\nNeu ban muon huy don hang chon Y - Neu khong thay doi don hang chon N (Y/N): ");
                                    char xacNhan = scanner.nextLine().charAt(0);
                                    if (xacNhan == 'Y' || xacNhan == 'y') {
                                        System.out.print("Nhap ma don hang can huy: ");
                                        int maDonHang = scanner.nextInt();
                                        scanner.nextLine(); // Đọc bỏ ký tự xuống dòng sau khi nhập số
                                        quanLyDonHang.huyDonHang(maDonHang, nguoiDung.getTenDangNhap());
                                    }
                                    System.out.println("\nNhan Enter de quay lai...");
                                    scanner.nextLine();
                                    break;

                                case 0:
                                    // Quay lại menu chính
                                    System.out.println("Quay lai menu chinh...");
                                    return;

                                default:
                                    System.out.println("Lua chon khong hop le. Vui long chon lai.");
                                    System.out.println("\nNhan Enter de quay lai...");
                                    scanner.nextLine();
                                    break;
                            }
                        }
                    } else {
                        System.out.println("\nDang nhap that bai hoac da huy. Nhan Enter de quay lai menu...");
                        scanner.nextLine();
                        return; // Quay lại menu chính
                    }
                case 3:
                    // Tìm sách
                    System.out.println("Tim sach...");
                    quanLySach.hienThiDanhSach();
                    quanLySach.timSach();
                    System.out.println("\nNhan Enter de quay lai menu...");
                    scanner.nextLine();
                    break;

                case 4:
                    // Thoát
                    System.out.println("Thoat...");
                    return;

                default:
                    System.out.println("Lua chon khong hop le. Vui long chon lai.");
                    System.out.println("\nNhan Enter de quay lai menu...");
                    scanner.nextLine();
                    break;
            }
        }
    }

    public void dangKy(QuanLyKhachHang1 quanLyKhachHang) {
        // Phương thức đăng ký khách hàng (Giả sử phương thức này đã có trong QuanLyKhachHang)
        quanLyKhachHang.dangKy(new Scanner(System.in));
    }
}
 
 class MenuChinh {
 
    public void hienThiMenuChinh(NguoiDung nguoiDung, QuanLyKhachHang1.NhanVien nhanVien, QuanLyKhachHang1.QuanLySach quanLySach, QuanLyKhachHang1 quanLyKhachHang, QuanLyKhachHang1.QuanLyDonHang quanLyDonHang, QuanLyKhachHang1.QuanLyNhapHang quanLyNhapHang, QuanLyKhachHang1.Sach[] danhSachSach, int soLuongSach, QuanLyKhachHang1.DonHang[] danhSachDonHang, int soLuongDonHang, Scanner scanner) {
        int luaChon;

        while (true) {
            System.out.println("\n+------------------------------+");
            System.out.println("|      QUAN LY BAN SACH        |");
            System.out.println("+------------------------------+");
            System.out.println("| 1. Nhan Vien                 |");
            System.out.println("| 2. Nguoi Dung                |");
            System.out.println("| 0. Thoat                     |");
            System.out.println("+------------------------------+");
            System.out.print("Nhap lua chon de truy cap vao he thong: ");
            luaChon = scanner.nextInt();
            scanner.nextLine(); // Đọc bỏ ký tự xuống dòng sau khi nhập số

            switch (luaChon) {
                case 1:
                    System.out.println("\n-- Menu Nhan Vien --");
                    hienThiMenuNhanVien(quanLyKhachHang, nhanVien, quanLySach, quanLyDonHang, quanLyNhapHang, scanner);
                    break;
                case 2:
                    System.out.println("\n-- Menu Nguoi Dung --");
                    hienThiMenuNguoiDung(nguoiDung, quanLyKhachHang, quanLySach, danhSachSach, soLuongSach, danhSachDonHang, soLuongDonHang, quanLyDonHang, scanner);
                    break;
                case 0:
                    System.out.println("Thoat chuong trinh.");
                    return;
                default:
                    System.out.println("Lua chon khong hop le. Vui long chon lai.");
                    break;
            }
        }
    }
    
    public void hienThiMenuNhanVien(
        QuanLyKhachHang1 quanLyKhachHang,
        QuanLyKhachHang1.NhanVien nhanVien,
        QuanLyKhachHang1.QuanLySach quanLySach,
        QuanLyKhachHang1.QuanLyDonHang quanLyDonHang,
        QuanLyKhachHang1.QuanLyNhapHang quanLyNhapHang,
        Scanner scanner
    ) {
        // Gọi menu nhân viên
        MenuNhanVien menuNhanVien = quanLyKhachHang.new MenuNhanVien();
        menuNhanVien.hienThiMenuNhanVien(quanLyKhachHang, nhanVien, quanLySach, quanLyDonHang, quanLyNhapHang, scanner);
    }

    public void hienThiMenuNguoiDung(
        NguoiDung nguoiDung,
        QuanLyKhachHang1 quanLyKhachHang,
        QuanLyKhachHang1.QuanLySach quanLySach,
        QuanLyKhachHang1.Sach[] danhSachSach,
        int soLuongSach,
        QuanLyKhachHang1.DonHang[] danhSachDonHang,
        int soLuongDonHang,
        QuanLyKhachHang1.QuanLyDonHang quanLyDonHang,
        Scanner scanner
    ) {
        // Gọi menu người dùng
        MenuNguoiDung menuNguoiDung = quanLyKhachHang.new MenuNguoiDung();
        menuNguoiDung.hienThiMenuNguoiDung(nguoiDung, quanLyKhachHang, quanLySach, danhSachSach, soLuongSach, danhSachDonHang, soLuongDonHang, quanLyDonHang, scanner);
    }

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Khởi tạo các đối tượng quản lý
        QuanLyKhachHang1.quanLyKhachHang = new QuanLyKhachHang1();
        QuanLyKhachHang1.NhanVien nhanVien = new QuanLyKhachHang1.NhanVien();
        QuanLyKhachHang1.QuanLySach quanLySach = QuanLyKhachHang1.quanLyKhachHang.new QuanLySach();
        QuanLyKhachHang1.QuanLyDonHang quanLyDonHang = quanLyKhachHang.new QuanLyDonHang();
        QuanLyKhachHang1.QuanLyNhapHang quanLyNhapHang = quanLyKhachHang.new QuanLyNhapHang();
        NguoiDung nguoiDung = new NguoiDung();

        // Khởi tạo menu chính
        QuanLyKhachHang1.MenuChinh menuChinh = quanLyKhachHang.new MenuChinh();

        // Hiển thị menu chính
        menuChinh.hienThiMenuChinh(
            nguoiDung,
            nhanVien,
            quanLySach,
            quanLyKhachHang,
            quanLyDonHang,
            quanLyNhapHang,
            QuanLyKhachHang1.danhSachSach,
            QuanLyKhachHang1.soLuongSach,
            QuanLyKhachHang1.danhSachDonHang,
            QuanLyKhachHang1.soLuongDonHang,
            scanner
        );
    }
}
}
 }
