package com.thuvien.view;

import com.thuvien.view.components.HeaderView;
import com.thuvien.view.components.SidebarView;
import com.thuvien.view.pages.TrangChuView;
import com.thuvien.view.pages.quanlykhachhang.IndexKhachHangView;
import com.thuvien.view.pages.quanlykhachhang.ChiTietKhachHangView;
import com.thuvien.view.pages.quanlykhachhang.ThemSuaKhachHangView;
import com.thuvien.view.pages.quanlykhachhang.XoaKhachHangView;
import com.thuvien.view.pages.quanlygiahan.IndexGiaHanView;
import com.thuvien.view.pages.quanlygiahan.XacNhanGiaHanView;
import com.thuvien.view.pages.quanlymuon.ChiTietPhieuMuonView;
import com.thuvien.view.pages.quanlymuon.IndexPhieuMuonView;
import com.thuvien.view.pages.quanlymuon.ThemSuaPhieuMuonView;
import com.thuvien.view.pages.quanlymuon.XoaPhieuMuonView;
import com.thuvien.view.pages.quanlysach.ChiTietSachView;
import com.thuvien.view.pages.quanlysach.IndexSachView;
import com.thuvien.view.pages.quanlysach.ThemSuaSachView;
import com.thuvien.view.pages.quanlysach.XoaSachView;
import com.thuvien.view.pages.trehan.ChiTietTreHanView;
import com.thuvien.view.pages.trehan.IndexTreHanView;
import com.thuvien.view.pages.trasach.IndexTraSachView;
import com.thuvien.view.pages.trasach.XacNhanTraSachView;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;

/**
 * MainView - Khung Dashboard chính của ứng dụng (JavaFX thuần, không dùng CSS)
 * Tuân thủ kiến trúc Single-Window Dashboard (BorderPane)
 * - LEFT: SidebarView (Thanh điều hướng cố định)
 * - TOP (phía phải Sidebar): HeaderView (Thanh tiêu đề, tìm kiếm, logo)
 * - CENTER: contentArea (Vùng nội dung động cho các trang view/pages/)
 */
public class MainView extends BorderPane {

    // Các thành phần cố định (Persistent Components)
    private SidebarView sidebarView;
    private HeaderView headerView;

    // Vùng chứa nội dung trang động (Dynamic Content Container)
    private StackPane contentArea;
    private IndexKhachHangView indexKhachHangView;
    private IndexPhieuMuonView indexPhieuMuonView;
    private IndexSachView indexSachView;
    private IndexGiaHanView indexGiaHanView;
    private IndexTreHanView indexTreHanView;
    private IndexTraSachView indexTraSachView;
    public MainView() {
        initUI();
    }

    private void initUI() {
        // Kích thước mặc định của khung chính
        this.setPrefSize(1440, 900);

        // Màu nền tổng thể cho MainView (xám nhạt #F4F6F9)
        this.setBackground(new Background(
                new BackgroundFill(Color.web("#F4F6F9"), CornerRadii.EMPTY, Insets.EMPTY)));

        // 1. Khởi tạo Sidebar bên trái
        sidebarView = new SidebarView();
        this.setLeft(sidebarView);

        // 2. Khung bên phải chứa Header và Content
        BorderPane rightContainer = new BorderPane();

        // 2.1 Header ở phía trên
        headerView = new HeaderView();
        rightContainer.setTop(headerView);

        // 2.2 Vùng nội dung động ở giữa (StackPane)
        contentArea = new StackPane();
        contentArea.setPadding(new Insets(20)); // Khoảng đệm 20px các cạnh
        contentArea.setBackground(new Background(
                new BackgroundFill(Color.WHITE, new CornerRadii(8), Insets.EMPTY)));

        // Tạo khoảng cách viền ngoài cho vùng contentArea so với Header và mép cửa sổ
        BorderPane.setMargin(contentArea, new Insets(15));

        // Gắn contentArea vào vùng CENTER của rightContainer
        rightContainer.setCenter(contentArea);

        // Đặt rightContainer vào vùng CENTER của MainView
        this.setCenter(rightContainer);

        // 3. Gắn điều hướng mặc định cho các nút trên Sidebar
        bindSidebarNavigation();
    }

