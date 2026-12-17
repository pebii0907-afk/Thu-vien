package com.thuvien.view.pages.quanlysach;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;

public class ChiTietSachView extends Pane {

    private Button nutThuVienSach;
    private Button nutQuayLai;
    private Button nutSuaSach;

    private TextField oTenSach;
    private TextField oNgayXuatBan;
    private TextField oTacGia;
    private TextField oTrangThaiSach;

    private Runnable suKienVeThuVienSach;

    public ChiTietSachView() {
        // BƯỚC 1: Kích thước chuẩn 1000 x 760 vừa khít contentArea của MainView
        setPrefSize(1000, 760);
        setStyle("-fx-background-color: #FFFFFF;");

        // BƯỚC 2: Tiêu đề "Thư viện" và thanh điều hướng "Thư viện sách / Chi tiết sách"
        Label chuThuVien = new Label("Thư viện");
        chuThuVien.setLayoutX(35);
        chuThuVien.setLayoutY(22);
        chuThuVien.setStyle("-fx-font-size: 32px; -fx-font-weight: bold; -fx-font-style: italic; -fx-text-fill: #1B4ECE; -fx-underline: true;");
        getChildren().add(chuThuVien);

        nutThuVienSach = new Button("Thư viện sách /");
        nutThuVienSach.setLayoutX(27);
        nutThuVienSach.setLayoutY(70);
        nutThuVienSach.setStyle("-fx-background-color: transparent; -fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #9A9393; -fx-underline: true; -fx-cursor: hand;");
        nutThuVienSach.setOnAction(e -> {
            if (suKienVeThuVienSach != null) suKienVeThuVienSach.run();
        });
        getChildren().add(nutThuVienSach);

        Label chuChiTietSach = new Label("Chi tiết sách");
        chuChiTietSach.setLayoutX(195);
        chuChiTietSach.setLayoutY(76);
        chuChiTietSach.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #3765EF;");
        getChildren().add(chuChiTietSach);

        // Nút điều hướng góc phải (căn thẳng mép phải x = 965)
        nutQuayLai = new Button("← Quay lại");
        nutQuayLai.setLayoutX(695);
        nutQuayLai.setLayoutY(45);
        nutQuayLai.setPrefSize(125, 45);
        nutQuayLai.setStyle("-fx-background-color: #EAEAEA; -fx-font-size: 17px; -fx-font-weight: bold; -fx-cursor: hand;");
        getChildren().add(nutQuayLai);

        nutSuaSach = new Button("Sửa sách");
        nutSuaSach.setLayoutX(835);
        nutSuaSach.setLayoutY(45);
        nutSuaSach.setPrefSize(130, 45);
        nutSuaSach.setStyle("-fx-background-color: #3765EF; -fx-text-fill: #FFFFFF; -fx-font-size: 17px; -fx-font-weight: bold; -fx-cursor: hand;");
        getChildren().add(nutSuaSach);

        // BƯỚC 3: Khung nền xám nhạt ngoài (Rectangle 28: #F5F5F5)
        Pane khungNgoai = new Pane();
        khungNgoai.setLayoutX(35);
        khungNgoai.setLayoutY(125);
        khungNgoai.setPrefSize(930, 600);
        khungNgoai.setStyle("-fx-background-color: #F5F5F5; -fx-background-radius: 8;");
        getChildren().add(khungNgoai);

        Label tieuDeThongTin = new Label("Thông tin sách");
        tieuDeThongTin.setLayoutX(45);
        tieuDeThongTin.setLayoutY(22);
        tieuDeThongTin.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-font-style: italic; -fx-text-fill: #000000;");
        khungNgoai.getChildren().add(tieuDeThongTin);

        // BƯỚC 4: Khung xám đậm bên trong (Rectangle 31: #D9D9D9) chứa 4 trường thông tin
        Pane khungNoiDung = new Pane();
        khungNoiDung.setLayoutX(55);
        khungNoiDung.setLayoutY(80);
        khungNoiDung.setPrefSize(820, 440);
        khungNoiDung.setStyle("-fx-background-color: #D9D9D9; -fx-background-radius: 8;");
        khungNgoai.getChildren().add(khungNoiDung);

        // Căn thẳng mép trái 4 nhãn chữ tại x = 55 và các ô hiển thị dữ liệu tại x = 320
        taoNhan("Tên sách:", 55, 45, khungNoiDung);
        oTenSach = taoOHienThi("Tin học đại cương", 320, 45, 440, khungNoiDung);

        taoNhan("Ngày xuất bản:", 55, 125, khungNoiDung);
        oNgayXuatBan = taoOHienThi("15/08/2024", 320, 125, 440, khungNoiDung);

        taoNhan("Tác giả:", 55, 205, khungNoiDung);
        oTacGia = taoOHienThi("Nguyễn Văn A", 320, 205, 440, khungNoiDung);

        taoNhan("Trạng thái sách:", 55, 285, khungNoiDung);
        oTrangThaiSach = taoOHienThi("Còn 10 quyển trong kho", 320, 285, 440, khungNoiDung);
    }

    private void taoNhan(String chu, double x, double y, Pane cha) {
        Label lbl = new Label(chu);
        lbl.setLayoutX(x);
        lbl.setLayoutY(y);
        lbl.setPrefHeight(45);
        lbl.setStyle("-fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: #000000;");
        cha.getChildren().add(lbl);
    }

    private TextField taoOHienThi(String giaTri, double x, double y, double rong, Pane cha) {
        TextField tf = new TextField(giaTri);
        tf.setLayoutX(x);
        tf.setLayoutY(y);
        tf.setPrefSize(rong, 45);
        tf.setEditable(false);
        tf.setStyle("-fx-background-color: #F5F5F5; -fx-background-radius: 8; -fx-font-size: 20px; -fx-text-fill: #000000; -fx-padding: 0 15 0 15;");
        cha.getChildren().add(tf);
        return tf;
    }

    // Các hàm truyền dữ liệu và điều hướng để MainView.java gọi vào
    public void setThongTinSach(String tenSach, String ngayXuatBan, String tacGia, String soLuongCon) {
        oTenSach.setText(tenSach);
        oNgayXuatBan.setText(ngayXuatBan);
        oTacGia.setText(tacGia);
        oTrangThaiSach.setText("Còn " + soLuongCon + " quyển");
    }

    public void setOnNavigateThuVienSach(Runnable suKien) { this.suKienVeThuVienSach = suKien; }
    public Button getBtnQuayLai() { return nutQuayLai; }
    public Button getBtnSuaSach() { return nutSuaSach; }
}