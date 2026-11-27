package com.thuvien.view.components;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

import java.util.ArrayList;
import java.util.List;

/**
 * SidebarView - Thanh điều hướng chức năng bên trái (Fixed Component)
 * Tuân thủ kiến trúc JavaFX MVC Dashboard & CSS Figma
 */
public class SidebarView extends VBox {

    // Tiêu đề thương hiệu
    private Label lblTitle;

    // Danh sách các nút điều hướng chức năng
    private Button btnTrangChu;
    private Button btnQuanLySach;
    private Button btnMuaSach;
    private Button btnQuanLyMuon;
    private Button btnTraSach;
    private Button btnQuanLyKhachHang;
    private Button btnGiaHan;
    private Button btnDangXuat;

    // Danh sách quản lý tất cả menu buttons để toggle active state
    private final List<Button> menuButtons = new ArrayList<>();

    // Thẻ thông tin người dùng
    private HBox userProfileCard;
    private Label lblUserName;
    private Label lblUserRole;

    public SidebarView() {
        initUI();
    }

    private void initUI() {
        // Áp dụng CSS class cho Sidebar
        this.getStyleClass().add("sidebar");
        this.setSpacing(12);
        this.setPadding(new Insets(24, 16, 16, 16));

        // 1. Brand Logo / Title ("Quản lý thư viện")
        VBox titleContainer = new VBox();
        titleContainer.getStyleClass().add("sidebar-title-container");
        titleContainer.setAlignment(Pos.CENTER);

        lblTitle = new Label("Quản lý thư viện");
        lblTitle.getStyleClass().add("sidebar-title");
        titleContainer.getChildren().add(lblTitle);

        // Divider trên
        Region topDivider = new Region();
        topDivider.getStyleClass().add("sidebar-divider");

        // 2. Navigation Menu Container
        VBox menuContainer = new VBox();
        menuContainer.getStyleClass().add("sidebar-menu-container");
        menuContainer.setSpacing(8);

        // Khởi tạo các nút menu tương ứng thiết kế Figma
        btnTrangChu = createMenuButton("▦   Trang chủ", false);
        btnQuanLySach = createMenuButton("▯   Quản lý sách", true);
        btnMuaSach = createMenuButton("🛒   Mua sách", false);
        btnQuanLyMuon = createMenuButton("▢   Quản lý mượn", true);
        btnTraSach = createMenuButton("☑   Trả sách", false);
        btnQuanLyKhachHang = createMenuButton("♧   Quản lý khách hàng", false);
        btnGiaHan = createMenuButton("◷   Gia hạn", false);

        // Mặc định chọn Trang chủ
        setActiveButton(btnTrangChu);

        menuContainer.getChildren().addAll(
                btnTrangChu,
                btnQuanLySach,
                btnMuaSach,
                btnQuanLyMuon,
                btnTraSach,
                btnQuanLyKhachHang,
                btnGiaHan
        );

        // ScrollPane bọc menu để hỗ trợ màn hình độ phân giải thấp
        ScrollPane scrollPane = new ScrollPane(menuContainer);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        VBox.setVgrow(scrollPane, Priority.ALWAYS);

        // Spacer đẩy phần chân trang xuống đáy
        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        // Divider dưới
        Region bottomDivider = new Region();
        bottomDivider.getStyleClass().add("sidebar-divider");

        // 3. Nút Đăng xuất
        btnDangXuat = new Button("⇥   Đăng xuất");
        btnDangXuat.getStyleClass().addAll("sidebar-menu-btn", "logout-btn");
        btnDangXuat.setMaxWidth(Double.MAX_VALUE);

        // 4. User Profile Card (Rectangle 12 từ Figma)
        userProfileCard = new HBox(12);
        userProfileCard.getStyleClass().add("user-profile-card");
        userProfileCard.setAlignment(Pos.CENTER_LEFT);

        // Avatar tròn tối giản
        Circle avatarCircle = new Circle(20);
        avatarCircle.setFill(Color.WHITE);
        avatarCircle.setStroke(Color.rgb(255, 255, 255, 0.4));
        avatarCircle.setStrokeWidth(1.5);

        VBox userInfoBox = new VBox(2);
        lblUserName = new Label("User 1234");
        lblUserName.getStyleClass().add("user-profile-name");

        lblUserRole = new Label("Thủ thư");
        lblUserRole.getStyleClass().add("user-profile-role");

        userInfoBox.getChildren().addAll(lblUserName, lblUserRole);
        userProfileCard.getChildren().addAll(avatarCircle, userInfoBox);

        // Thêm tất cả vào Sidebar
        this.getChildren().addAll(
                titleContainer,
                topDivider,
                scrollPane,
                bottomDivider,
                btnDangXuat,
                userProfileCard
        );
    }

    /**
     * Tạo nút menu với icon và mũi tên dropdown nếu có
     */
    private Button createMenuButton(String text, boolean hasChevron) {
        Button btn = new Button();
        btn.getStyleClass().add("sidebar-menu-btn");
        btn.setMaxWidth(Double.MAX_VALUE);

        if (hasChevron) {
            BorderPane content = new BorderPane();
            Label lblText = new Label(text);
            lblText.getStyleClass().add("sidebar-menu-text");
            lblText.setTextFill(Color.web("#F5F5F5"));

            Label lblChevron = new Label("⌵");
            lblChevron.getStyleClass().add("sidebar-chevron");

            content.setLeft(lblText);
            content.setRight(lblChevron);
            btn.setGraphic(content);
            content.prefWidthProperty().bind(btn.widthProperty().subtract(32));
        } else {
            btn.setText(text);
        }

        menuButtons.add(btn);
        return btn;
    }

    /**
     * Chuyển đổi trạng thái nút đang được kích hoạt (Active)
     */
    public void setActiveButton(Button activeButton) {
        for (Button btn : menuButtons) {
            btn.getStyleClass().remove("sidebar-menu-btn-active");
        }
        if (activeButton != null && !activeButton.getStyleClass().contains("sidebar-menu-btn-active")) {
            activeButton.getStyleClass().add("sidebar-menu-btn-active");
        }
    }

    // =========================================================================
    // GETTERS CHO CONTROLLER GẮN SỰ KIỆN (Strict Scope Lock)
    // =========================================================================

    public Button getBtnTrangChu() {
        return btnTrangChu;
    }

    public Button getBtnQuanLySach() {
        return btnQuanLySach;
    }

    public Button getBtnMuaSach() {
        return btnMuaSach;
    }

    public Button getBtnQuanLyMuon() {
        return btnQuanLyMuon;
    }

    public Button getBtnTraSach() {
        return btnTraSach;
    }

    public Button getBtnQuanLyKhachHang() {
        return btnQuanLyKhachHang;
    }

    public Button getBtnGiaHan() {
        return btnGiaHan;
    }

    public Button getBtnDangXuat() {
        return btnDangXuat;
    }

    public Label getLblUserName() {
        return lblUserName;
    }

    public Label getLblUserRole() {
        return lblUserRole;
    }

    public HBox getUserProfileCard() {
        return userProfileCard;
    }
}
