package com.thuvien.view.components;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

/**
 * HeaderView - Thanh tiêu đề trên cùng (Fixed Component)
 * Tuân thủ kiến trúc JavaFX MVC Dashboard & CSS Figma
 */
public class HeaderView extends HBox {

    // Nút Quay lại bên trái
    private Button btnQuayLai;

    // Ô tìm kiếm ở giữa
    private TextField txtTimKiem;

    // Logo & Tiêu đề ứng dụng bên phải
    private Label lblBrandTitle;
    private Label lblBrandIcon;
    private HBox brandingBox;

    public HeaderView() {
        initUI();
    }

    private void initUI() {
        // Áp dụng CSS class cho Header
        this.getStyleClass().add("header");
        this.setAlignment(Pos.CENTER_LEFT);
        this.setSpacing(20);
        this.setPadding(new Insets(16, 28, 16, 28));
        this.setPrefHeight(84);
        this.setMinHeight(84);
        this.setMaxHeight(84);

        // 1. Bên trái: Nút "< Quay lại" (Figma: color #0E65C8, 22px, font-weight 500)
        btnQuayLai = new Button("<  Quay lại");
        btnQuayLai.getStyleClass().add("header-back-btn");

        // 2. Ở giữa: Khung Tìm kiếm (Figma: Rectangle 6, width 778px, height 47px, radius 16px)
        HBox searchContainer = new HBox();
        searchContainer.getStyleClass().add("header-search-container");
        searchContainer.setAlignment(Pos.CENTER);
        HBox.setHgrow(searchContainer, Priority.ALWAYS);

        txtTimKiem = new TextField();
        txtTimKiem.setPromptText("🔍  Tìm kiếm trong quản lý khách hàng...");
        txtTimKiem.getStyleClass().add("header-search-box");
        txtTimKiem.setPrefHeight(46);
        txtTimKiem.setPrefWidth(580);
        txtTimKiem.setMaxWidth(750);
        HBox.setHgrow(txtTimKiem, Priority.SOMETIMES);

        searchContainer.getChildren().add(txtTimKiem);

        // 3. Bên phải: Logo & Tên phần mềm (Figma: "Quản lý thư viện", Italic, 24px, Bold 700, #241C1C)
        brandingBox = new HBox(12);
        brandingBox.getStyleClass().add("header-branding");
        brandingBox.setAlignment(Pos.CENTER_RIGHT);

        lblBrandIcon = new Label("📖✨");
        lblBrandIcon.setStyle("-fx-font-size: 26px;");

        lblBrandTitle = new Label("Quản lý thư viện");
        lblBrandTitle.getStyleClass().add("header-brand-title");

        brandingBox.getChildren().addAll(lblBrandIcon, lblBrandTitle);

        // Thêm vào Header theo thứ tự trái -> giữa -> phải
        this.getChildren().addAll(btnQuayLai, searchContainer, brandingBox);
    }

    // =========================================================================
    // GETTERS CHO CONTROLLER GẮN SỰ KIỆN (Strict Scope Lock)
    // =========================================================================

    public Button getBtnQuayLai() {
        return btnQuayLai;
    }

    public TextField getTxtTimKiem() {
        return txtTimKiem;
    }

    public Label getLblBrandTitle() {
        return lblBrandTitle;
    }

    public Label getLblBrandIcon() {
        return lblBrandIcon;
    }

    public HBox getBrandingBox() {
        return brandingBox;
    }
}
