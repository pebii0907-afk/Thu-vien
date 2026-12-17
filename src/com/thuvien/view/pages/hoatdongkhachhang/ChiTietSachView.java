package com.thuvien.view.pages.hoatdongkhachhang;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class ChiTietSachView {

    private final String bookCode;
    private final String bookName;
    private final String borrowDate;
    private final String dueDate;
    private final String status;
    private Runnable onBack;

    public ChiTietSachView(String bookCode, String bookName, String borrowDate, String dueDate, String status) {
        this.bookCode = bookCode;
        this.bookName = bookName;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
        this.status = status;
    }

    public void setOnBack(Runnable onBack) {
        this.onBack = onBack;
    }

    public Pane createContent() {
        Pane root = new Pane();
        root.setPrefSize(1040, 730);
        root.setMinSize(900, 650);

        VBox card = new VBox(14);
        card.setLayoutX(24);
        card.setLayoutY(20);
        card.setPrefSize(980, 660);
        card.setPadding(new Insets(28));
        card.setAlignment(Pos.TOP_LEFT);
        card.setStyle(
                "-fx-background-color: #F5F5F5;" +
                "-fx-background-radius: 8;" +
                "-fx-border-color: #D9D9D9;" +
                "-fx-border-radius: 8;"
        );

        Label lblHeading = new Label("Chi tiết sách");
        lblHeading.setFont(Font.font("Inter", FontWeight.BOLD, 28));
        lblHeading.setTextFill(Color.web("#1B4ECE"));

        Label lblName = createInfoLabel("Tên sách: " + bookName);
        lblName.setFont(Font.font("Inter", FontWeight.BOLD, 22));
        lblName.setTextFill(Color.web("#111827"));

        Label lblCode = createInfoLabel("Mã sách: " + bookCode);
        Label lblBorrow = createInfoLabel("Ngày mượn: " + borrowDate);
        Label lblDue = createInfoLabel("Hạn trả: " + dueDate);

        Label lblStatus = createInfoLabel("Trạng thái: " + status);
        if ("Trễ hạn".equalsIgnoreCase(status)) {
            lblStatus.setTextFill(Color.web("#DC2626"));
        } else if ("Đã trả".equalsIgnoreCase(status)) {
            lblStatus.setTextFill(Color.web("#15803D"));
        } else {
            lblStatus.setTextFill(Color.web("#0E65C8"));
        }

        Button btnBack = new Button("← Quay lại trang chủ");
        btnBack.setPrefHeight(44);
        btnBack.setPadding(new Insets(0, 20, 0, 20));
        btnBack.setFont(Font.font("Inter", FontWeight.BOLD, 16));
        btnBack.setTextFill(Color.WHITE);
        btnBack.setStyle(
                "-fx-background-color: #0E65C8;" +
                "-fx-background-radius: 8;" +
                "-fx-cursor: hand;"
        );
        btnBack.setOnAction(e -> {
            if (onBack != null) {
                onBack.run();
            }
        });

        card.getChildren().addAll(
                lblHeading,
                lblName,
                lblCode,
                lblBorrow,
                lblDue,
                lblStatus,
                btnBack
        );

        root.getChildren().add(card);
        return root;
    }

    private Label createInfoLabel(String text) {
        Label label = new Label(text);
        label.setFont(Font.font("Inter", FontWeight.MEDIUM, 18));
        label.setTextFill(Color.web("#1F2937"));
        label.setWrapText(true);
        return label;
    }
}