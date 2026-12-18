package com.thuvien.view;

import com.thuvien.controller.SachController;
import com.thuvien.dao.HoaDonMuaDAO;
import com.thuvien.dao.KhachHangDAO;
import com.thuvien.dao.PhieuMuonDAO;
import com.thuvien.dao.SachDAO;
import com.thuvien.dao.TaiKhoanDAO;
import com.thuvien.model.ChiTietHoaDon;
import com.thuvien.model.ChiTietPhieuMuon;
import com.thuvien.model.HoaDonMua;
import com.thuvien.model.KhachHang;
import com.thuvien.model.PhieuMuon;
import com.thuvien.model.Sach;
import com.thuvien.model.TaiKhoan;
import com.thuvien.util.SessionManager;
import com.thuvien.view.auth.LoginView;
import com.thuvien.view.components.HeaderView;
import com.thuvien.view.components.SidebarView;
import com.thuvien.view.pages.TrangChuView;
import com.thuvien.view.pages.khachhang.ChiTietLichSuMuonView;
import com.thuvien.view.pages.khachhang.ChiTietSachView;
import com.thuvien.view.pages.khachhang.ChiTietTreHanView;
import com.thuvien.view.pages.khachhang.GiaHanView;
import com.thuvien.view.pages.khachhang.LichSuMuaView;
import com.thuvien.view.pages.khachhang.LichSuMuonView;
import com.thuvien.view.pages.khachhang.MuaSachView;
import com.thuvien.view.pages.khachhang.TrangChuKhachHangView;
import com.thuvien.view.pages.khachhang.TreHanView;
import com.thuvien.view.pages.khachhang.XacNhanGiaHanView;
import com.thuvien.view.pages.khachhang.XacNhanMuaSachView;
import com.thuvien.view.pages.quanlygiahan.IndexGiaHanView;
import com.thuvien.view.pages.quanlykhachhang.ChiTietKhachHangView;
import com.thuvien.view.pages.quanlykhachhang.IndexKhachHangView;
import com.thuvien.view.pages.quanlykhachhang.ThemSuaKhachHangView;
import com.thuvien.view.pages.quanlykhachhang.XoaKhachHangView;
import com.thuvien.view.pages.quanlymuon.ChiTietPhieuMuonView;
import com.thuvien.view.pages.quanlymuon.IndexPhieuMuonView;
import com.thuvien.view.pages.quanlymuon.ThemSuaPhieuMuonView;
import com.thuvien.view.pages.quanlymuon.XoaPhieuMuonView;
import com.thuvien.view.pages.quanlysach.IndexSachView;
import com.thuvien.view.pages.quanlysach.ThemSuaSachView;
import com.thuvien.view.pages.quanlysach.XoaSachView;
import com.thuvien.view.pages.trasach.IndexTraSachView;
import com.thuvien.view.pages.trasach.XacNhanTraSachView;
import com.thuvien.view.pages.trehan.IndexTreHanView;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public class MainView extends BorderPane {

    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private SidebarView sidebarView;
    private HeaderView headerView;

    private StackPane contentArea;
    private ScrollPane contentScrollPane;
    private StackPane contentHolder;

    // DAOs & Controllers
    private final SachDAO sachDAO = new SachDAO();
    private final TaiKhoanDAO taiKhoanDAO = new TaiKhoanDAO();
    private final KhachHangDAO khachHangDAO = new KhachHangDAO();
    private final PhieuMuonDAO phieuMuonDAO = new PhieuMuonDAO();
    private final HoaDonMuaDAO hoaDonMuaDAO = new HoaDonMuaDAO();
    private final SachController sachController = new SachController();

    // Admin / Nhân viên views
    private TrangChuView trangChuView;
    private IndexSachView indexSachView;
    private IndexKhachHangView indexKhachHangView;
    private IndexPhieuMuonView indexPhieuMuonView;
    private IndexTraSachView indexTraSachView;
    private IndexGiaHanView indexGiaHanView;
    private IndexTreHanView indexTreHanView;

    // Khách hàng views
    private TrangChuKhachHangView trangChuKhachHangView;
    private ChiTietSachView chiTietSachView;
    private MuaSachView muaSachView;
    private LichSuMuaView lichSuMuaView;
    private XacNhanMuaSachView xacNhanMuaSachView;
    private GiaHanView giaHanView;
    private LichSuMuonView lichSuMuonView;
    private ChiTietLichSuMuonView chiTietLichSuMuonView;
    private TreHanView treHanView;
    private ChiTietTreHanView chiTietTreHanView;
    private XacNhanGiaHanView xacNhanGiaHanView;

    public MainView() {
        initUI();
    }

    private void initUI() {
        this.setPrefSize(1440, 900);
        this.setBackground(new Background(
                new BackgroundFill(Color.web("#F4F6F9"), CornerRadii.EMPTY, Insets.EMPTY)));

        sidebarView = new SidebarView();
        sidebarView.setUserInfo(SessionManager.getDisplayName());
        this.setLeft(sidebarView);

        BorderPane rightContainer = new BorderPane();
        rightContainer.setMinSize(0, 0);

        headerView = new HeaderView();
        rightContainer.setTop(headerView);

        contentArea = new StackPane();
        contentArea.setMinSize(0, 0);
        contentArea.setPadding(new Insets(16));
        contentArea.setBackground(new Background(
                new BackgroundFill(Color.WHITE, new CornerRadii(8), Insets.EMPTY)));

        contentHolder = new StackPane();
        contentHolder.setAlignment(Pos.TOP_CENTER);
        contentHolder.setBackground(Background.EMPTY);

        contentScrollPane = new ScrollPane(contentHolder);
        contentScrollPane.setFitToWidth(true);
        contentScrollPane.setFitToHeight(true);
        contentScrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        contentScrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        contentScrollPane.setStyle("-fx-background-color: transparent; -fx-background: transparent; -fx-border-color: transparent;");
        contentArea.getChildren().add(contentScrollPane);

        BorderPane.setMargin(contentArea, new Insets(15));
        rightContainer.setCenter(contentArea);

        this.setCenter(rightContainer);

        bindSidebarNavigation();
        if (SessionManager.isNhanVien()) {
            showTrangChuAdmin();
        } else {
            showTrangChuKhachHang();
        }
    }

    private void bindSidebarNavigation() {
        sidebarView.getBtnTrangChu().setOnAction(e -> {
            sidebarView.setActiveButton(sidebarView.getBtnTrangChu());
            if (SessionManager.isNhanVien()) {
                showTrangChuAdmin();
            } else {
                showTrangChuKhachHang();
            }
        });

        sidebarView.getBtnQuanLySach().setOnAction(e -> {
            sidebarView.setActiveButton(sidebarView.getBtnQuanLySach());
            showIndexSach();
        });

        sidebarView.getBtnQuanLyMuon().setOnAction(e -> {
            sidebarView.setActiveButton(sidebarView.getBtnQuanLyMuon());
            showIndexPhieuMuon();
        });

        sidebarView.getBtnTraSach().setOnAction(e -> {
            sidebarView.setActiveButton(sidebarView.getBtnTraSach());
            showIndexTraSach();
        });

        sidebarView.getBtnQuanLyKH().setOnAction(e -> {
            sidebarView.setActiveButton(sidebarView.getBtnQuanLyKH());
            showIndexKhachHang();
        });

        sidebarView.getBtnMuaSach().setOnAction(e -> {
            sidebarView.setActiveButton(sidebarView.getBtnMuaSach());
            showMuaSach();
        });

        sidebarView.getBtnLichSuMua().setOnAction(e -> {
            sidebarView.setActiveButton(sidebarView.getBtnLichSuMua());
            showLichSuMua();
        });

        sidebarView.getBtnLichSuMuon().setOnAction(e -> {
            sidebarView.setActiveButton(sidebarView.getBtnLichSuMuon());
            showLichSuMuon();
        });

        sidebarView.getBtnGiaHan().setOnAction(e -> {
            sidebarView.setActiveButton(sidebarView.getBtnGiaHan());
            if (SessionManager.isNhanVien()) {
                showIndexGiaHan();
            } else {
                showGiaHan();
            }
        });

        sidebarView.getBtnTreHan().setOnAction(e -> {
            sidebarView.setActiveButton(sidebarView.getBtnTreHan());
            if (SessionManager.isNhanVien()) {
                showIndexTreHan();
            } else {
                showTreHan();
            }
        });

        sidebarView.getBtnDangXuat().setOnAction(e -> {
            SessionManager.clear();
            if (getScene() != null && getScene().getWindow() instanceof Stage stage) {
                stage.setTitle("Hệ Thống Quản Lý Thư Viện - Đăng Nhập");
                stage.setScene(new Scene(new LoginView(stage), 1440, 900));
            }
        });
    }

    // =========================================================================
    // TRANG CHỦ ADMIN / NHÂN VIÊN (NẠP SỐ LIỆU THỰC TẾ TỪ DAO)
    // =========================================================================

    public void showTrangChuAdmin() {
        if (trangChuView == null) {
            trangChuView = new TrangChuView();
        }
        int tongSach = sachDAO.getAll().size();
        int tongKhach = khachHangDAO.getAll().size();
        List<PhieuMuon> allPm = phieuMuonDAO.getAll();
        int dangMuon = 0;
        int quaHan = 0;
        for (PhieuMuon pm : allPm) {
            if ("DANG_MUON".equalsIgnoreCase(pm.getTrangThai())) {
                dangMuon++;
                if (pm.getHanTra() != null && pm.getHanTra().isBefore(LocalDate.now())) {
                    quaHan++;
                }
            } else if ("TRE_HAN".equalsIgnoreCase(pm.getTrangThai())) {
                quaHan++;
            }
        }
        trangChuView.setThongKe(SessionManager.getDisplayName(), tongSach, tongKhach, dangMuon, quaHan);
        setView(trangChuView);
    }

    // =========================================================================
    // QUẢN LÝ SÁCH (SachDAO + SachController)
    // =========================================================================

    public void showIndexSach() {
        if (indexSachView == null) {
            indexSachView = new IndexSachView();
            indexSachView.setOnNavigateTrangChu(() -> {
                sidebarView.setActiveButton(sidebarView.getBtnTrangChu());
                showTrangChuAdmin();
            });
            indexSachView.getBtnThemSach().setOnAction(e -> showThemSach());
            indexSachView.setOnViewChiTiet(this::showChiTietSachAdmin);
            indexSachView.setOnEditSach(this::showSuaSach);
            indexSachView.setOnDeleteSach(this::showXoaSach);
        }
        sachController.loadDanhSachSach(indexSachView);
        setView(indexSachView);
    }

    public void showChiTietSachAdmin(String[] row) {
        com.thuvien.view.pages.quanlysach.ChiTietSachView detailView =
                new com.thuvien.view.pages.quanlysach.ChiTietSachView();
        String maSach = row != null && row.length > 0 ? row[0] : "";
        Sach sach = sachController.getSachByMa(maSach);
        if (sach != null) {
            detailView.setThongTinSach(
                    sach.getTenSach(),
                    sachController.formatNgay(sach.getNgayXuatBan()),
                    sach.getTacGia() != null ? sach.getTacGia() : "",
                    String.valueOf(sach.getSoLuongTon())
            );
        } else if (row != null) {
            detailView.setThongTinSach(
                    row.length > 1 ? row[1] : "",
                    "",
                    "",
                    row.length > 2 ? row[2] : "0"
            );
        }
        detailView.setOnNavigateThuVienSach(this::showIndexSach);
        detailView.getBtnQuayLai().setOnAction(e -> showIndexSach());
        detailView.getBtnSuaSach().setOnAction(e -> showSuaSach(row));
        setView(detailView);
    }

    public void showThemSach() {
        ThemSuaSachView formView = new ThemSuaSachView();
        formView.setCheDoThemMoi();
        formView.setOnNavigateQuanLySach(this::showIndexSach);
        formView.getBtnQuayLai().setOnAction(e -> showIndexSach());
        formView.getBtnLuu().setOnAction(e -> {
            String tenSach = formView.getOTenSach().getText().trim();
            if (tenSach.isEmpty()) {
                showAlert(Alert.AlertType.WARNING, "Vui lòng nhập Tên sách!");
                return;
            }
            boolean ok = sachController.luuSachMoi(
                    tenSach,
                    formView.getONgayXuatBan().getText(),
                    formView.getOTheLoai().getText().trim(),
                    formView.getONhaXuatBan().getText().trim(),
                    formView.getOSoLuong().getText(),
                    formView.getOViTriLuuTru().getText().trim()
            );
            if (ok) {
                showAlert(Alert.AlertType.INFORMATION, "Đã thêm sách mới vào database THUVIEN!");
                showIndexSach();
            } else {
                showAlert(Alert.AlertType.ERROR, "Không thể thêm sách vào database!");
            }
        });
        setView(formView);
    }

    public void showSuaSach(String[] row) {
        ThemSuaSachView formView = new ThemSuaSachView();
        String maSach = row != null && row.length > 0 ? row[0] : "";
        Sach sach = sachController.getSachByMa(maSach);
        if (sach != null) {
            formView.setCheDoChinhSua(
                    sach.getTenSach(),
                    sachController.formatNgay(sach.getNgayXuatBan()),
                    sach.getTheLoai() != null ? sach.getTheLoai() : "",
                    sach.getTacGia() != null ? sach.getTacGia() : "",
                    String.valueOf(sach.getSoLuongTon()),
                    sach.getViTriLuuTru() != null ? sach.getViTriLuuTru() : ""
            );
        }
        formView.setOnNavigateQuanLySach(this::showIndexSach);
        formView.getBtnQuayLai().setOnAction(e -> showIndexSach());
        formView.getBtnLuu().setOnAction(e -> {
            String tenSach = formView.getOTenSach().getText().trim();
            if (tenSach.isEmpty()) {
                showAlert(Alert.AlertType.WARNING, "Vui lòng nhập Tên sách!");
                return;
            }
            boolean ok = sachController.capNhatSach(
                    maSach,
                    tenSach,
                    formView.getONgayXuatBan().getText(),
                    formView.getOTheLoai().getText().trim(),
                    formView.getONhaXuatBan().getText().trim(),
                    formView.getOSoLuong().getText(),
                    formView.getOViTriLuuTru().getText().trim()
            );
            if (ok) {
                showAlert(Alert.AlertType.INFORMATION, "Cập nhật sách " + maSach + " thành công!");
                showIndexSach();
            } else {
                showAlert(Alert.AlertType.ERROR, "Không thể cập nhật sách!");
            }
        });
        setView(formView);
    }

    public void showXoaSach(String[] sach) {
        if (indexSachView == null || !contentHolder.getChildren().contains(indexSachView)) {
            showIndexSach();
        }
        XoaSachView xoaView = new XoaSachView();
        String ma = sach != null && sach.length > 0 ? sach[0] : "";
        String ten = sach != null && sach.length > 1 ? sach[1] : "";
        xoaView.setThongTinSach(ma, ten);
        xoaView.getBtnKhong().setOnAction(e -> contentHolder.getChildren().remove(xoaView));
        xoaView.getBtnCo().setOnAction(e -> {
            contentHolder.getChildren().remove(xoaView);
            if (!ma.isEmpty() && sachController.xoaSach(ma)) {
                showIndexSach();
            } else {
                showAlert(Alert.AlertType.ERROR, "Không thể xóa sách (có thể đang được mượn hoặc có hóa đơn)!");
            }
        });
        contentHolder.getChildren().add(xoaView);
    }

    // =========================================================================
    // QUẢN LÝ KHÁCH HÀNG (KhachHangDAO)
    // =========================================================================

    public void showIndexKhachHang() {
        if (indexKhachHangView == null) {
            indexKhachHangView = new IndexKhachHangView();
            indexKhachHangView.setOnNavigateTrangChu(() -> {
                sidebarView.setActiveButton(sidebarView.getBtnTrangChu());
                showTrangChuAdmin();
            });
            indexKhachHangView.getBtnThemKhachHang().setOnAction(e -> showThemKhachHang());
            indexKhachHangView.setOnViewChiTiet(this::showChiTietKhachHang);
            indexKhachHangView.setOnEditKhachHang(this::showSuaKhachHang);
            indexKhachHangView.setOnDeleteKhachHang(this::showXoaKhachHang);
        }
        List<KhachHang> allKh = khachHangDAO.getAll();
        List<String[]> rows = new ArrayList<>();
        for (KhachHang kh : allKh) {
            rows.add(new String[]{kh.getMaKh(), kh.getHoTen(), kh.getSdt()});
        }
        indexKhachHangView.setDanhSachKhachHang(rows);
        setView(indexKhachHangView);
    }

    public void showChiTietKhachHang(String[] row) {
        ChiTietKhachHangView detailView = new ChiTietKhachHangView();
        String maKh = row != null && row.length > 0 ? row[0] : "";
        KhachHang kh = khachHangDAO.getById(maKh);
        if (kh != null) {
            detailView.setThongTinKhachHang(
                    kh.getHoTen(),
                    kh.getNgaySinh() != null ? kh.getNgaySinh().format(DATE_FORMAT) : "",
                    kh.getCccd() != null ? kh.getCccd() : "",
                    kh.getSdt(),
                    kh.getEmail() != null ? kh.getEmail() : ""
            );
        }
        detailView.setOnNavigateTrangChu(() -> {
            sidebarView.setActiveButton(sidebarView.getBtnTrangChu());
            showTrangChuAdmin();
        });
        detailView.setOnNavigateQuanLyKH(this::showIndexKhachHang);
        detailView.getBtnQuayLai().setOnAction(e -> showIndexKhachHang());
        detailView.getBtnSuaKH().setOnAction(e -> showSuaKhachHang(row));
        detailView.getBtnThemThongTinKH().setOnAction(e -> showThemKhachHang());
        setView(detailView);
    }

    public void showThemKhachHang() {
        ThemSuaKhachHangView formView = new ThemSuaKhachHangView();
        formView.setCheDoThemMoi();
        formView.setOnNavigateQuanLyKH(this::showIndexKhachHang);
        formView.getBtnQuayLai().setOnAction(e -> showIndexKhachHang());
        formView.getBtnLuu().setOnAction(e -> {
            String hoTen = formView.getOHoTen().getText().trim();
            String sdt = formView.getOSdt().getText().trim();
            if (hoTen.isEmpty() || sdt.isEmpty()) {
                showAlert(Alert.AlertType.WARNING, "Vui lòng nhập đầy đủ Họ tên và SĐT!");
                return;
            }
            KhachHang kh = new KhachHang(
                    khachHangDAO.generateNextMaKh(),
                    hoTen,
                    parseDate(formView.getONgaySinh().getText()),
                    sdt,
                    blankToNull(formView.getOCccd().getText()),
                    blankToNull(formView.getOEmail().getText()),
                    blankToNull(formView.getODiaChi().getText()),
                    blankToNull(formView.getOMatKhau().getText())
            );
            if (khachHangDAO.insert(kh)) {
                showAlert(Alert.AlertType.INFORMATION, "Thêm khách hàng " + kh.getMaKh() + " thành công!");
                showIndexKhachHang();
            } else {
                showAlert(Alert.AlertType.ERROR, "Không thể thêm khách hàng (có thể trùng CCCD)!");
            }
        });
        setView(formView);
    }

    public void showSuaKhachHang(String[] row) {
        ThemSuaKhachHangView formView = new ThemSuaKhachHangView();
        String maKh = row != null && row.length > 0 ? row[0] : "";
        KhachHang existing = khachHangDAO.getById(maKh);
        if (existing != null) {
            formView.setCheDoChinhSua(
                    existing.getHoTen(),
                    existing.getNgaySinh() != null ? existing.getNgaySinh().format(DATE_FORMAT) : "",
                    existing.getCccd() != null ? existing.getCccd() : "",
                    existing.getDiaChiThuongTru() != null ? existing.getDiaChiThuongTru() : "",
                    existing.getSdt(),
                    existing.getEmail() != null ? existing.getEmail() : ""
            );
        }
        formView.setOnNavigateQuanLyKH(this::showIndexKhachHang);
        formView.getBtnQuayLai().setOnAction(e -> showIndexKhachHang());
        formView.getBtnLuu().setOnAction(e -> {
            if (existing == null) return;
            String hoTen = formView.getOHoTen().getText().trim();
            String sdt = formView.getOSdt().getText().trim();
            if (hoTen.isEmpty() || sdt.isEmpty()) {
                showAlert(Alert.AlertType.WARNING, "Vui lòng nhập Họ tên và SĐT!");
                return;
            }
            existing.setHoTen(hoTen);
            existing.setNgaySinh(parseDate(formView.getONgaySinh().getText()));
            existing.setCccd(blankToNull(formView.getOCccd().getText()));
            existing.setDiaChiThuongTru(blankToNull(formView.getODiaChi().getText()));
            existing.setSdt(sdt);
            existing.setEmail(blankToNull(formView.getOEmail().getText()));
            String mkMoi = formView.getOMatKhau().getText().trim();
            if (!mkMoi.isEmpty()) {
                existing.setMatKhau(mkMoi);
            }
            if (khachHangDAO.update(existing)) {
                showAlert(Alert.AlertType.INFORMATION, "Cập nhật khách hàng " + maKh + " thành công!");
                showIndexKhachHang();
            } else {
                showAlert(Alert.AlertType.ERROR, "Không thể cập nhật khách hàng!");
            }
        });
        setView(formView);
    }

    public void showXoaKhachHang(String[] row) {
        if (indexKhachHangView == null || !contentHolder.getChildren().contains(indexKhachHangView)) {
            showIndexKhachHang();
        }
        XoaKhachHangView xoaView = new XoaKhachHangView();
        String ma = row != null && row.length > 0 ? row[0] : "";
        String ten = row != null && row.length > 1 ? row[1] : "";
        xoaView.setThongTinKhachHang(ma, ten);
        xoaView.getBtnKhong().setOnAction(e -> contentHolder.getChildren().remove(xoaView));
        xoaView.getBtnCo().setOnAction(e -> {
            contentHolder.getChildren().remove(xoaView);
            if (!ma.isEmpty() && khachHangDAO.delete(ma)) {
                showIndexKhachHang();
            } else {
                showAlert(Alert.AlertType.ERROR, "Không thể xóa khách hàng!");
            }
        });
        contentHolder.getChildren().add(xoaView);
    }

    // =========================================================================
    // QUẢN LÝ MƯỢN, TRẢ SÁCH, GIA HẠN, TRỄ HẠN (PhieuMuonDAO + TaiKhoanDAO)
    // =========================================================================

    public void showIndexPhieuMuon() {
        if (indexPhieuMuonView == null) {
            indexPhieuMuonView = new IndexPhieuMuonView();
            indexPhieuMuonView.setOnNavigateTrangChu(() -> {
                sidebarView.setActiveButton(sidebarView.getBtnTrangChu());
                showTrangChuAdmin();
            });
            indexPhieuMuonView.getBtnThemPhieu().setOnAction(e -> showThemPhieuMuon());
            indexPhieuMuonView.setOnViewChiTiet(this::showChiTietPhieuMuon);
            indexPhieuMuonView.setOnEditPhieuMuon(this::showSuaPhieuMuon);
            indexPhieuMuonView.setOnDeletePhieuMuon(this::showXoaPhieuMuon);
        }
        List<PhieuMuon> allPm = phieuMuonDAO.getAll();
        List<String[]> rows = new ArrayList<>();
        for (PhieuMuon pm : allPm) {
            List<ChiTietPhieuMuon> details = phieuMuonDAO.getChiTietByMaPhieu(pm.getMaPhieu());
            if (details.isEmpty()) {
                rows.add(new String[]{pm.getMaKh(), "", "(Chưa có sách)", "0", pm.getMaPhieu()});
            } else {
                boolean first = true;
                for (ChiTietPhieuMuon ct : details) {
                    Sach s = sachDAO.getById(ct.getMaSach());
                    String tenSach = s != null ? s.getTenSach() : ct.getMaSach();
                    rows.add(new String[]{
                            first ? pm.getMaKh() : "",
                            ct.getMaSach(),
                            tenSach,
                            String.valueOf(ct.getSoLuong()),
                            pm.getMaPhieu()
                    });
                    first = false;
                }
            }
        }
        indexPhieuMuonView.setDanhSachDuLieu(rows);
        setView(indexPhieuMuonView);
    }

    public void showChiTietPhieuMuon(String[] rowData) {
        ChiTietPhieuMuonView chiTietView = new ChiTietPhieuMuonView();
        List<TaiKhoan> dsNv = taiKhoanDAO.getAll();
        List<String> nvLabels = new ArrayList<>();
        for (TaiKhoan tk : dsNv) {
            nvLabels.add(tk.getMaNv() + " - " + tk.getHoTen());
        }
        chiTietView.setDanhSachNhanVien(nvLabels);

        String maPhieu = rowData != null && rowData.length > 4 ? rowData[4] : "";
        PhieuMuon pm = !maPhieu.isEmpty() ? phieuMuonDAO.getById(maPhieu) : null;
        if (pm != null) {
            KhachHang kh = khachHangDAO.getById(pm.getMaKh());
            chiTietView.setThongTinPhieuMuon(
                    pm.getMaPhieu(),
                    pm.getMaKh(),
                    pm.getNgayMuon() != null ? pm.getNgayMuon().format(DATE_FORMAT) : "",
                    pm.getHanTra() != null ? pm.getHanTra().format(DATE_FORMAT) : "",
                    kh != null ? kh.getHoTen() : "",
                    pm.getMaNv(),
                    pm.getTrangThai(),
                    kh != null ? kh.getSdt() : ""
            );
            List<String[]> bookRows = new ArrayList<>();
            for (ChiTietPhieuMuon ct : pm.getChiTietList()) {
                Sach s = sachDAO.getById(ct.getMaSach());
                bookRows.add(new String[]{
                        ct.getMaSach(),
                        s != null ? s.getTenSach() : ct.getMaSach(),
                        String.valueOf(ct.getSoLuong())
                });
            }
            chiTietView.setDanhSachSachMuon(bookRows);
        }
        chiTietView.getBtnQuayLai().setOnAction(e -> showIndexPhieuMuon());
        chiTietView.getBtnDong().setOnAction(e -> showIndexPhieuMuon());
        chiTietView.getBtnSuaPhieu().setOnAction(e -> showSuaPhieuMuon(rowData));
        setView(chiTietView);
    }

    public void showThemPhieuMuon() {
        ThemSuaPhieuMuonView formView = new ThemSuaPhieuMuonView();
        formView.setDanhSachSach(sachDAO.getAll());
        formView.setCheDoThemMoi();
        formView.getONgayMuon().setText(LocalDate.now().format(DATE_FORMAT));
        formView.getONgayHenTra().setText(LocalDate.now().plusDays(14).format(DATE_FORMAT));

        formView.getOMaKH().textProperty().addListener((obs, oldV, newV) -> {
            if (newV != null && !newV.trim().isEmpty()) {
                KhachHang kh = khachHangDAO.getById(newV.trim());
                if (kh != null) {
                    formView.getOHoTen().setText(kh.getHoTen());
                    formView.getOSdt().setText(kh.getSdt());
                }
            }
        });

        formView.getBtnTaoPhieu().setOnAction(e -> {
            String maKh = formView.getOMaKH().getText().trim();
            String maSach = formView.getHopChonSach().getValue();
            if (maKh.isEmpty() || maSach == null || maSach.isBlank()) {
                showAlert(Alert.AlertType.WARNING, "Vui lòng nhập Mã khách hàng và Chọn sách!");
                return;
            }
            if (khachHangDAO.getById(maKh) == null) {
                showAlert(Alert.AlertType.WARNING, "Không tìm thấy khách hàng mã: " + maKh);
                return;
            }
            String maNv = SessionManager.getCurrentTaiKhoan() != null
                    ? SessionManager.getCurrentTaiKhoan().getMaNv()
                    : (!taiKhoanDAO.getAll().isEmpty() ? taiKhoanDAO.getAll().get(0).getMaNv() : null);
            if (maNv == null) {
                showAlert(Alert.AlertType.WARNING, "Chưa có tài khoản nhân viên trong bảng tai_khoan!");
                return;
            }
            LocalDate ngayMuon = parseDate(formView.getONgayMuon().getText());
            LocalDate hanTra = parseDate(formView.getONgayHenTra().getText());
            if (ngayMuon == null) ngayMuon = LocalDate.now();
            if (hanTra == null) hanTra = ngayMuon.plusDays(14);
            int soLuong = parseIntSafe(formView.getOSoLuongMuon().getText(), 1);

            String maPhieu = phieuMuonDAO.generateNextMaPhieu();
            PhieuMuon pm = new PhieuMuon(maPhieu, maKh, maNv, ngayMuon, hanTra, null, "DANG_MUON");
            ChiTietPhieuMuon ct = new ChiTietPhieuMuon(maPhieu, maSach, soLuong);
            if (phieuMuonDAO.insert(pm, Collections.singletonList(ct))) {
                showAlert(Alert.AlertType.INFORMATION, "Tạo phiếu mượn " + maPhieu + " thành công!");
                showIndexPhieuMuon();
            } else {
                showAlert(Alert.AlertType.ERROR, "Không thể tạo phiếu mượn!");
            }
        });

        formView.getBtnQuayLai().setOnAction(e -> showIndexPhieuMuon());
        formView.getBtnHuy().setOnAction(e -> showIndexPhieuMuon());
        setView(formView);
    }

    public void showSuaPhieuMuon(String[] rowData) {
        ThemSuaPhieuMuonView formView = new ThemSuaPhieuMuonView();
        formView.setDanhSachSach(sachDAO.getAll());
        String maPhieu = rowData != null && rowData.length > 4 ? rowData[4] : "";
        PhieuMuon pm = !maPhieu.isEmpty() ? phieuMuonDAO.getById(maPhieu) : null;
        if (pm != null) {
            KhachHang kh = khachHangDAO.getById(pm.getMaKh());
            formView.setCheDoChinhSua(
                    pm.getMaPhieu(),
                    pm.getMaKh(),
                    pm.getNgayMuon(),
                    pm.getHanTra(),
                    kh != null ? kh.getHoTen() : "",
                    kh != null ? kh.getSdt() : "",
                    "",
                    Collections.emptyList()
            );
            formView.getBtnTaoPhieu().setOnAction(e -> {
                pm.setMaKh(formView.getOMaKH().getText().trim());
                LocalDate nm = parseDate(formView.getONgayMuon().getText());
                LocalDate ht = parseDate(formView.getONgayHenTra().getText());
                if (nm != null) pm.setNgayMuon(nm);
                if (ht != null) pm.setHanTra(ht);
                if (phieuMuonDAO.update(pm)) {
                    showAlert(Alert.AlertType.INFORMATION, "Cập nhật phiếu mượn " + pm.getMaPhieu() + " thành công!");
                    showIndexPhieuMuon();
                } else {
                    showAlert(Alert.AlertType.ERROR, "Không thể cập nhật phiếu mượn!");
                }
            });
        }
        formView.getBtnQuayLai().setOnAction(e -> showIndexPhieuMuon());
        formView.getBtnHuy().setOnAction(e -> showIndexPhieuMuon());
        setView(formView);
    }

    public void showXoaPhieuMuon(String[] rowData) {
        if (indexPhieuMuonView == null || !contentHolder.getChildren().contains(indexPhieuMuonView)) {
            showIndexPhieuMuon();
        }
        XoaPhieuMuonView xoaView = new XoaPhieuMuonView();
        String maPhieu = rowData != null && rowData.length > 4 ? rowData[4] : "";
        String maSach = rowData != null && rowData.length > 1 ? rowData[1] : "";
        String tenSach = rowData != null && rowData.length > 2 ? rowData[2] : "";
        xoaView.setThongTinPhieuMuon(maPhieu, (!maSach.isBlank() ? maSach + " - " : "") + tenSach);
        xoaView.getBtnKhong().setOnAction(e -> contentHolder.getChildren().remove(xoaView));
        xoaView.getBtnCo().setOnAction(e -> {
            contentHolder.getChildren().remove(xoaView);
            if (!maPhieu.isEmpty() && phieuMuonDAO.delete(maPhieu)) {
                showIndexPhieuMuon();
            } else {
                showAlert(Alert.AlertType.ERROR, "Không thể xóa phiếu mượn!");
            }
        });
        contentHolder.getChildren().add(xoaView);
    }

    public void showIndexTraSach() {
        if (indexTraSachView == null) {
            indexTraSachView = new IndexTraSachView();
            indexTraSachView.setOnNavigateTrangChu(() -> {
                sidebarView.setActiveButton(sidebarView.getBtnTrangChu());
                showTrangChuAdmin();
            });
            indexTraSachView.setOnXacNhanTraSach(this::showXacNhanTraSach);
            indexTraSachView.setOnViewChiTiet(this::showXacNhanTraSach);
        }
        List<PhieuMuon> allPm = phieuMuonDAO.getAll();
        List<String[]> rows = new ArrayList<>();
        int choTra = 0, daTra = 0, quaHan = 0;
        for (PhieuMuon pm : allPm) {
            KhachHang kh = khachHangDAO.getById(pm.getMaKh());
            String tenKh = kh != null ? kh.getHoTen() : pm.getMaKh();
            String statusLabel = mapTrangThaiLabel(pm);
            if ("Đã trả".equals(statusLabel)) daTra++;
            else if ("Quá hạn".equals(statusLabel)) quaHan++;
            else choTra++;
            rows.add(new String[]{
                    pm.getMaPhieu(),
                    tenKh,
                    pm.getHanTra() != null ? pm.getHanTra().format(DATE_FORMAT) : "",
                    statusLabel
            });
        }
        indexTraSachView.setDanhSachPhieu(rows, choTra, daTra, quaHan);
        setView(indexTraSachView);
    }

    private void showXacNhanTraSach(String[] row) {
        if (row == null || row.length == 0) {
            showAlert(Alert.AlertType.WARNING, "Vui lòng chọn một phiếu mượn trước!");
            return;
        }
        String maPhieu = row[0];
        PhieuMuon pm = phieuMuonDAO.getById(maPhieu);
        if (pm == null) return;
        KhachHang kh = khachHangDAO.getById(pm.getMaKh());

        XacNhanTraSachView confirmView = new XacNhanTraSachView();
        confirmView.setThongTinPhieu(
                pm.getMaPhieu(),
                pm.getMaKh(),
                kh != null ? kh.getHoTen() : pm.getMaKh(),
                LocalDate.now().format(DATE_FORMAT),
                "0 VNĐ"
        );
        List<String[]> books = new ArrayList<>();
        for (ChiTietPhieuMuon ct : pm.getChiTietList()) {
            Sach s = sachDAO.getById(ct.getMaSach());
            books.add(new String[]{
                    s != null ? s.getTenSach() : ct.getMaSach(),
                    String.valueOf(ct.getSoLuong()),
                    String.valueOf(ct.getSoLuong())
            });
        }
        confirmView.setDanhSachSach(books);
        confirmView.setOnNavigateTraSach(this::showIndexTraSach);
        confirmView.getBtnHuy().setOnAction(e -> showIndexTraSach());
        confirmView.getBtnXacNhan().setOnAction(e -> {
            if (phieuMuonDAO.capNhatTraSach(maPhieu, LocalDate.now(), "DA_TRA")) {
                showAlert(Alert.AlertType.INFORMATION, "Đã xác nhận trả sách cho phiếu " + maPhieu + "!");
                showIndexTraSach();
            } else {
                showAlert(Alert.AlertType.ERROR, "Không thể cập nhật trạng thái trả sách!");
            }
        });
        setView(confirmView);
    }

    public void showIndexGiaHan() {
        if (indexGiaHanView == null) {
            indexGiaHanView = new IndexGiaHanView();
            indexGiaHanView.setOnNavigateGiaHan(() -> {
                sidebarView.setActiveButton(sidebarView.getBtnTrangChu());
                showTrangChuAdmin();
            });
            indexGiaHanView.setOnGiaHanSach(this::showXacNhanGiaHanAdmin);
        }
        List<PhieuMuon> allPm = phieuMuonDAO.getAll();
        List<String[]> rows = new ArrayList<>();
        int choXuLy = 0;
        for (PhieuMuon pm : allPm) {
            KhachHang kh = khachHangDAO.getById(pm.getMaKh());
            String tenKh = kh != null ? kh.getHoTen() : pm.getMaKh();
            String status = mapTrangThaiLabel(pm);
            if (!"Đã trả".equals(status)) choXuLy++;
            rows.add(new String[]{
                    pm.getMaPhieu(),
                    tenKh,
                    pm.getHanTra() != null ? pm.getHanTra().format(DATE_FORMAT) : "",
                    status
            });
        }
        indexGiaHanView.setDanhSachPhieu(rows, rows.size(), 0, choXuLy);
        setView(indexGiaHanView);
    }

    public void showXacNhanGiaHanAdmin(String[] rowData) {
        com.thuvien.view.pages.quanlygiahan.XacNhanGiaHanView xacNhanView =
                new com.thuvien.view.pages.quanlygiahan.XacNhanGiaHanView();
        String maPhieu = rowData != null && rowData.length > 0 ? rowData[0] : "";
        PhieuMuon pm = !maPhieu.isEmpty() ? phieuMuonDAO.getById(maPhieu) : null;
        if (pm != null) {
            KhachHang kh = khachHangDAO.getById(pm.getMaKh());
            LocalDate hanMoi = (pm.getHanTra() != null ? pm.getHanTra() : LocalDate.now()).plusDays(14);
            xacNhanView.setThongTinGiaHan(
                    pm.getMaPhieu(),
                    pm.getMaKh(),
                    kh != null ? kh.getHoTen() : pm.getMaKh(),
                    pm.getNgayMuon() != null ? pm.getNgayMuon().format(DATE_FORMAT) : "",
                    pm.getHanTra() != null ? pm.getHanTra().format(DATE_FORMAT) : "",
                    hanMoi.format(DATE_FORMAT)
            );
            List<String[]> books = new ArrayList<>();
            for (ChiTietPhieuMuon ct : pm.getChiTietList()) {
                Sach s = sachDAO.getById(ct.getMaSach());
                books.add(new String[]{
                        s != null ? s.getTenSach() : ct.getMaSach(),
                        String.valueOf(ct.getSoLuong()),
                        String.valueOf(ct.getSoLuong())
                });
            }
            xacNhanView.setDanhSachSach(books);
        }
        xacNhanView.setOnNavigateGiaHan(this::showIndexGiaHan);
        xacNhanView.getBtnHuy().setOnAction(e -> showIndexGiaHan());
        xacNhanView.getBtnXacNhan().setOnAction(e -> {
            LocalDate hanMoi = parseDate(xacNhanView.getONgayTraMoi().getText());
            if (hanMoi == null) {
                showAlert(Alert.AlertType.WARNING, "Ngày trả mới không đúng định dạng DD/MM/YYYY!");
                return;
            }
            if (!maPhieu.isEmpty() && phieuMuonDAO.giaHan(maPhieu, hanMoi)) {
                showAlert(Alert.AlertType.INFORMATION, "Gia hạn phiếu " + maPhieu + " đến " + hanMoi.format(DATE_FORMAT) + " thành công!");
                showIndexGiaHan();
            } else {
                showAlert(Alert.AlertType.ERROR, "Không thể gia hạn phiếu mượn!");
            }
        });
        setView(xacNhanView);
    }

    public void showIndexTreHan() {
        if (indexTreHanView == null) {
            indexTreHanView = new IndexTreHanView();
            indexTreHanView.setOnNavigateTrangChu(() -> {
                sidebarView.setActiveButton(sidebarView.getBtnTrangChu());
                showTrangChuAdmin();
            });
            indexTreHanView.setOnViewChiTiet(row -> {
                com.thuvien.view.pages.trehan.ChiTietTreHanView detailView =
                        new com.thuvien.view.pages.trehan.ChiTietTreHanView();
                detailView.setOnNavigateTreHan(this::showIndexTreHan);
                detailView.getBtnQuayLai().setOnAction(ev -> showIndexTreHan());
                setView(detailView);
            });
        }
        List<PhieuMuon> allPm = phieuMuonDAO.getAll();
        List<String[]> rows = new ArrayList<>();
        for (PhieuMuon pm : allPm) {
            boolean isOverdue = "TRE_HAN".equalsIgnoreCase(pm.getTrangThai())
                    || (!"DA_TRA".equalsIgnoreCase(pm.getTrangThai())
                    && pm.getHanTra() != null && pm.getHanTra().isBefore(LocalDate.now()));
            if (!isOverdue) continue;
            for (ChiTietPhieuMuon ct : phieuMuonDAO.getChiTietByMaPhieu(pm.getMaPhieu())) {
                Sach s = sachDAO.getById(ct.getMaSach());
                rows.add(new String[]{
                        pm.getMaKh(),
                        ct.getMaSach(),
                        s != null ? s.getTenSach() : ct.getMaSach(),
                        String.valueOf(ct.getSoLuong()),
                        "Trễ hạn"
                });
            }
        }
        indexTreHanView.setDanhSachTreHan(rows);
        setView(indexTreHanView);
    }

    // =========================================================================
    // LUỒNG KHÁCH HÀNG (PhieuMuonDAO + SachDAO + HoaDonMuaDAO)
    // =========================================================================

    public void showTrangChuKhachHang() {
        if (trangChuKhachHangView == null) {
            trangChuKhachHangView = new TrangChuKhachHangView();
            trangChuKhachHangView.setOnSelectBookDetail(this::showChiTietSach);
        }
        List<PhieuMuon> pmList = getPhieuMuonForCurrentContext();
        List<TrangChuKhachHangView.PersonalBorrowRecord> records = new ArrayList<>();
        for (PhieuMuon pm : pmList) {
            String status = mapTrangThaiLabel(pm);
            for (ChiTietPhieuMuon ct : phieuMuonDAO.getChiTietByMaPhieu(pm.getMaPhieu())) {
                Sach s = sachDAO.getById(ct.getMaSach());
                records.add(new TrangChuKhachHangView.PersonalBorrowRecord(
                        ct.getMaSach(),
                        s != null ? s.getTenSach() : ct.getMaSach(),
                        pm.getNgayMuon() != null ? pm.getNgayMuon().format(DATE_FORMAT) : "",
                        pm.getHanTra() != null ? pm.getHanTra().format(DATE_FORMAT) : "",
                        status
                ));
            }
        }
        trangChuKhachHangView.setRecords(records);
        setView(trangChuKhachHangView.createContent());
    }

    public void showChiTietSach(TrangChuKhachHangView.PersonalBorrowRecord item) {
        if (item == null) {
            showTrangChuKhachHang();
            return;
        }
        chiTietSachView = new ChiTietSachView(
                item.getBookCode(),
                item.getBookName(),
                item.getBorrowDate(),
                item.getDueDate(),
                item.getStatus()
        );
        chiTietSachView.setOnBack(this::showTrangChuKhachHang);
        setView(chiTietSachView.createContent());
    }

    public void showMuaSach() {
        if (muaSachView == null) {
            muaSachView = new MuaSachView();
            muaSachView.setOnSelectBookToBuy(this::showXacNhanMuaSach);
            muaSachView.setOnOpenLichSuMua(() -> {
                sidebarView.setActiveButton(sidebarView.getBtnLichSuMua());
                showLichSuMua();
            });
        }
        List<Sach> allSach = sachDAO.getAll();
        List<MuaSachView.BookPurchaseItem> items = new ArrayList<>();
        for (Sach s : allSach) {
            long gia = s.getGiaBan() != null ? s.getGiaBan().longValue() : 0L;
            items.add(new MuaSachView.BookPurchaseItem(
                    s.getMaSach(),
                    s.getTenSach(),
                    formatPrice(gia),
                    s.getTacGia(),
                    s.getSoLuongDaBan(),
                    gia
            ));
        }
        muaSachView.setBooks(items);
        setView(muaSachView.createContent());
    }

    public void showLichSuMua() {
        if (lichSuMuaView == null) {
            lichSuMuaView = new LichSuMuaView();
            lichSuMuaView.setOnBackToMuaSach(() -> {
                sidebarView.setActiveButton(sidebarView.getBtnMuaSach());
                showMuaSach();
            });
        }
        List<HoaDonMua> invoices = SessionManager.getCurrentKhachHang() != null
                ? hoaDonMuaDAO.getByMaKh(SessionManager.getCurrentKhachHang().getMaKh())
                : hoaDonMuaDAO.getAll();
        List<LichSuMuaView.PurchaseHistoryItem> items = new ArrayList<>();
        double baseY = 252;
        for (HoaDonMua hd : invoices) {
            for (ChiTietHoaDon ct : hoaDonMuaDAO.getChiTietByMaHd(hd.getMaHd())) {
                Sach s = sachDAO.getById(ct.getMaSach());
                long thanhTien = ct.getThanhTien() != null ? ct.getThanhTien().longValue() : 0L;
                items.add(new LichSuMuaView.PurchaseHistoryItem(
                        s != null ? s.getTenSach() : ct.getMaSach(),
                        s != null && s.getTacGia() != null ? s.getTacGia() : "Chưa cập nhật",
                        formatPrice(thanhTien) + " đ",
                        baseY, baseY + 34, baseY + 68, 415, baseY + 95
                ));
                baseY += 180;
            }
        }
        lichSuMuaView.setHistoryItems(items);
        setView(lichSuMuaView.createContent());
    }

    public void showXacNhanMuaSach() {
        if (xacNhanMuaSachView == null) {
            xacNhanMuaSachView = new XacNhanMuaSachView();
        }
        setView(xacNhanMuaSachView.createContent());
    }

    public void showXacNhanMuaSach(XacNhanMuaSachView confirmView) {
        if (confirmView != null) {
            this.xacNhanMuaSachView = confirmView;
            setView(this.xacNhanMuaSachView.createContent());
        } else {
            showXacNhanMuaSach();
        }
    }

    public void showGiaHan() {
        if (giaHanView == null) {
            giaHanView = new GiaHanView();
            giaHanView.setOnOpenXacNhanGiaHan(this::showXacNhanGiaHan);
        }
        List<PhieuMuon> pmList = getPhieuMuonForCurrentContext();
        List<GiaHanView.LoanItem> items = new ArrayList<>();
        for (PhieuMuon pm : pmList) {
            if ("DA_TRA".equalsIgnoreCase(pm.getTrangThai())) continue;
            LocalDate oldDue = pm.getHanTra() != null ? pm.getHanTra() : LocalDate.now();
            LocalDate newDue = oldDue.plusDays(14);
            for (ChiTietPhieuMuon ct : phieuMuonDAO.getChiTietByMaPhieu(pm.getMaPhieu())) {
                Sach s = sachDAO.getById(ct.getMaSach());
                items.add(new GiaHanView.LoanItem(
                        pm.getMaPhieu(),
                        s != null ? s.getTenSach() : ct.getMaSach(),
                        oldDue.format(DATE_FORMAT),
                        newDue.format(DATE_FORMAT)
                ));
            }
        }
        giaHanView.setLoanItems(items);
        setView(giaHanView.createContent());
    }

    public void showLichSuMuon() {
        if (lichSuMuonView == null) {
            lichSuMuonView = new LichSuMuonView();
            lichSuMuonView.setOnOpenChiTietLichSuMuon(this::showChiTietLichSuMuon);
            lichSuMuonView.setOnOpenXacNhanGiaHan(this::showXacNhanGiaHan);
        }
        List<PhieuMuon> pmList = getPhieuMuonForCurrentContext();
        List<LichSuMuonView.BorrowHistoryItem> items = new ArrayList<>();
        for (PhieuMuon pm : pmList) {
            String status = mapTrangThaiLabel(pm);
            for (ChiTietPhieuMuon ct : phieuMuonDAO.getChiTietByMaPhieu(pm.getMaPhieu())) {
                Sach s = sachDAO.getById(ct.getMaSach());
                items.add(new LichSuMuonView.BorrowHistoryItem(
                        pm.getMaPhieu(),
                        s != null ? s.getTenSach() : ct.getMaSach(),
                        pm.getNgayMuon() != null ? pm.getNgayMuon().format(DATE_FORMAT) : "",
                        pm.getHanTra() != null ? pm.getHanTra().format(DATE_FORMAT) : "",
                        status
                ));
            }
        }
        lichSuMuonView.setHistoryItems(items);
        setView(lichSuMuonView.createContent());
    }

    public void showChiTietLichSuMuon() {
        if (chiTietLichSuMuonView == null) {
            chiTietLichSuMuonView = new ChiTietLichSuMuonView();
            chiTietLichSuMuonView.setOnBack(this::showLichSuMuon);
        }
        setView(chiTietLichSuMuonView.createContent());
    }

    public void showChiTietLichSuMuon(LichSuMuonView.BorrowHistoryItem item) {
        if (item == null) {
            showLichSuMuon();
            return;
        }
        chiTietLichSuMuonView = new ChiTietLichSuMuonView(
                item.getTicketCode(),
                item.getBookTitle(),
                item.getBorrowDate(),
                item.getDueDate(),
                item.getStatus()
        );
        chiTietLichSuMuonView.setOnBack(this::showLichSuMuon);
        setView(chiTietLichSuMuonView.createContent());
    }

    public void showTreHan() {
        if (treHanView == null) {
            treHanView = new TreHanView();
            treHanView.setOnSelectOverdueBook(this::showChiTietTreHan);
        }
        List<PhieuMuon> pmList = getPhieuMuonForCurrentContext();
        List<TreHanView.OverdueItem> items = new ArrayList<>();
        for (PhieuMuon pm : pmList) {
            boolean isOverdue = "TRE_HAN".equalsIgnoreCase(pm.getTrangThai())
                    || (!"DA_TRA".equalsIgnoreCase(pm.getTrangThai())
                    && pm.getHanTra() != null && pm.getHanTra().isBefore(LocalDate.now()));
            if (!isOverdue) continue;
            for (ChiTietPhieuMuon ct : phieuMuonDAO.getChiTietByMaPhieu(pm.getMaPhieu())) {
                Sach s = sachDAO.getById(ct.getMaSach());
                items.add(new TreHanView.OverdueItem(
                        pm.getMaPhieu(),
                        ct.getMaSach(),
                        s != null ? s.getTenSach() : ct.getMaSach(),
                        ct.getSoLuong(),
                        "Trễ hạn",
                        "Tạm khóa gia hạn • Phí phạt dự kiến: 10.000đ/ngày"
                ));
            }
        }
        treHanView.setOverdueItems(items);
        setView(treHanView.createContent());
    }

    public void showChiTietTreHan() {
        if (chiTietTreHanView == null) {
            chiTietTreHanView = new ChiTietTreHanView();
            chiTietTreHanView.setOnBack(this::showTreHan);
        }
        setView(chiTietTreHanView.createContent());
    }

    public void showChiTietTreHan(TreHanView.OverdueItem item) {
        if (item == null) {
            showTreHan();
            return;
        }
        chiTietTreHanView = new ChiTietTreHanView(
                item.getTicketCode(),
                "01/12/2026",
                "10/12/2026",
                item.getStatus(),
                "Sách \"" + item.getBookName() + "\" đang trễ hạn — tài khoản không còn quyền gia hạn trực tuyến hoặc mượn thêm sách mới cho đến khi hoàn tất.",
                item.getPenaltyNote()
        );
        chiTietTreHanView.setOnBack(this::showTreHan);
        setView(chiTietTreHanView.createContent());
    }

    public void showXacNhanGiaHan() {
        if (xacNhanGiaHanView == null) {
            xacNhanGiaHanView = new XacNhanGiaHanView();
        }
        setView(xacNhanGiaHanView.createContent());
    }

    public void showXacNhanGiaHan(XacNhanGiaHanView confirmView) {
        if (confirmView != null) {
            this.xacNhanGiaHanView = confirmView;
            setView(this.xacNhanGiaHanView.createContent());
        } else {
            showXacNhanGiaHan();
        }
    }

    // =========================================================================
    // HELPERS
    // =========================================================================

    private List<PhieuMuon> getPhieuMuonForCurrentContext() {
        if (SessionManager.getCurrentKhachHang() != null) {
            return phieuMuonDAO.getByMaKh(SessionManager.getCurrentKhachHang().getMaKh());
        }
        return phieuMuonDAO.getAll();
    }

    private String mapTrangThaiLabel(PhieuMuon pm) {
        if ("DA_TRA".equalsIgnoreCase(pm.getTrangThai())) return "Đã trả";
        if ("TRE_HAN".equalsIgnoreCase(pm.getTrangThai())
                || (pm.getHanTra() != null && pm.getHanTra().isBefore(LocalDate.now()))) {
            return "Quá hạn";
        }
        return "Chờ trả";
    }

    private String formatPrice(long amount) {
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.GERMANY);
        DecimalFormat formatter = new DecimalFormat("#,###", symbols);
        return formatter.format(amount);
    }

    private LocalDate parseDate(String text) {
        if (text == null || text.isBlank()) return null;
        String trimmed = text.trim();
        try {
            return LocalDate.parse(trimmed, DATE_FORMAT);
        } catch (Exception ignored) {
        }
        try {
            return LocalDate.parse(trimmed);
        } catch (Exception ignored) {
        }
        return null;
    }

    private int parseIntSafe(String text, int fallback) {
        if (text == null || text.isBlank()) return fallback;
        try {
            return Math.max(0, Integer.parseInt(text.trim()));
        } catch (NumberFormatException e) {
            return fallback;
        }
    }

    private String blankToNull(String text) {
        if (text == null || text.isBlank()) return null;
        return text.trim();
    }

    private void showAlert(Alert.AlertType type, String message) {
        Alert alert = new Alert(type);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public void setView(Node page) {
        if (contentHolder != null && page != null) {
            contentHolder.getChildren().clear();
            contentHolder.getChildren().add(page);
            if (contentScrollPane != null) {
                contentScrollPane.setHvalue(0);
                contentScrollPane.setVvalue(0);
            }
        }
    }

    public SidebarView getSidebarView() {
        return sidebarView;
    }

    public HeaderView getHeaderView() {
        return headerView;
    }

    public StackPane getContentArea() {
        return contentArea;
    }
}