    /**
     * Kết nối sự kiện chuyển trang giữa SidebarView và các trang trong contentArea
     */
    private void bindSidebarNavigation() {
        sidebarView.getBtnTrangChu().setOnAction(e -> {
            sidebarView.setActiveButton(sidebarView.getBtnTrangChu());
            setView(new TrangChuView());
        });

        sidebarView.getBtnQuanLySach().setOnAction(e -> {
            sidebarView.setActiveButton(sidebarView.getBtnQuanLySach());
            showIndexSach();
        });

        sidebarView.getBtnQuanLyMuon().setOnAction(e -> {
            sidebarView.setActiveButton(sidebarView.getBtnQuanLyMuon());
            showIndexPhieuMuon();
        });

        sidebarView.getBtnQuanLyKH().setOnAction(e -> {
            sidebarView.setActiveButton(sidebarView.getBtnQuanLyKH());
            showIndexKhachHang();
        });

        sidebarView.getBtnGiaHan().setOnAction(e -> {
            sidebarView.setActiveButton(sidebarView.getBtnGiaHan());
            showIndexGiaHan();
        });
        sidebarView.getBtnTreHan().setOnAction(e -> {
            sidebarView.setActiveButton(sidebarView.getBtnTreHan());
            showIndexTreHan();
        });
        // Đặt trong constructor MainView():
        sidebarView.getBtnTraSach().setOnAction(e -> {
            sidebarView.setActiveButton(sidebarView.getBtnTraSach());
            showIndexTraSach();
        });
    }
    public void showIndexGiaHan() {
        if (indexGiaHanView == null) {
            indexGiaHanView = new IndexGiaHanView();
            indexGiaHanView.setOnNavigateGiaHan(() -> {
                sidebarView.setActiveButton(sidebarView.getBtnTrangChu());
                setView(new TrangChuView());
            });
            indexGiaHanView.setOnGiaHanSach(this::showXacNhanGiaHan);
        }
        setView(indexGiaHanView);
    }

    public void showXacNhanGiaHan(String[] rowData) {
        XacNhanGiaHanView xacNhanView = new XacNhanGiaHanView();
        if (rowData != null) {
            String maPhieu = rowData.length > 0 ? rowData[0] : "";
            String khachHang = rowData.length > 1 ? rowData[1] : "";
            String hanTra = rowData.length > 2 ? rowData[2] : "";
            xacNhanView.setThongTinGiaHan(maPhieu, "KH001", khachHang, "05/12/2026", hanTra, "20/12/2026");
        }
        xacNhanView.setOnNavigateGiaHan(this::showIndexGiaHan);
        xacNhanView.getBtnHuy().setOnAction(e -> showIndexGiaHan());
        xacNhanView.getBtnXacNhan().setOnAction(e -> showIndexGiaHan());
        setView(xacNhanView);
    }
    public void showIndexSach() {
        if (indexSachView == null) {
            indexSachView = new IndexSachView();
            indexSachView.setOnNavigateTrangChu(() -> {
                sidebarView.setActiveButton(sidebarView.getBtnTrangChu());
                setView(new TrangChuView());
            });
            indexSachView.getBtnThemSach().setOnAction(e -> showThemSach());
            indexSachView.setOnViewChiTiet(this::showChiTietSach);
            indexSachView.setOnEditSach(this::showSuaSach);
            indexSachView.setOnDeleteSach(this::showXoaSach);
        }
        setView(indexSachView);
    }
    public void showChiTietSach(String[] sach) {
        ChiTietSachView chiTietView = new ChiTietSachView();
        if (sach != null) {
            String ma = sach.length > 0 ? sach[0] : "";
            String ten = sach.length > 1 ? sach[1] : "";
            String tacGia = sach.length > 2 ? sach[2] : "";
            String theLoai = sach.length > 3 ? sach[3] : "";
            chiTietView.setThongTinSach(ma, ten, tacGia, theLoai);
        }
        chiTietView.getBtnQuayLai().setOnAction(e -> showIndexSach());
        setView(chiTietView);
    }

