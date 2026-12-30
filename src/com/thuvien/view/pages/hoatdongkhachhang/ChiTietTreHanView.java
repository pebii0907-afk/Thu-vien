package com.thuvien.view.pages.hoatdongkhachhang;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;

public class ChiTietTreHanView extends Pane {

    private String ticketCode = "PM001";
    private String borrowDate = "01/12/2026";
    private String dueDate = "10/12/2026";
    private String overdueDaysText = "Trễ hạn 6 ngày";
    private String restrictionNotice = "Không được gia hạn trực tuyến và hạn chế mượn thêm sách mới.";
    private String penaltyInfo = "Phí phạt dự kiến: 60.000đ (10.000đ/ngày)";
    private Runnable onBack;

    public ChiTietTreHanView() {
        khoiTaoGiaoDien();
    }

    public ChiTietTreHanView(
            String ticketCode,
            String borrowDate,
            String dueDate,
            String overdueDaysText,
            String restrictionNotice,
            String penaltyInfo
    ) {
        if (ticketCode != null && !ticketCode.isBlank()) this.ticketCode = ticketCode;
        if (borrowDate != null && !borrowDate.isBlank()) this.borrowDate = borrowDate;
        if (dueDate != null && !dueDate.isBlank()) this.dueDate = dueDate;
        if (overdueDaysText != null && !overdueDaysText.isBlank()) this.overdueDaysText = overdueDaysText;
        if (restrictionNotice != null && !restrictionNotice.isBlank()) this.restrictionNotice = restrictionNotice;
        if (penaltyInfo != null && !penaltyInfo.isBlank()) this.penaltyInfo = penaltyInfo;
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

        Button nutTreHan = new Button("Trang chủ / Trễ hạn /");
        nutTreHan.setLayoutX(27);
        nutTreHan.setLayoutY(70);
        nutTreHan.setStyle("-fx-background-color: transparent; -fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #9A9393; -fx-underline: true; -fx-cursor: hand;");
        nutTreHan.setOnAction(e -> {
            if (onBack != null) onBack.run();
        });
        getChildren().add(nutTreHan);

        Label chuChiTiet = new Label("Chi tiết trễ hạn");
        chuChiTiet.setLayoutX(255);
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

        Label chuThongTin = new Label("Chi tiết trễ hạn");
        chuThongTin.setLayoutX(25);
        chuThongTin.setLayoutY(15);
        chuThongTin.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: #000000;");
        khungNenXam.getChildren().add(chuThongTin);

        Separator duongKeLon = new Separator();
        duongKeLon.setLayoutX(20);
        duongKeLon.setLayoutY(74);
        duongKeLon.setPrefWidth(920);
        khungNenXam.getChildren().add(duongKeLon);

        taoNhan("Mã phiếu mượn:", 60, 110, khungNenXam);
        taoOHienThi(ticketCode, 270, 110, 610, "#000000", khungNenXam);

        taoNhan("Ngày mượn:", 60, 180, khungNenXam);
        taoOHienThi(borrowDate, 270, 180, 610, "#000000", khungNenXam);

        taoNhan("Hạn trả:", 60, 250, khungNenXam);
        taoOHienThi(dueDate, 270, 250, 610, "#C62828", khungNenXam);

        taoNhan("Mức độ:", 60, 320, khungNenXam);
        taoOHienThi(overdueDaysText, 270, 320, 610, "#C62828", khungNenXam);

        taoNhan("Hạn chế:", 60, 390, khungNenXam);
        taoOHienThi(restrictionNotice, 270, 390, 610, "#000000", khungNenXam);

        taoNhan("Xử lý / Phạt:", 60, 460, khungNenXam);
        taoOHienThi(penaltyInfo, 270, 460, 610, "#000000", khungNenXam);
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
