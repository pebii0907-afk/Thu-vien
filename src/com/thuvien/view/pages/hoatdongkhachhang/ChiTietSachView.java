package com.thuvien.view.pages.hoatdongkhachhang;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;

public class ChiTietSachView extends Pane {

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

        setPrefSize(1000, 760);
        setStyle("-fx-background-color: #FFFFFF;");

        Label chuThuVien = new Label("Thư viện");
        chuThuVien.setLayoutX(35);
        chuThuVien.setLayoutY(22);
        chuThuVien.setStyle("-fx-font-size: 32px; -fx-font-weight: bold; -fx-font-style: italic; -fx-text-fill: #1B4ECE; -fx-underline: true;");
        getChildren().add(chuThuVien);

        Button nutTrangChu = new Button("Trang chủ /");
        nutTrangChu.setLayoutX(27);
        nutTrangChu.setLayoutY(70);
        nutTrangChu.setStyle("-fx-background-color: transparent; -fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #9A9393; -fx-underline: true; -fx-cursor: hand;");
        nutTrangChu.setOnAction(e -> {
            if (onBack != null) onBack.run();
        });
        getChildren().add(nutTrangChu);

        Label chuChiTiet = new Label("Chi tiết sách");
        chuChiTiet.setLayoutX(155);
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

        Label chuThongTin = new Label("Thông tin sách");
        chuThongTin.setLayoutX(25);
        chuThongTin.setLayoutY(15);
        chuThongTin.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: #000000;");
        khungNenXam.getChildren().add(chuThongTin);

        Separator duongKeLon = new Separator();
        duongKeLon.setLayoutX(20);
        duongKeLon.setLayoutY(74);
        duongKeLon.setPrefWidth(920);
        khungNenXam.getChildren().add(duongKeLon);

        taoNhan("Mã sách:", 60, 115, khungNenXam);
        taoOHienThi(this.bookCode, 260, 115, 620, "#000000", khungNenXam);

        taoNhan("Tên sách:", 60, 190, khungNenXam);
        taoOHienThi(this.bookName, 260, 190, 620, "#000000", khungNenXam);

        taoNhan("Ngày mượn:", 60, 265, khungNenXam);
        taoOHienThi(this.borrowDate, 260, 265, 620, "#000000", khungNenXam);

        taoNhan("Hạn trả:", 60, 340, khungNenXam);
        taoOHienThi(this.dueDate, 260, 340, 620, "#000000", khungNenXam);

        taoNhan("Trạng thái:", 60, 415, khungNenXam);
        String mauTrangThai = "#0E65C8";
        if ("Trễ hạn".equalsIgnoreCase(this.status)) {
            mauTrangThai = "#C62828";
        } else if ("Đã trả".equalsIgnoreCase(this.status)) {
            mauTrangThai = "#2E7D32";
        }
        taoOHienThi(this.status, 260, 415, 620, mauTrangThai, khungNenXam);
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
