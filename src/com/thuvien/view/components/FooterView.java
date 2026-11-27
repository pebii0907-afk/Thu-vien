package com.thuvien.view.components;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;

/**
 * FooterView - Thanh trạng thái dưới cùng (Fixed Component)
 * Tuân thủ kiến trúc JavaFX MVC Dashboard
 */
public class FooterView extends HBox {

    private Label lblStatus;
    private Label lblSystemInfo;
    private Label lblStatusBadge;

    public FooterView() {
        initUI();
    }

    private void initUI() {
        this.getStyleClass().add("footer");
        this.setAlignment(Pos.CENTER_LEFT);
        this.setSpacing(16);
        this.setPadding(new Insets(8, 24, 8, 24));
        this.setPrefHeight(36);

        // Trạng thái hệ thống
        lblStatusBadge = new Label("● Online");
        lblStatusBadge.getStyleClass().add("footer-status-badge");

        lblStatus = new Label("Hệ thống Quản lý Thư viện sẵn sàng");
        lblStatus.getStyleClass().add("footer-text");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        lblSystemInfo = new Label("Phiên bản 1.0.0 | © 2026 Library Management");
        lblSystemInfo.getStyleClass().add("footer-text");

        this.getChildren().addAll(lblStatusBadge, lblStatus, spacer, lblSystemInfo);
    }

    // =========================================================================
    // GETTERS CHO CONTROLLER
    // =========================================================================

    public Label getLblStatus() {
        return lblStatus;
    }

    public Label getLblSystemInfo() {
        return lblSystemInfo;
    }

    public Label getLblStatusBadge() {
        return lblStatusBadge;
    }
}