    public void showThemSach() {
        ThemSuaSachView formView = new ThemSuaSachView();
        formView.setCheDoThemMoi();
        formView.getBtnQuayLai().setOnAction(e -> showIndexSach());
        setView(formView);
    }

    public void showSuaSach(String[] sach) {
        ThemSuaSachView formView = new ThemSuaSachView();
        if (sach != null) {
            String ma = sach.length > 0 ? sach[0] : "";
            String ten = sach.length > 1 ? sach[1] : "";
            String tacGia = sach.length > 2 ? sach[2] : "";
            String theLoai = sach.length > 3 ? sach[3] : "";
            String nxb = sach.length > 5 ? sach[5] : "";
            String namXB = sach.length > 6 ? sach[6] : "";
            formView.setCheDoChinhSua(ma, ten, tacGia, theLoai, nxb, namXB);
        }
        formView.getBtnQuayLai().setOnAction(e -> showIndexSach());
        setView(formView);
    }

    public void showXoaSach(String[] sach) {
        if (indexSachView == null || !contentArea.getChildren().contains(indexSachView)) {
            showIndexSach();
        }
        XoaSachView xoaView = new XoaSachView();
        if (sach != null) {
            String ma = sach.length > 0 ? sach[0] : "";
            String ten = sach.length > 1 ? sach[1] : "";
            xoaView.setThongTinSach(ma, ten);
        }
        xoaView.getBtnKhong().setOnAction(e -> contentArea.getChildren().remove(xoaView));
        xoaView.getBtnCo().setOnAction(e -> contentArea.getChildren().remove(xoaView));
        contentArea.getChildren().add(xoaView);
    }

    public void showIndexPhieuMuon() {
        if (indexPhieuMuonView == null) {
            indexPhieuMuonView = new IndexPhieuMuonView();
            indexPhieuMuonView.setOnNavigateTrangChu(() -> {
                sidebarView.setActiveButton(sidebarView.getBtnTrangChu());
                setView(new TrangChuView());
            });
            indexPhieuMuonView.getBtnThemPhieu().setOnAction(e -> showThemPhieuMuon());
            indexPhieuMuonView.setOnViewChiTiet(this::showChiTietPhieuMuon);
            indexPhieuMuonView.setOnEditPhieuMuon(this::showSuaPhieuMuon);
            indexPhieuMuonView.setOnDeletePhieuMuon(this::showXoaPhieuMuon);
        }
        setView(indexPhieuMuonView);
    }

    public void showChiTietPhieuMuon(String[] rowData) {
        ChiTietPhieuMuonView chiTietView = new ChiTietPhieuMuonView();
        if (rowData != null) {
            String maKhach = rowData.length > 0 ? rowData[0] : "";
            String maSach = rowData.length > 1 ? rowData[1] : "";
            String tenSach = rowData.length > 2 ? rowData[2] : "";
            String soLuong = rowData.length > 3 ? rowData[3] : "1";
            chiTietView.setThongTinPhieuMuon("PM01", maKhach, "01/12/2026", "15/12/2026", "", "User 1234", "Đang mượn", "");
            chiTietView.setDanhSachSachMuon(Collections.singletonList(
                    new String[]{maSach, tenSach, "---", soLuong, "Bình thường"}));
        }
        chiTietView.getBtnQuayLai().setOnAction(e -> showIndexPhieuMuon());
        chiTietView.getBtnDong().setOnAction(e -> showIndexPhieuMuon());
        chiTietView.getBtnSuaPhieu().setOnAction(e -> showSuaPhieuMuon(rowData));
        setView(chiTietView);
    }

    public void showThemPhieuMuon() {
        ThemSuaPhieuMuonView formView = new ThemSuaPhieuMuonView();
        formView.setCheDoThemMoi();
        formView.getBtnQuayLai().setOnAction(e -> showIndexPhieuMuon());
        formView.getBtnHuy().setOnAction(e -> showIndexPhieuMuon());
        setView(formView);
    }

