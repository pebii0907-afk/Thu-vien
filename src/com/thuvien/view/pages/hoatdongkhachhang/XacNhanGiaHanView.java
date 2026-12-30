package com.thuvien.view.pages.hoatdongkhachhang;

import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class XacNhanGiaHanView extends Pane {

    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static class SingleBookRenewal {
        private final String ticketCode;
        private final String bookTitle;
        private final String authorName;
        private final String oldDueDate;
        private String newDueDate;

        public SingleBookRenewal(String ticketCode, String bookTitle, String authorName, String oldDueDate, String newDueDate) {
            this.ticketCode = ticketCode;
            this.bookTitle = bookTitle;
            this.authorName = authorName;
            this.oldDueDate = oldDueDate;
            this.newDueDate = newDueDate;
        }

        public String getTicketCode() { return ticketCode; }
        public String getBookTitle() { return bookTitle; }
        public String getAuthorName() { return authorName; }
        public String getOldDueDate() { return oldDueDate; }
        public String getNewDueDate() { return newDueDate; }
        public void setNewDueDate(String newDueDate) { this.newDueDate = newDueDate; }

        @Override
        public String toString() {
            return ticketCode + " - " + bookTitle;
        }
    }

    private SingleBookRenewal bookItem = new SingleBookRenewal(
            "PM001",
            "Kinh tế chính trị Mác - Lênin",
            "Bộ Giáo dục và Đào tạo",
            "16/12/2026",
            LocalDate.now().plusDays(14).format(DATE_FORMAT)
    );

    private Runnable onCancelToGiaHan;

    public XacNhanGiaHanView() {
        khoiTaoGiaoDien();
    }

    public XacNhanGiaHanView(SingleBookRenewal bookItem) {
        if (bookItem != null) {
            this.bookItem = bookItem;
        }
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

        Button nutGiaHan = new Button("Trang chủ / Lịch sử mượn / Gia hạn /");
        nutGiaHan.setLayoutX(27);
        nutGiaHan.setLayoutY(70);
        nutGiaHan.setStyle("-fx-background-color: transparent; -fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #9A9393; -fx-underline: true; -fx-cursor: hand;");
        nutGiaHan.setOnAction(e -> navigateBack());
        getChildren().add(nutGiaHan);

        Label chuXacNhan = new Label("Xác nhận gia hạn");
        chuXacNhan.setLayoutX(380);
        chuXacNhan.setLayoutY(76);
        chuXacNhan.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #1B4ECE;");
        getChildren().add(chuXacNhan);

        Button btnQuayLai = new Button("← Quay lại");
        btnQuayLai.setLayoutX(755);
        btnQuayLai.setLayoutY(45);
        btnQuayLai.setPrefSize(210, 56);
        btnQuayLai.setStyle("-fx-background-color: #EAEAEA; -fx-border-color: #0E65C8; -fx-border-radius: 8; -fx-background-radius: 8; -fx-font-size: 21px; -fx-font-weight: bold; -fx-text-fill: #000000; -fx-cursor: hand;");
        btnQuayLai.setOnAction(e -> navigateBack());
        getChildren().add(btnQuayLai);

        Pane khungNenXam = new Pane();
        khungNenXam.setLayoutX(20);
        khungNenXam.setLayoutY(120);
        khungNenXam.setPrefSize(960, 620);
        khungNenXam.setStyle("-fx-background-color: #F5F5F5; -fx-background-radius: 8;");
        getChildren().add(khungNenXam);

        Label chuThongTin = new Label("Xác nhận gia hạn");
        chuThongTin.setLayoutX(25);
        chuThongTin.setLayoutY(15);
        chuThongTin.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: #000000;");
        khungNenXam.getChildren().add(chuThongTin);

        Separator duongKeLon = new Separator();
        duongKeLon.setLayoutX(20);
        duongKeLon.setLayoutY(74);
        duongKeLon.setPrefWidth(920);
        khungNenXam.getChildren().add(duongKeLon);

        taoNhan("Mã phiếu:", 60, 115, khungNenXam);
        taoOHienThi(bookItem.getTicketCode(), 250, 115, 630, "#000000", khungNenXam);

        taoNhan("Tên sách:", 60, 190, khungNenXam);
        taoOHienThi(bookItem.getBookTitle(), 250, 190, 630, "#000000", khungNenXam);

        taoNhan("Hạn cũ:", 60, 265, khungNenXam);
        taoOHienThi(bookItem.getOldDueDate(), 250, 265, 630, "#000000", khungNenXam);

        taoNhan("Hạn mới:", 60, 340, khungNenXam);
        taoOHienThi(bookItem.getNewDueDate(), 250, 340, 630, "#2E7D32", khungNenXam);

        Button cancelButton = new Button("Hủy");
        cancelButton.setLayoutX(250);
        cancelButton.setLayoutY(435);
        cancelButton.setPrefSize(140, 48);
        cancelButton.setStyle("-fx-background-color: #FFEBEE; -fx-text-fill: #C62828; -fx-background-radius: 8; -fx-font-size: 19px; -fx-font-weight: bold; -fx-cursor: hand;");
        cancelButton.setOnAction(e -> navigateBack());
        khungNenXam.getChildren().add(cancelButton);

        Button confirmButton = new Button("Xác nhận");
        confirmButton.setLayoutX(410);
        confirmButton.setLayoutY(435);
        confirmButton.setPrefSize(180, 48);
        confirmButton.setStyle("-fx-background-color: #E3F2FD; -fx-text-fill: #0E65C8; -fx-background-radius: 8; -fx-font-size: 19px; -fx-font-weight: bold; -fx-cursor: hand;");
        confirmButton.setOnAction(e -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Thành công");
            alert.setHeaderText(null);
            alert.setContentText("Gia hạn thành công sách \"" + bookItem.getBookTitle() + "\" đến " + bookItem.getNewDueDate());
            alert.showAndWait();
        });
        khungNenXam.getChildren().add(confirmButton);
    }

    public void setOnCancelToGiaHan(Runnable onCancelToGiaHan) {
        this.onCancelToGiaHan = onCancelToGiaHan;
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

    private void navigateBack() {
        if (onCancelToGiaHan != null) {
            onCancelToGiaHan.run();
        } else if (getScene() != null && getScene().getRoot() instanceof Pane rootPane) {
            GiaHanView giaHanView = new GiaHanView();
            if (rootPane.getChildren().size() == 1 && rootPane.getChildren().get(0) == this) {
                rootPane.getChildren().setAll(giaHanView.createContent());
                return;
            }
            getChildren().setAll(giaHanView.createContent());
        }
    }
}
