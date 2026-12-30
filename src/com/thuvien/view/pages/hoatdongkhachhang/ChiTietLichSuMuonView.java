package com.thuvien.view.pages.hoatdongkhachhang;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;

public class ChiTietLichSuMuonView extends Pane {

    private String ticketCode = "PM001";
    private String bookTitle = "Kinh tế chính trị Mác - Lênin";
    private String borrowDate = "02/12/2026";
    private String dueDate = "16/12/2026";
    private String status = "Đang mượn";
    private Runnable onBack;

    public ChiTietLichSuMuonView() {
        khoiTaoGiaoDien();
    }

    public ChiTietLichSuMuonView(String ticketCode, String bookTitle, String borrowDate, String dueDate, String status) {
        if (ticketCode != null && !ticketCode.isBlank()) this.ticketCode = ticketCode;
        if (bookTitle != null && !bookTitle.isBlank()) this.bookTitle = bookTitle;
        if (borrowDate != null && !borrowDate.isBlank()) this.borrowDate = borrowDate;
        if (dueDate != null && !dueDate.isBlank()) this.dueDate = dueDate;
        if (status != null && !status.isBlank()) this.status = status;
        khoiTaoGiaoDien();
    }

    private void khoiTaoGiaoDien() {
        setPrefSize(1000, 760);
        setStyle("-fx-background-color: #FFFFFF;");

        Label chuThuVien = new Label("Thư viện");
        chuThuVien.setLayoutX(35);
        chuThuVien.setLayoutY(22);
        chuThuVien.setStyle("-fx-font-size: 32px; -fx-font-weight: bold; -fx-font-style: italic; -fx-text-fill: #1B4ECE; -fx-underline: true;");
        getChildren().add(chuThuVien);

        Button nutLichSu = new Button("Trang chủ / Lịch sử mượn /");
        nutLichSu.setLayoutX(27);
        nutLichSu.setLayoutY(70);
        nutLichSu.setStyle("-fx-background-color: transparent; -fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #9A9393; -fx-underline: true; -fx-cursor: hand;");
        nutLichSu.setOnAction(e -> {
            if (onBack != null) onBack.run();
        });
        getChildren().add(nutLichSu);

        Label chuChiTiet = new Label("Chi tiết mượn");
        chuChiTiet.setLayoutX(295);
        chuChiTiet.setLayoutY(76);
        chuChiTiet.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #1B4ECE;");
        getChildren().add(chuChiTiet);

        Button btnBack = new Button("← Quay lại");
        btnBack.setLayoutX(755);
        btnBack.setLayoutY(45);
        btnBack.setPrefSize(210, 56);
        btnBack.setStyle("-fx-background-color: #EAEAEA; -fx-border-color: #0E65C8; -fx-border-radius: 8; -fx-background-radius: 8; -fx-font-size: 21px; -fx-font-weight: bold; -fx-text-fill: #000000; -fx-cursor: hand;");
        btnBack.setOnAction(e -> {
            if (onBack != null) onBack.run();
        });
        getChildren().add(btnBack);

        Pane khungNenXam = new Pane();
        khungNenXam.setLayoutX(20);
        khungNenXam.setLayoutY(120);
        khungNenXam.setPrefSize(960, 620);
        khungNenXam.setStyle("-fx-background-color: #F5F5F5; -fx-background-radius: 8;");
        getChildren().add(khungNenXam);

        Label chuThongTin = new Label("Chi tiết phiếu mượn");
        chuThongTin.setLayoutX(25);
        chuThongTin.setLayoutY(15);
        chuThongTin.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: #000000;");
        khungNenXam.getChildren().add(chuThongTin);

        Separator duongKeLon = new Separator();
        duongKeLon.setLayoutX(20);
        duongKeLon.setLayoutY(74);
        duongKeLon.setPrefWidth(920);
        khungNenXam.getChildren().add(duongKeLon);

        taoNhan("Mã phiếu mượn:", 60, 115, khungNenXam);
        taoOHienThi(ticketCode, 270, 115, 610, "#000000", khungNenXam);

        taoNhan("Tên sách:", 60, 190, khungNenXam);
        taoOHienThi(bookTitle, 270, 190, 610, "#000000", khungNenXam);

        taoNhan("Ngày mượn:", 60, 265, khungNenXam);
        taoOHienThi(borrowDate, 270, 265, 610, "#000000", khungNenXam);

        taoNhan("Hạn trả:", 60, 340, khungNenXam);
        taoOHienThi(dueDate, 270, 340, 610, "#000000", khungNenXam);

        taoNhan("Trạng thái:", 60, 415, khungNenXam);
        String mauTrangThai = "#2E7D32";
        if ("Quá hạn".equalsIgnoreCase(status) || "Trễ hạn".equalsIgnoreCase(status)) {
            mauTrangThai = "#C62828";
        } else if ("Đang mượn".equalsIgnoreCase(status)) {
            mauTrangThai = "#0E65C8";
        }
        taoOHienThi(status, 270, 415, 610, mauTrangThai, khungNenXam);
    }

    public void setOnBack(Runnable onBack) {
        this.onBack = onBack;
    }

    public Pane createContent() {
        return this;
    }

    private void taoNhan(String chu, double x, double y, Pane cha) {
        Label lbl = new Label(chu);
        lbl.setLayoutX(x);
        lbl.setLayoutY(y);
        lbl.setPrefHeight(45);
        lbl.setStyle("-fx-font-size: 21px; -fx-font-weight: bold; -fx-text-fill: #000000;");
        cha.getChildren().add(lbl);
    }

    private void taoOHienThi(String giaTri, double x, double y, double rong, String mauChu, Pane cha) {
        TextField tf = new TextField(giaTri);
        tf.setLayoutX(x);
        tf.setLayoutY(y);
        tf.setPrefSize(rong, 45);
        tf.setEditable(false);
        tf.setStyle("-fx-background-color: #D9D9D9; -fx-background-radius: 8; -fx-font-size: 19px; -fx-text-fill: " + mauChu + "; -fx-padding: 0 15 0 15;");
        cha.getChildren().add(tf);
    }
}