    public void showSuaPhieuMuon(String[] rowData) {
        ThemSuaPhieuMuonView formView = new ThemSuaPhieuMuonView();
        if (rowData != null) {
            String maKhach = rowData.length > 0 ? rowData[0] : "";
            String maSach = rowData.length > 1 ? rowData[1] : "";
            String tenSach = rowData.length > 2 ? rowData[2] : "";
            String soLuong = rowData.length > 3 ? rowData[3] : "1";
            List<String[]> books = Collections.singletonList(new String[]{maSach, tenSach, soLuong});
            formView.setCheDoChinhSua("PM01", maKhach, LocalDate.now(), LocalDate.now().plusDays(14),
                    "Đang mượn", "User 1234", "", books);
        }
        formView.getBtnQuayLai().setOnAction(e -> showIndexPhieuMuon());
        formView.getBtnHuy().setOnAction(e -> showIndexPhieuMuon());
        setView(formView);
    }

    public void showXoaPhieuMuon(String[] rowData) {
        if (indexPhieuMuonView == null || !contentArea.getChildren().contains(indexPhieuMuonView)) {
            showIndexPhieuMuon();
        }
        XoaPhieuMuonView xoaView = new XoaPhieuMuonView();
        if (rowData != null) {
            String maKhach = rowData.length > 0 ? rowData[0] : "";
            String maSach = rowData.length > 1 ? rowData[1] : "";
            String tenSach = rowData.length > 2 ? rowData[2] : "";
            String info = (!maSach.isBlank() ? maSach + " - " : "") + tenSach;
            xoaView.setThongTinPhieuMuon(maKhach, info);
        }
        xoaView.getBtnKhong().setOnAction(e -> contentArea.getChildren().remove(xoaView));
        xoaView.getBtnCo().setOnAction(e -> contentArea.getChildren().remove(xoaView));
        contentArea.getChildren().add(xoaView);
    }

    public void showIndexKhachHang() {
        if (indexKhachHangView == null) {
            indexKhachHangView = new IndexKhachHangView();
            indexKhachHangView.getBtnThemKhachHang().setOnAction(e -> showThemKhachHang());
            indexKhachHangView.setOnEditKhachHang(this::showSuaKhachHang);
            indexKhachHangView.setOnDeleteKhachHang(this::showXoaKhachHang);
        }
        setView(indexKhachHangView);
    }
    public void showThemKhachHang() {
        ThemSuaKhachHangView themView = new ThemSuaKhachHangView();
        themView.setCheDoThemMoi();
        themView.setOnNavigateQuanLyKH(this::showIndexKhachHang);
        themView.getBtnQuayLai().setOnAction(e -> showIndexKhachHang());
        themView.getBtnLuu().setOnAction(e -> showIndexKhachHang());
        setView(themView);
    }

    public void showSuaKhachHang() {
        showSuaKhachHang(null);
    }

    public void showSuaKhachHang(String[] khachHang) {
        ThemSuaKhachHangView suaView = new ThemSuaKhachHangView();
        if (khachHang != null) {
            String hoTen = khachHang.length > 1 ? khachHang[1] : "";
            String sdt = khachHang.length > 2 ? khachHang[2] : "";
            suaView.setCheDoChinhSua(hoTen, "15/08/2006", "001306001234", "Hà Nội", sdt, "khachhang@gmail.com");
        }
        suaView.setOnNavigateQuanLyKH(this::showIndexKhachHang);
        suaView.getBtnQuayLai().setOnAction(e -> showIndexKhachHang());
        suaView.getBtnLuu().setOnAction(e -> showIndexKhachHang());
        setView(suaView);
    }

    public void showXoaKhachHang() {
        showXoaKhachHang(null);
    }

    public void showXoaKhachHang(String[] khachHang) {
        if (indexKhachHangView == null || !contentArea.getChildren().contains(indexKhachHangView)) {
            showIndexKhachHang();
        }
        XoaKhachHangView xoaView = new XoaKhachHangView();
        if (khachHang != null) {
            String maKH = khachHang.length > 0 ? khachHang[0] : "";
            String hoTen = khachHang.length > 1 ? khachHang[1] : "";
            xoaView.setThongTinKhachHang(maKH, hoTen);
        }
        xoaView.getBtnKhong().setOnAction(e -> contentArea.getChildren().remove(xoaView));
        xoaView.getBtnCo().setOnAction(e -> contentArea.getChildren().remove(xoaView));
        contentArea.getChildren().add(xoaView);
    }
    public void showIndexTreHan() {
        if (indexTreHanView == null) {
            indexTreHanView = new IndexTreHanView();
            indexTreHanView.setOnNavigateTrangChu(() -> {
                sidebarView.setActiveButton(sidebarView.getBtnTrangChu());
                setView(new TrangChuView());
            });
            // Bắt buộc phải có dòng này để bấm vào dòng -> mở Chi tiết trễ hạn
            indexTreHanView.setOnViewChiTiet(this::showChiTietTreHan);
        }
        setView(indexTreHanView);
    }

