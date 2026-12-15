package com.thuvien.view;

import com.thuvien.view.components.HeaderView;
import com.thuvien.view.components.SidebarView;
import com.thuvien.view.pages.TrangChuView;
import com.thuvien.view.pages.khachhang.ChiTietLichSuMuonView;
import com.thuvien.view.pages.khachhang.ChiTietTreHanView;
import com.thuvien.view.pages.khachhang.GiaHanView;
import com.thuvien.view.pages.khachhang.LichSuMuaView;
import com.thuvien.view.pages.khachhang.LichSuMuonView;
import com.thuvien.view.pages.khachhang.MuaSachView;
import com.thuvien.view.pages.khachhang.TrangChuKhachHangView;
import com.thuvien.view.pages.khachhang.TreHanView;
import com.thuvien.view.pages.khachhang.XacNhanGiaHanView;
import com.thuvien.view.pages.khachhang.XacNhanMuaSachView;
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
    private GiaHanView indexKhachHangView;
    private TrangChuKhachHangView trangChuKhachHangView;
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

        sidebarView.getBtnMuaSach().setOnAction(e -> {
            sidebarView.setActiveButton(sidebarView.getBtnMuaSach());
            showMuaSach();
        });

        sidebarView.getBtnQuanLyMuon().setOnAction(e -> {
            sidebarView.setActiveButton(sidebarView.getBtnQuanLyMuon());
            showTreHan();
        });

        sidebarView.getBtnQuanLyKH().setOnAction(e -> {
            sidebarView.setActiveButton(sidebarView.getBtnQuanLyKH());
            showIndexKhachHang();
        });

        sidebarView.getBtnGiaHan().setOnAction(e -> {
            sidebarView.setActiveButton(sidebarView.getBtnGiaHan());
            showGiaHan();
        });
    }

    public void showIndexKhachHang() {
        if (indexKhachHangView == null) {
            indexKhachHangView = new GiaHanView();
        }
        setView(indexKhachHangView.createContent());
    }

    public void showMuaSach() {
        if (muaSachView == null) {
            muaSachView = new MuaSachView();
        }
        setView(muaSachView.createContent());
    }

    public void showLichSuMua() {
        if (lichSuMuaView == null) {
            lichSuMuaView = new LichSuMuaView();
        }
        setView(lichSuMuaView.createContent());
    }

    public void showXacNhanMuaSach() {
        if (xacNhanMuaSachView == null) {
            xacNhanMuaSachView = new XacNhanMuaSachView();
        }
        setView(xacNhanMuaSachView.createContent());
    }

    public void showGiaHan() {
        if (giaHanView == null) {
            giaHanView = new GiaHanView();
        }
        setView(giaHanView.createContent());
    }

    public void showTrangChuKhachHang() {
        if (trangChuKhachHangView == null) {
            trangChuKhachHangView = new TrangChuKhachHangView();
        }
        setView(trangChuKhachHangView.createContent());
    }

    public void showLichSuMuon() {
        if (lichSuMuonView == null) {
            lichSuMuonView = new LichSuMuonView();
        }
        setView(lichSuMuonView.createContent());
    }

    public void showChiTietLichSuMuon() {
        if (chiTietLichSuMuonView == null) {
            chiTietLichSuMuonView = new ChiTietLichSuMuonView();
        }
        setView(chiTietLichSuMuonView.createContent());
    }

    public void showTreHan() {
        if (treHanView == null) {
            treHanView = new TreHanView();
        }
        setView(treHanView.createContent());
    }

    public void showChiTietTreHan() {
        if (chiTietTreHanView == null) {
            chiTietTreHanView = new ChiTietTreHanView();
        }
        setView(chiTietTreHanView.createContent());
    }

    public void showXacNhanGiaHan() {
        if (xacNhanGiaHanView == null) {
            xacNhanGiaHanView = new XacNhanGiaHanView();
        }
        setView(xacNhanGiaHanView.createContent());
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