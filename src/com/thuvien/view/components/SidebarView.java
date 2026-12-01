package com.thuvien.view.components;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

public class SidebarView extends VBox {

    private Button btnTrangChu;
    private Button btnQuanLySach;
    private Button btnMuaSach;
    private Button btnQuanLyMuon;
    private Button btnTraSach;
    private Button btnQuanLyKH;
    private Button btnGiaHan;
    private Button btnDangXuat;

    public SidebarView() {
        this.getStyleClass().add("sidebar");
        this.setPrefWidth(312);
        this.setMinWidth(312);
        this.setMaxWidth(312);

        // Tiêu đề Sidebar
        Label lblTitle = new Label("Quản lý thư viện");
        lblTitle.getStyleClass().add("sidebar-title");
        lblTitle.setMaxWidth(Double.MAX_VALUE);
        lblTitle.setAlignment(Pos.CENTER);

        Separator topLine = new Separator();
        topLine.getStyleClass().add("sidebar-divider");

        // Danh sách nút chức năng
        VBox menuBox = new VBox(8);
        menuBox.setPadding(new Insets(16, 0, 0, 0));

        btnTrangChu = createMenuButton("▦  Trang chủ", true);
        btnQuanLySach = createMenuButton("▯  Quản lý sách", false);
        btnMuaSach = createMenuButton("🛒  Mua sách", false);
        btnQuanLyMuon = createMenuButton("▢  Quản lý mượn", false);
        btnTraSach = createMenuButton("☑  Trả sách", false);
        btnQuanLyKH = createMenuButton("♧  Quản lý khách hàng", false);
        btnGiaHan = createMenuButton("◷  Gia hạn", false);

        menuBox.getChildren().addAll(
            btnTrangChu, btnQuanLySach, btnMuaSach,
            btnQuanLyMuon, btnTraSach, btnQuanLyKH, btnGiaHan
        );

        // Khoảng trống đẩy phần dưới xuống đáy
        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        Separator bottomLine = new Separator();
        bottomLine.getStyleClass().add("sidebar-divider");

        btnDangXuat = createMenuButton("⇥  Đăng xuất", false);

        // Khung User 1234 ở đáy
        HBox userBox = new HBox(14);
        userBox.getStyleClass().add("user-box");
        userBox.setAlignment(Pos.CENTER_LEFT);
        userBox.setPrefHeight(77);

        Label lblAvatar = new Label("U");
        lblAvatar.getStyleClass().add("user-avatar");

        Label lblUserName = new Label("User 1234");
        lblUserName.getStyleClass().add("user-name");

        userBox.getChildren().addAll(lblAvatar, lblUserName);

        this.getChildren().addAll(lblTitle, topLine, menuBox, spacer, bottomLine, btnDangXuat, userBox);
    }

    private Button createMenuButton(String text, boolean isActive) {
        Button btn = new Button(text);
        btn.getStyleClass().add("menu-btn");
        if (isActive) {
            btn.getStyleClass().add("menu-btn-active");
        }
        btn.setMaxWidth(Double.MAX_VALUE);
        btn.setAlignment(Pos.CENTER_LEFT);
        return btn;
    }

    // Các hàm lấy nút để bắt sự kiện chuyển trang
    public Button getBtnTrangChu() { return btnTrangChu; }
    public Button getBtnQuanLySach() { return btnQuanLySach; }
    public Button getBtnMuaSach() { return btnMuaSach; }
    public Button getBtnQuanLyMuon() { return btnQuanLyMuon; }
    public Button getBtnTraSach() { return btnTraSach; }
    public Button getBtnQuanLyKH() { return btnQuanLyKH; }
    public Button getBtnGiaHan() { return btnGiaHan; }
    public Button getBtnDangXuat() { return btnDangXuat; }
}