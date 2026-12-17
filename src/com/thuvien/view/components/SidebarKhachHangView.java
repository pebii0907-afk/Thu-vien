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

public class SidebarKhachHangView extends VBox {

    private Button btnTrangChu;
    private Button btnMuaSach;
    private Button btnLichSuMua;
    private Button btnLichSuMuon;
    private Button btnGiaHan;
    private Button btnTreHan;
    private Button btnDangXuat;

    private Button currentActiveBtn;

    // Bảng màu khớp giao diện: nền xanh #0E65C8, hộp user #2952BA, chữ trắng #F5F5F5
    private final Color BG_SIDEBAR = Color.web("#0E65C8");
    private final Color USER_BOX_BG = Color.web("#2952BA");
    private final Color ACTIVE_BG = Color.web("#2952BA");
    private final Color HOVER_BG = Color.web("#1D74D8");
    private final Color TEXT_MAIN = Color.web("#F5F5F5");
    private final Color TEXT_MUTED = Color.web("#E6F0FA");
    private final Color TEXT_WHITE = Color.WHITE;

    public SidebarKhachHangView() {
        this.setPrefWidth(312);
        this.setMinWidth(312);
        this.setMaxWidth(312);
        this.setPadding(new Insets(24, 16, 16, 16));
        this.setSpacing(12);

        // Nền xanh #0E65C8 + viền phải ngăn cách với phần nội dung
        this.setBackground(new Background(new BackgroundFill(BG_SIDEBAR, CornerRadii.EMPTY, Insets.EMPTY)));
        this.setBorder(new Border(new BorderStroke(
                Color.TRANSPARENT, Color.web("#2952BA"), Color.TRANSPARENT, Color.TRANSPARENT,
                BorderStrokeStyle.NONE, BorderStrokeStyle.SOLID, BorderStrokeStyle.NONE, BorderStrokeStyle.NONE,
                CornerRadii.EMPTY, new BorderWidths(0, 1, 0, 0), Insets.EMPTY)));

        Label lblTitle = new Label("Thư viện khách hàng");
        lblTitle.setFont(Font.font("System", FontWeight.EXTRA_BOLD, 20));
        lblTitle.setTextFill(TEXT_MAIN);
        lblTitle.setMaxWidth(Double.MAX_VALUE);
        lblTitle.setAlignment(Pos.CENTER);
        lblTitle.setPadding(new Insets(0, 0, 8, 0));

        Separator topLine = new Separator();
        topLine.setStyle("-fx-background-color: #68A3E8;");

        VBox menuBox = new VBox(8);
        menuBox.setPadding(new Insets(12, 0, 0, 0));

        btnTrangChu = createMenuButton("▦  Trang chủ", true);
        btnMuaSach = createMenuButton("🛒  Mua sách", false);
        btnLichSuMua = createMenuButton("🧾  Lịch sử mua", false);
        btnLichSuMuon = createMenuButton("📚  Lịch sử mượn", false);
        btnGiaHan = createMenuButton("◷  Gia hạn", false);
        btnTreHan = createMenuButton("⚠  Trễ hạn", false);

        currentActiveBtn = btnTrangChu;

        menuBox.getChildren().addAll(
                btnTrangChu,
                btnMuaSach,
                btnLichSuMua,
                btnLichSuMuon,
                btnGiaHan,
                btnTreHan);

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        Separator bottomLine = new Separator();
        bottomLine.setStyle("-fx-background-color: #68A3E8;");

        btnDangXuat = createMenuButton("⇥  Đăng xuất", false);
        btnDangXuat.setTextFill(TEXT_MAIN);

        HBox userBox = new HBox(14);
        userBox.setAlignment(Pos.CENTER_LEFT);
        userBox.setPrefHeight(64);
        userBox.setPadding(new Insets(8, 12, 8, 12));
        userBox.setBackground(
                new Background(new BackgroundFill(USER_BOX_BG, new CornerRadii(10), Insets.EMPTY)));

        Label lblAvatar = new Label("K");
        lblAvatar.setPrefSize(40, 40);
        lblAvatar.setMinSize(40, 40);
        lblAvatar.setAlignment(Pos.CENTER);
        lblAvatar.setFont(Font.font("System", FontWeight.BOLD, 16));
        lblAvatar.setTextFill(USER_BOX_BG);
        lblAvatar.setBackground(new Background(new BackgroundFill(TEXT_MAIN, new CornerRadii(20), Insets.EMPTY)));

        Label lblUserName = new Label("Khách hàng");
        lblUserName.setFont(Font.font("System", FontWeight.BOLD, 15));
        lblUserName.setTextFill(TEXT_WHITE);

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

        btn.setOnMousePressed(e -> setActiveButton(btn));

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
            btn.setTextFill(TEXT_MAIN);
            btn.setFont(Font.font("System", FontWeight.BOLD, 14));
        } else {
            btn.setBackground(new Background(new BackgroundFill(Color.TRANSPARENT, new CornerRadii(8), Insets.EMPTY)));
            btn.setTextFill(btn == btnDangXuat ? TEXT_MAIN : TEXT_MUTED);
            btn.setFont(Font.font("System", FontWeight.MEDIUM, 14));
        }
    }

    public void setActiveButton(Button selectedBtn) {
        if (currentActiveBtn != null) {
            applyButtonStyle(currentActiveBtn, false);
        }
        currentActiveBtn = selectedBtn;
        if (currentActiveBtn != null) {
            applyButtonStyle(currentActiveBtn, true);
        }
    }

    public Button getBtnTrangChu() {
        return btnTrangChu;
    }

    public Button getBtnMuaSach() {
        return btnMuaSach;
    }

    public Button getBtnLichSuMua() {
        return btnLichSuMua;
    }

    public Button getBtnLichSuMuon() {
        return btnLichSuMuon;
    }

    public Button getBtnGiaHan() {
        return btnGiaHan;
    }

    public Button getBtnTreHan() {
        return btnTreHan;
    }

    public Button getBtnDangXuat() {
        return btnDangXuat;
    }
}