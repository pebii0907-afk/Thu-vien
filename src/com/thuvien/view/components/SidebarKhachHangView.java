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
<<<<<<< HEAD:src/com/thuvien/view/components/SidebarKhachHangView.java
    private Button btnMuaSach;
    private Button btnLichSuMua;
    private Button btnLichSuMuon;
=======
    private Button btnQuanLySach;
    private Button btnQuanLyMuon;
    private Button btnTraSach;
    private Button btnQuanLyKH;
>>>>>>> origin/main:src/com/thuvien/view/components/SidebarView.java
    private Button btnGiaHan;
    private Button btnTreHan;
    private Button btnDangXuat;

    private Button currentActiveBtn;

<<<<<<< HEAD:src/com/thuvien/view/components/SidebarKhachHangView.java
    // Bảng màu khớp giao diện: nền xanh #0E65C8, hộp user #2952BA, chữ trắng #F5F5F5
    private final Color BG_SIDEBAR = Color.web("#0E65C8");
    private final Color USER_BOX_BG = Color.web("#2952BA");
    private final Color ACTIVE_BG = Color.web("#2952BA");
    private final Color HOVER_BG = Color.web("#1D74D8");
    private final Color TEXT_MAIN = Color.web("#F5F5F5");
    private final Color TEXT_MUTED = Color.web("#E6F0FA");
=======
    // Bảng màu giao diện chủ đạo #0E65C8 và màu khi ấn chọn #2952BA
    private final Color BG_SIDEBAR = Color.web("#0E65C8");
    private final Color BORDER_COLOR = Color.web("#0A4FA0");
    private final Color PRIMARY_COLOR = Color.web("#0E65C8");
    private final Color ACTIVE_BG = Color.web("#2952BA");
    private final Color HOVER_BG = Color.web("#1D74D8");
>>>>>>> origin/main:src/com/thuvien/view/components/SidebarView.java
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
                Color.TRANSPARENT, BORDER_COLOR, Color.TRANSPARENT, Color.TRANSPARENT,
                BorderStrokeStyle.NONE, BorderStrokeStyle.SOLID, BorderStrokeStyle.NONE, BorderStrokeStyle.NONE,
                CornerRadii.EMPTY, new BorderWidths(0, 1, 0, 0), Insets.EMPTY)));

        // Tiêu đề Sidebar
        Label lblTitle = new Label("Quản lý thư viện");
        lblTitle.setFont(Font.font("System", FontWeight.EXTRA_BOLD, 20));
<<<<<<< HEAD:src/com/thuvien/view/components/SidebarKhachHangView.java
        lblTitle.setTextFill(TEXT_MAIN);
=======
        lblTitle.setTextFill(TEXT_WHITE);
>>>>>>> origin/main:src/com/thuvien/view/components/SidebarView.java
        lblTitle.setMaxWidth(Double.MAX_VALUE);
        lblTitle.setAlignment(Pos.CENTER);
        lblTitle.setPadding(new Insets(0, 0, 8, 0));

        Separator topLine = new Separator();

<<<<<<< HEAD:src/com/thuvien/view/components/SidebarKhachHangView.java
=======
        // Danh sách nút chức năng (đã xóa mục Mua sách)
>>>>>>> origin/main:src/com/thuvien/view/components/SidebarView.java
        VBox menuBox = new VBox(8);
        menuBox.setPadding(new Insets(12, 0, 0, 0));

        btnTrangChu = createMenuButton("▦  Trang chủ", true);
<<<<<<< HEAD:src/com/thuvien/view/components/SidebarKhachHangView.java
        btnMuaSach = createMenuButton("🛒  Mua sách", false);
        btnLichSuMua = createMenuButton("🧾  Lịch sử mua", false);
        btnLichSuMuon = createMenuButton("📚  Lịch sử mượn", false);
        btnGiaHan = createMenuButton("◷  Gia hạn", false);
        btnTreHan = createMenuButton("⚠  Trễ hạn", false);
=======
        btnQuanLySach = createMenuButton("▯  Quản lý sách", false);
        btnQuanLyMuon = createMenuButton("▢  Quản lý mượn", false);
        btnTraSach = createMenuButton("☑  Trả sách", false);
        btnQuanLyKH = createMenuButton("♧  Quản lý khách hàng", false);
        btnGiaHan = createMenuButton("◷  Gia hạn", false);
        btnTreHan = createMenuButton("$  Trễ hạn", false);
>>>>>>> origin/main:src/com/thuvien/view/components/SidebarView.java

        currentActiveBtn = btnTrangChu;

        menuBox.getChildren().addAll(
<<<<<<< HEAD:src/com/thuvien/view/components/SidebarKhachHangView.java
                btnTrangChu,
                btnMuaSach,
                btnLichSuMua,
                btnLichSuMuon,
                btnGiaHan,
                btnTreHan);
