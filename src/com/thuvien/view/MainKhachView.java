package com.thuvien.view;

import com.thuvien.view.auth.LoginView;
import com.thuvien.view.components.HeaderView;
import com.thuvien.view.components.SidebarKhachHangView;
import com.thuvien.view.pages.hoatdongkhachhang.ChiTietLichSuMuonView;
import com.thuvien.view.pages.hoatdongkhachhang.ChiTietSachView;
import com.thuvien.view.pages.hoatdongkhachhang.ChiTietTreHanView;
import com.thuvien.view.pages.hoatdongkhachhang.GiaHanView;
import com.thuvien.view.pages.hoatdongkhachhang.LichSuMuaView;
import com.thuvien.view.pages.hoatdongkhachhang.LichSuMuonView;
import com.thuvien.view.pages.hoatdongkhachhang.MuaSachView;
import com.thuvien.view.pages.hoatdongkhachhang.TrangChuKhachHangView;
import com.thuvien.view.pages.hoatdongkhachhang.TreHanView;
import com.thuvien.view.pages.hoatdongkhachhang.XacNhanGiaHanView;
import com.thuvien.view.pages.hoatdongkhachhang.XacNhanMuaSachView;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class MainKhachView extends BorderPane {

    private SidebarKhachHangView sidebarView;
    private HeaderView headerView;

    private StackPane contentArea;
    private ScrollPane contentScrollPane;
    private StackPane contentHolder;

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

    public MainKhachView() {
        initUI();
    }

    private void initUI() {
        this.setPrefSize(1440, 900);
        this.setBackground(new Background(
                new BackgroundFill(Color.web("#F4F6F9"), CornerRadii.EMPTY, Insets.EMPTY)));

        sidebarView = new SidebarKhachHangView();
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
        showTrangChuKhachHang();
    }

    private void bindSidebarNavigation() {
        sidebarView.getBtnTrangChu().setOnAction(e -> {
            sidebarView.setActiveButton(sidebarView.getBtnTrangChu());
            showTrangChuKhachHang();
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
            showGiaHan();
        });

        sidebarView.getBtnTreHan().setOnAction(e -> {
            sidebarView.setActiveButton(sidebarView.getBtnTreHan());
            showTreHan();
        });

        sidebarView.getBtnDangXuat().setOnAction(e -> {
            if (getScene() != null && getScene().getWindow() instanceof Stage stage) {
                LoginView loginView = new LoginView(stage);
                stage.setScene(new Scene(loginView, 1440, 900));
            }
        });
    }

    public void showTrangChuKhachHang() {
        if (trangChuKhachHangView == null) {
            trangChuKhachHangView = new TrangChuKhachHangView();
            trangChuKhachHangView.setOnSelectBookDetail(this::showChiTietSach);
        }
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
        setView(giaHanView.createContent());
    }

    public void showLichSuMuon() {
        if (lichSuMuonView == null) {
            lichSuMuonView = new LichSuMuonView();
            lichSuMuonView.setOnOpenChiTietLichSuMuon(this::showChiTietLichSuMuon);
            lichSuMuonView.setOnOpenXacNhanGiaHan(this::showXacNhanGiaHan);
        }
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

    public SidebarKhachHangView getSidebarView() {
        return sidebarView;
    }

    public HeaderView getHeaderView() {
        return headerView;
    }

    public StackPane getContentArea() {
        return contentArea;
    }
}