    public void showChiTietTreHan(String[] rowData) {
        ChiTietTreHanView chiTietView = new ChiTietTreHanView();
        if (rowData != null) {
            String maKH = rowData.length > 0 ? rowData[0] : "";
            String maSach = rowData.length > 1 ? rowData[1] : "";
            String tenSach = rowData.length > 2 ? rowData[2] : "";
            String soLuong = rowData.length > 3 ? rowData[3] : "";
            String trangThai = rowData.length > 4 ? rowData[4] : "Trễ hạn";

            chiTietView.setThongTinTreHan(
                    "PM001", "Nguyễn Văn A", "01/12/2026", "12/12/2026",
                    "Khách hàng " + maKH, maKH, "0912345678", "001306001234"
            );
            java.util.List<String[]> dsSach = new java.util.ArrayList<>();
            dsSach.add(new String[]{maSach, tenSach, soLuong, trangThai});
            chiTietView.setDanhSachSach(dsSach);
        }
        // Chỉ giữ nút Quay lại (đã bỏ nút Lưu)
        chiTietView.getBtnQuayLai().setOnAction(e -> showIndexTreHan());
        setView(chiTietView);
    }
    public void showIndexTraSach() {
        if (indexTraSachView == null) {
            indexTraSachView = new IndexTraSachView();
            indexTraSachView.setOnNavigateTrangChu(() -> {
                sidebarView.setActiveButton(sidebarView.getBtnTrangChu());
                setView(new TrangChuView());
            });
            // Bấm nút "Xác nhận trả sách" ở góc dưới -> sang trang XacNhanTraSachView
            indexTraSachView.getBtnXacNhanTraSach().setOnAction(e -> {
                showXacNhanTraSach(indexTraSachView.getPhieuDangChon());
            });
            // Nháy đúp vào dòng phiếu -> cũng mở trang XacNhanTraSachView
            indexTraSachView.setOnViewChiTiet(this::showXacNhanTraSach);
        }
        setView(indexTraSachView);
    }

    public void showXacNhanTraSach(String[] phieu) {
        XacNhanTraSachView xacNhanView = new XacNhanTraSachView();
        if (phieu != null) {
            String maPhieu = phieu.length > 0 ? phieu[0] : "PM001";
            String tenKH = phieu.length > 1 ? phieu[1] : "Nguyễn Phương Thuý";
            String trangThai = phieu.length > 3 ? phieu[3] : "";
            String tienPhat = "Quá hạn".equalsIgnoreCase(trangThai) ? "15.000VNĐ" : "0VNĐ";
            xacNhanView.setThongTinPhieu(maPhieu, "KH001", tenKH, "16/12/2026", tienPhat);
        }
        xacNhanView.setOnNavigateTraSach(this::showIndexTraSach);
        xacNhanView.getBtnHuy().setOnAction(e -> showIndexTraSach());
        xacNhanView.getBtnXacNhan().setOnAction(e -> showIndexTraSach());
        setView(xacNhanView);
    }
    /**
     * Thay đổi trang hiển thị tại vùng dynamic content mà không tải lại toàn bộ
     * khung
     *
     * @param page View trang chức năng mới (kế thừa Node)
     */
    public void setView(Node page) {
        if (contentArea != null && page != null) {
            contentArea.getChildren().clear();
            contentArea.getChildren().add(page);
        }
    }

    // =========================================================================
    // GETTERS CHO CONTROLLER ĐIỀU PHỐI (Strict Scope Lock)
    // =========================================================================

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