=======
                btnTrangChu, btnQuanLySach,
                btnQuanLyMuon, btnTraSach, btnQuanLyKH, btnGiaHan, btnTreHan);
>>>>>>> origin/main:src/com/thuvien/view/components/SidebarView.java

        // Khoảng trống đẩy phần dưới xuống đáy
        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        Separator bottomLine = new Separator();

        btnDangXuat = createMenuButton("⇥  Đăng xuất", false);
<<<<<<< HEAD:src/com/thuvien/view/components/SidebarKhachHangView.java
        btnDangXuat.setTextFill(TEXT_MAIN);
=======
        btnDangXuat.setTextFill(Color.web("#FECACA"));
>>>>>>> origin/main:src/com/thuvien/view/components/SidebarView.java

        // Khung User 1234 ở đáy
        HBox userBox = new HBox(14);
        userBox.setAlignment(Pos.CENTER_LEFT);
        userBox.setPrefHeight(64);
        userBox.setPadding(new Insets(8, 12, 8, 12));
        userBox.setBackground(
<<<<<<< HEAD:src/com/thuvien/view/components/SidebarKhachHangView.java
                new Background(new BackgroundFill(USER_BOX_BG, new CornerRadii(10), Insets.EMPTY)));
=======
                new Background(new BackgroundFill(Color.web("#0A4FA0"), new CornerRadii(10), Insets.EMPTY)));
>>>>>>> origin/main:src/com/thuvien/view/components/SidebarView.java

        Label lblAvatar = new Label("U");
        lblAvatar.setPrefSize(40, 40);
        lblAvatar.setMinSize(40, 40);
        lblAvatar.setAlignment(Pos.CENTER);
        lblAvatar.setFont(Font.font("System", FontWeight.BOLD, 16));
<<<<<<< HEAD:src/com/thuvien/view/components/SidebarKhachHangView.java
        lblAvatar.setTextFill(USER_BOX_BG);
        lblAvatar.setBackground(new Background(new BackgroundFill(TEXT_MAIN, new CornerRadii(20), Insets.EMPTY)));
=======
        lblAvatar.setTextFill(PRIMARY_COLOR);
        lblAvatar.setBackground(new Background(new BackgroundFill(Color.WHITE, new CornerRadii(20), Insets.EMPTY)));
>>>>>>> origin/main:src/com/thuvien/view/components/SidebarView.java

        Label lblUserName = new Label("User 1234");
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

<<<<<<< HEAD:src/com/thuvien/view/components/SidebarKhachHangView.java
        btn.setOnMousePressed(e -> setActiveButton(btn));

=======
        // Khi bấm chuột vào nút thì tự động đổi nút đó sang màu #2952BA
        btn.setOnMousePressed(e -> setActiveButton(btn));

        // Hiệu ứng khi rê chuột vào/ra
>>>>>>> origin/main:src/com/thuvien/view/components/SidebarView.java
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
<<<<<<< HEAD:src/com/thuvien/view/components/SidebarKhachHangView.java
            btn.setTextFill(TEXT_MAIN);
            btn.setFont(Font.font("System", FontWeight.BOLD, 14));
        } else {
            btn.setBackground(new Background(new BackgroundFill(Color.TRANSPARENT, new CornerRadii(8), Insets.EMPTY)));
            btn.setTextFill(btn == btnDangXuat ? TEXT_MAIN : TEXT_MUTED);
=======
            btn.setTextFill(TEXT_WHITE);
            btn.setFont(Font.font("System", FontWeight.BOLD, 14));
        } else {
            btn.setBackground(new Background(new BackgroundFill(Color.TRANSPARENT, new CornerRadii(8), Insets.EMPTY)));
            btn.setTextFill(btn == btnDangXuat ? Color.web("#FECACA") : TEXT_WHITE);
>>>>>>> origin/main:src/com/thuvien/view/components/SidebarView.java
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

<<<<<<< HEAD:src/com/thuvien/view/components/SidebarKhachHangView.java
    public Button getBtnMuaSach() {
        return btnMuaSach;
    }

    public Button getBtnLichSuMua() {
        return btnLichSuMua;
=======
    public Button getBtnQuanLySach() {
        return btnQuanLySach;
    }

    public Button getBtnQuanLyMuon() {
        return btnQuanLyMuon;
    }

    public Button getBtnTraSach() {
        return btnTraSach;
>>>>>>> origin/main:src/com/thuvien/view/components/SidebarView.java
    }

    public Button getBtnQuanLyKH() {
        return btnQuanLyKH;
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