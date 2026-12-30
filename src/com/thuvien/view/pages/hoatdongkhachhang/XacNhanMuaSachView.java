package com.thuvien.view.pages.hoatdongkhachhang;

import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

public class XacNhanMuaSachView extends Pane {

    private String bookTitle = "Tin học đại cương";
    private String authorName = "Nguyễn Văn A";
    private int soldCount = 10;
    private long unitPrice = 100_000L;
    private int quantity = 1;

    private Label lblQuantityValue;
    private TextField txtSubtotalValue;

    public XacNhanMuaSachView() {
        setPrefSize(1000, 760);
        setStyle("-fx-background-color: #FFFFFF;");

        Label chuThuVien = new Label("Thư viện");
        chuThuVien.setLayoutX(35);
        chuThuVien.setLayoutY(22);
        chuThuVien.setStyle("-fx-font-size: 32px; -fx-font-weight: bold; -fx-font-style: italic; -fx-text-fill: #1B4ECE; -fx-underline: true;");
        getChildren().add(chuThuVien);

        Button nutMuaSach = new Button("Trang chủ / Mua sách /");
        nutMuaSach.setLayoutX(27);
        nutMuaSach.setLayoutY(70);
        nutMuaSach.setStyle("-fx-background-color: transparent; -fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #9A9393; -fx-underline: true; -fx-cursor: hand;");
        getChildren().add(nutMuaSach);

        Label chuXacNhan = new Label("Xác nhận mua sách");
        chuXacNhan.setLayoutX(265);
        chuXacNhan.setLayoutY(76);
        chuXacNhan.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #1B4ECE;");
        getChildren().add(chuXacNhan);

        Button btnTopBuy = new Button("Mua sách");
        btnTopBuy.setLayoutX(755);
        btnTopBuy.setLayoutY(45);
        btnTopBuy.setPrefSize(210, 56);
        btnTopBuy.setStyle("-fx-background-color: #EAEAEA; -fx-border-color: #0E65C8; -fx-border-radius: 8; -fx-background-radius: 8; -fx-font-size: 21px; -fx-font-weight: bold; -fx-text-fill: #000000; -fx-cursor: hand;");
        btnTopBuy.setOnAction(e -> showInfo("Mua sách", "Đang ở trang mua sách."));
        getChildren().add(btnTopBuy);

        Pane khungNenXam = new Pane();
        khungNenXam.setLayoutX(20);
        khungNenXam.setLayoutY(120);
        khungNenXam.setPrefSize(960, 620);
        khungNenXam.setStyle("-fx-background-color: #F5F5F5; -fx-background-radius: 8;");
        getChildren().add(khungNenXam);

        Label chuThongTin = new Label("Thông tin mua sách");
        chuThongTin.setLayoutX(25);
        chuThongTin.setLayoutY(15);
        chuThongTin.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: #000000;");
        khungNenXam.getChildren().add(chuThongTin);

        Separator duongKeLon = new Separator();
        duongKeLon.setLayoutX(20);
        duongKeLon.setLayoutY(74);
        duongKeLon.setPrefWidth(920);
        khungNenXam.getChildren().add(duongKeLon);

        taoNhan("Tên sách:", 60, 110, khungNenXam);
        taoOHienThi(bookTitle, 250, 110, 630, "#000000", khungNenXam);

        taoNhan("Tác giả:", 60, 180, khungNenXam);
        taoOHienThi(authorName, 250, 180, 630, "#000000", khungNenXam);

        taoNhan("Đã bán:", 60, 250, khungNenXam);
        taoOHienThi(String.valueOf(soldCount), 250, 250, 630, "#000000", khungNenXam);

        taoNhan("Đơn giá:", 60, 320, khungNenXam);
        taoOHienThi(formatCurrency(unitPrice), 250, 320, 630, "#C62828", khungNenXam);

        taoNhan("Số lượng:", 60, 390, khungNenXam);

        Button btnMinus = new Button("-");
        btnMinus.setLayoutX(250);
        btnMinus.setLayoutY(390);
        btnMinus.setPrefSize(45, 45);
        btnMinus.setStyle("-fx-background-color: #EAEAEA; -fx-background-radius: 8; -fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #000000; -fx-cursor: hand;");

        lblQuantityValue = new Label(String.valueOf(quantity));
        lblQuantityValue.setLayoutX(305);
        lblQuantityValue.setLayoutY(390);
        lblQuantityValue.setPrefSize(60, 45);
        lblQuantityValue.setAlignment(Pos.CENTER);
        lblQuantityValue.setStyle("-fx-background-color: #D9D9D9; -fx-background-radius: 8; -fx-font-size: 19px; -fx-font-weight: bold; -fx-text-fill: #000000;");

        Button btnPlus = new Button("+");
        btnPlus.setLayoutX(375);
        btnPlus.setLayoutY(390);
        btnPlus.setPrefSize(45, 45);
        btnPlus.setStyle("-fx-background-color: #EAEAEA; -fx-background-radius: 8; -fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #000000; -fx-cursor: hand;");

        btnMinus.setOnAction(e -> {
            if (quantity > 1) {
                quantity--;
                updateQuantityAndSubtotal();
            }
        });
        btnPlus.setOnAction(e -> {
            quantity++;
            updateQuantityAndSubtotal();
        });
        khungNenXam.getChildren().addAll(btnMinus, lblQuantityValue, btnPlus);

        taoNhan("Tạm tính:", 60, 460, khungNenXam);
        txtSubtotalValue = taoOHienThi(formatCurrency(unitPrice * quantity), 250, 460, 380, "#C62828", khungNenXam);

        Button btnBuyNow = new Button("Mua ngay");
        btnBuyNow.setLayoutX(660);
        btnBuyNow.setLayoutY(460);
        btnBuyNow.setPrefSize(220, 48);
        btnBuyNow.setStyle("-fx-background-color: #FFEBEE; -fx-text-fill: #C62828; -fx-background-radius: 8; -fx-font-size: 20px; -fx-font-weight: bold; -fx-cursor: hand;");
        btnBuyNow.setOnAction(e -> showInfo(
                "Mua ngay",
                "Xác nhận mua " + quantity + " quyển \"" + bookTitle + "\" - Tổng tiền: " + formatCurrency(unitPrice * quantity) + "."
        ));
        khungNenXam.getChildren().add(btnBuyNow);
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

    private TextField taoOHienThi(String giaTri, double x, double y, double rong, String mauChu, Pane cha) {
        TextField tf = new TextField(giaTri);
        tf.setLayoutX(x);
        tf.setLayoutY(y);
        tf.setPrefSize(rong, 45);
        tf.setEditable(false);
        tf.setStyle("-fx-background-color: #D9D9D9; -fx-background-radius: 8; -fx-font-size: 19px; -fx-text-fill: " + mauChu + "; -fx-padding: 0 15 0 15;");
        cha.getChildren().add(tf);
        return tf;
    }

    private void updateQuantityAndSubtotal() {
        lblQuantityValue.setText(String.valueOf(quantity));
        txtSubtotalValue.setText(formatCurrency(unitPrice * quantity));
    }

    private String formatCurrency(long amount) {
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.GERMANY);
        DecimalFormat formatter = new DecimalFormat("#,###", symbols);
        return formatter.format(amount) + " đ";
    }

    private void showInfo(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
