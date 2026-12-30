package com.thuvien.view.components;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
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

public class HeaderView extends HBox {

    private TextField txtSearch;

    public HeaderView() {
        this.setPrefHeight(84);
        this.setMinHeight(84);
        this.setMaxHeight(84);
        this.setAlignment(Pos.CENTER_LEFT);
        this.setSpacing(16);
        this.setPadding(new Insets(0, 32, 0, 32));

        // Nền trắng + viền dưới mỏng ngăn cách với vùng nội dung
        this.setBackground(new Background(new BackgroundFill(Color.WHITE, CornerRadii.EMPTY, Insets.EMPTY)));
        this.setBorder(new Border(new BorderStroke(
                Color.TRANSPARENT, Color.TRANSPARENT, Color.web("#E5E7EB"), Color.TRANSPARENT,
                BorderStrokeStyle.NONE, BorderStrokeStyle.NONE, BorderStrokeStyle.SOLID, BorderStrokeStyle.NONE,
                CornerRadii.EMPTY, new BorderWidths(0, 0, 1, 0), Insets.EMPTY)));

        // Ô tìm kiếm dành cho luồng khách hàng
        txtSearch = new TextField();
        txtSearch.setPromptText("Tìm kiếm sách, phiếu mượn, gia hạn...");
        txtSearch.setPrefWidth(650);
        txtSearch.setMinWidth(180);
        txtSearch.setMaxWidth(650);
        txtSearch.setPrefHeight(47);
        HBox.setHgrow(txtSearch, Priority.SOMETIMES);
        txtSearch.setFont(Font.font("System", FontWeight.NORMAL, 14));
        txtSearch.setPadding(new Insets(0, 16, 0, 16));
        txtSearch.setBackground(
                new Background(new BackgroundFill(Color.web("#F9FAFB"), new CornerRadii(10), Insets.EMPTY)));

        Border normalBorder = new Border(new BorderStroke(
                Color.web("#D1D5DB"), BorderStrokeStyle.SOLID, new CornerRadii(10), new BorderWidths(1)));
        Border focusBorder = new Border(new BorderStroke(
                Color.web("#0E65C8"), BorderStrokeStyle.SOLID, new CornerRadii(10), new BorderWidths(1.5)));
        txtSearch.setBorder(normalBorder);

        // Hiệu ứng đổi viền khi click vào ô tìm kiếm (thay cho :focused trong CSS)
        txtSearch.focusedProperty().addListener((obs, oldVal, isFocused) -> {
            txtSearch.setBorder(isFocused ? focusBorder : normalBorder);
        });

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        // Logo và chữ góc phải
        VBox brandBox = new VBox(2);
        brandBox.setAlignment(Pos.CENTER);
        brandBox.setMinWidth(Region.USE_PREF_SIZE);

        Label lblIcon = new Label("📖✨");
        lblIcon.setFont(Font.font("System", 26));

        Label lblBrand = new Label("Thư viện khách hàng");
        lblBrand.setFont(Font.font("System", FontWeight.BOLD, 13));
        lblBrand.setTextFill(Color.web("#0E65C8"));
        lblBrand.setMinWidth(Region.USE_PREF_SIZE);

        brandBox.getChildren().addAll(lblIcon, lblBrand);

        this.getChildren().addAll(txtSearch, spacer, brandBox);
    }

    public TextField getTxtSearch() {
        return txtSearch;
    }
}