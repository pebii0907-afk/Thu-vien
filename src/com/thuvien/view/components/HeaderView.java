package com.thuvien.view.components;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

public class HeaderView extends HBox {

    private TextField txtSearch;

    public HeaderView() {
        this.getStyleClass().add("header");
        this.setPrefHeight(84);
        this.setMinHeight(84);
        this.setMaxHeight(84);
        this.setAlignment(Pos.CENTER_LEFT);
        this.setPadding(new Insets(0, 32, 0, 32));

        // Ô tìm kiếm
        txtSearch = new TextField();
        txtSearch.setPromptText("Tìm kiếm trong quản lý khách hàng");
        txtSearch.getStyleClass().add("search-field");
        txtSearch.setPrefWidth(650);
        txtSearch.setPrefHeight(47);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        // Logo và chữ góc phải
        VBox brandBox = new VBox(2);
        brandBox.setAlignment(Pos.CENTER);

        Label lblIcon = new Label("📖✨");
        lblIcon.setStyle("-fx-font-size: 26px;");

        Label lblBrand = new Label("Quản lý thư viện");
        lblBrand.getStyleClass().add("header-brand-text");

        brandBox.getChildren().addAll(lblIcon, lblBrand);

        this.getChildren().addAll(txtSearch, spacer, brandBox);
    }

    public TextField getTxtSearch() {
        return txtSearch;
    }
}