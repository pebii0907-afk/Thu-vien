package com.thuvien.view.components;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.Border;
import javafx.scene.layout.BorderStroke;
import javafx.scene.layout.BorderStrokeStyle;
import javafx.scene.layout.BorderWidths;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class SidebarView extends VBox {

    private Button btnTrangChu;
    private Button btnQuanLySach;
    private Button btnMuaSach;
    private Button btnQuanLyMuon;
    private Button btnTraSach;
    private Button btnQuanLyKH;
    private Button btnGiaHan;
    private Button btnDangXuat;

    private Button currentActiveBtn;

    // Bảng màu giao diện (thay cho biến màu trong CSS)
    private final Color BG_SIDEBAR = Color.WHITE;
    private final Color BORDER_COLOR = Color.web("#E5E7EB");
    private final Color PRIMARY_COLOR = Color.web("#0E65C8");
    private final Color ACTIVE_BG = Color.web("#EFF6FF");
    private final Color HOVER_BG = Color.web("#F3F4F6");
    private final Color TEXT_MAIN = Color.web("#1F2937");
    private final Color TEXT_MUTED = Color.web("#4B5563");

    public SidebarView() {
        this.setPrefWidth(312);
        this.setMinWidth(312);
        this.setMaxWidth(312);
        this.setPadding(new Insets(24, 16, 16, 16));
        this.setSpacing(12);

        // Nền trắng + viền phải mỏng ngăn cách với phần nội dung
        this.setBackground(new Background(new BackgroundFill(BG_SIDEBAR, CornerRadii.EMPTY, Insets.EMPTY)));
        this.setBorder(new Border(new BorderStroke(
                Color.TRANSPARENT, BORDER_COLOR, Color.TRANSPARENT, Color.TRANSPARENT,
                BorderStrokeStyle.NONE, BorderStrokeStyle.SOLID, BorderStrokeStyle.NONE, BorderStrokeStyle.NONE,
                CornerRadii.EMPTY, new BorderWidths(0, 1, 0, 0), Insets.EMPTY)));

        // Tiêu đề Sidebar
        Label lblTitle = new Label("Quản lý thư viện");
        lblTitle.setFont(Font.font("System", FontWeight.EXTRA_BOLD, 20));
        lblTitle.setTextFill(PRIMARY_COLOR);
        lblTitle.setMaxWidth(Double.MAX_VALUE);
        lblTitle.setAlignment(Pos.CENTER);
        lblTitle.setPadding(new Insets(0, 0, 8, 0));

        Separator topLine = new Separator();

        // Danh sách nút chức năng
        VBox menuBox = new VBox(8);
        menuBox.setPadding(new Insets(12, 0, 0, 0));

        btnTrangChu = createMenuButton("▦  Trang chủ", true);
        btnQuanLySach = createMenuButton("▯  Quản lý sách", false);
        btnMuaSach = createMenuButton("🛒  Mua sách", false);
        btnQuanLyMuon = createMenuButton("▢  Quản lý mượn", false);
        btnTraSach = createMenuButton("☑  Trả sách", false);
        btnQuanLyKH = createMenuButton("♧  Quản lý khách hàng", false);
        btnGiaHan = createMenuButton("◷  Gia hạn", false);

        currentActiveBtn = btnTrangChu;

        menuBox.getChildren().addAll(
                btnTrangChu, btnQuanLySach, btnMuaSach,
                btnQuanLyMuon, btnTraSach, btnQuanLyKH, btnGiaHan);

        // Khoảng trống đẩy phần dưới xuống đáy
        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        Separator bottomLine = new Separator();

        btnDangXuat = createMenuButton("⇥  Đăng xuất", false);
        btnDangXuat.setTextFill(Color.web("#DC2626")); // Chữ đỏ cho nút đăng xuất

        // Khung User 1234 ở đáy
        HBox userBox = new HBox(14);
        userBox.setAlignment(Pos.CENTER_LEFT);
        userBox.setPrefHeight(64);
        userBox.setPadding(new Insets(8, 12, 8, 12));
        userBox.setBackground(
                new Background(new BackgroundFill(Color.web("#F9FAFB"), new CornerRadii(10), Insets.EMPTY)));

        Label lblAvatar = new Label("U");
        lblAvatar.setPrefSize(40, 40);
        lblAvatar.setMinSize(40, 40);
        lblAvatar.setAlignment(Pos.CENTER);
        lblAvatar.setFont(Font.font("System", FontWeight.BOLD, 16));
        lblAvatar.setTextFill(Color.WHITE);
        lblAvatar.setBackground(new Background(new BackgroundFill(PRIMARY_COLOR, new CornerRadii(20), Insets.EMPTY)));

        Label lblUserName = new Label("User 1234");
        lblUserName.setFont(Font.font("System", FontWeight.BOLD, 15));
        lblUserName.setTextFill(TEXT_MAIN);

        userBox.getChildren().addAll(lblAvatar, lblUserName);

        this.getChildren().addAll(lblTitle, topLine, menuBox, spacer, bottomLine, btnDangXuat, userBox);
    }

    private Button createMenuButton(String text, boolean isActive) {
        Button btn = new Button(text);
        btn.setMaxWidth(Double.MAX_VALUE);
        btn.setAlignment(Pos.CENTER_LEFT);
        btn.setPadding(new Insets(12, 16, 12, 16));
        btn.setCursor(Cursor.HAND);
        btn.setBorder(Border.EMPTY);

        applyButtonStyle(btn, isActive);

        // Hiệu ứng khi rê chuột vào/ra (thay thế :hover trong CSS)
        btn.setOnMouseEntered(e -> {
            if (btn != currentActiveBtn) {
                btn.setBackground(new Background(new BackgroundFill(HOVER_BG, new CornerRadii(8), Insets.EMPTY)));
            }
        });
        btn.setOnMouseExited(e -> {
            if (btn != currentActiveBtn) {
                btn.setBackground(
                        new Background(new BackgroundFill(Color.TRANSPARENT, new CornerRadii(8), Insets.EMPTY)));
            }
        });

        return btn;
    }

    private void applyButtonStyle(Button btn, boolean isActive) {
        if (isActive) {
            btn.setBackground(new Background(new BackgroundFill(ACTIVE_BG, new CornerRadii(8), Insets.EMPTY)));
            btn.setTextFill(PRIMARY_COLOR);
            btn.setFont(Font.font("System", FontWeight.BOLD, 14));
        } else {
            btn.setBackground(new Background(new BackgroundFill(Color.TRANSPARENT, new CornerRadii(8), Insets.EMPTY)));
            btn.setTextFill(btn == btnDangXuat ? Color.web("#DC2626") : TEXT_MUTED);
            btn.setFont(Font.font("System", FontWeight.MEDIUM, 14));
        }
    }

    /**
     * Gọi hàm này trong Controller khi người dùng bấm chuyển trang để đổi màu nút
     * đang chọn
     */
    public void setActiveButton(Button selectedBtn) {
        if (currentActiveBtn != null) {
            applyButtonStyle(currentActiveBtn, false);
        }
        currentActiveBtn = selectedBtn;
        if (currentActiveBtn != null) {
            applyButtonStyle(currentActiveBtn, true);
        }
    }

    // Các hàm lấy nút để bắt sự kiện chuyển trang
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

    public Button getBtnQuanLyKH() {
        return btnQuanLyKH;
    }

    public Button getBtnGiaHan() {
        return btnGiaHan;
    }

    public Button getBtnDangXuat() {
        return btnDangXuat;
    }
}