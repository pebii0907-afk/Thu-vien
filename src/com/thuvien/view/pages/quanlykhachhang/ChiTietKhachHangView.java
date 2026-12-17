package com.thuvien.view.pages.quanlykhachhang;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;

public class ChiTietKhachHangView extends Pane {

    private Button nutTrangChu;
    private Button nutQuanLyKH;
    private Button nutQuayLai;
    private Button nutSuaKH;
    private Button nutThemThongTinKH;

    private TextField oHoTen;
    private TextField oNgaySinh;
    private TextField oCccd;
    private TextField oSdt;
    private TextField oEmail;

    private Runnable suKienVeTrangChu;
    private Runnable suKienVeQuanLyKH;

    public ChiTietKhachHangView() {
        // BƯỚC 1: Kích thước chuẩn 1000 x 760 vừa khít contentArea của MainView
        setPrefSize(1000, 760);
        setStyle("-fx-background-color: #FFFFFF;");

        // BƯỚC 2: Tiêu đề "Thư viện" và thanh điều hướng "Trang chủ / Quản lý khách hàng / Chi tiết khách hàng"
        Label chuThuVien = new Label("Thư viện");
        chuThuVien.setLayoutX(35);
        chuThuVien.setLayoutY(22);
        chuThuVien.setStyle("-fx-font-size: 32px; -fx-font-weight: bold; -fx-font-style: italic; -fx-text-fill: #1B4ECE; -fx-underline: true;");
        getChildren().add(chuThuVien);

        nutTrangChu = new Button("Trang chủ /");
        nutTrangChu.setLayoutX(27);
        nutTrangChu.setLayoutY(70);
        nutTrangChu.setStyle("-fx-background-color: transparent; -fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #9A9393; -fx-underline: true; -fx-cursor: hand;");
        nutTrangChu.setOnAction(e -> {
            if (suKienVeTrangChu != null) suKienVeTrangChu.run();
        });
        getChildren().add(nutTrangChu);

        nutQuanLyKH = new Button("Quản lý khách hàng /");
        nutQuanLyKH.setLayoutX(145);
        nutQuanLyKH.setLayoutY(70);
        nutQuanLyKH.setStyle("-fx-background-color: transparent; -fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #9A9393; -fx-cursor: hand;");
        nutQuanLyKH.setOnAction(e -> {
            if (suKienVeQuanLyKH != null) suKienVeQuanLyKH.run();
        });
        getChildren().add(nutQuanLyKH);

        Label chuChiTietKH = new Label("Chi tiết khách hàng");
        chuChiTietKH.setLayoutX(365);
        chuChiTietKH.setLayoutY(76);
        chuChiTietKH.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #3765EF;");
        getChildren().add(chuChiTietKH);

        // Nút điều hướng góc phải (căn thẳng mép phải x = 965)
        nutQuayLai = new Button("← Quay lại");
        nutQuayLai.setLayoutX(695);
        nutQuayLai.setLayoutY(45);
        nutQuayLai.setPrefSize(125, 45);
        nutQuayLai.setStyle("-fx-background-color: #EAEAEA; -fx-font-size: 17px; -fx-font-weight: bold; -fx-cursor: hand;");
        getChildren().add(nutQuayLai);

        nutSuaKH = new Button("Sửa KH");
        nutSuaKH.setLayoutX(835);
        nutSuaKH.setLayoutY(45);
        nutSuaKH.setPrefSize(130, 45);
        nutSuaKH.setStyle("-fx-background-color: #3765EF; -fx-text-fill: #FFFFFF; -fx-font-size: 17px; -fx-font-weight: bold; -fx-cursor: hand;");
        getChildren().add(nutSuaKH);

        // BƯỚC 3: Khung nền xám nhạt ngoài (Rectangle 28: #F5F5F5)
        Pane khungNgoai = new Pane();
        khungNgoai.setLayoutX(35);
        khungNgoai.setLayoutY(125);
        khungNgoai.setPrefSize(930, 610);
        khungNgoai.setStyle("-fx-background-color: #F5F5F5; -fx-background-radius: 8;");
        getChildren().add(khungNgoai);

        Label tieuDeThongTin = new Label("Thông tin khách hàng");
        tieuDeThongTin.setLayoutX(45);
        tieuDeThongTin.setLayoutY(18);
        tieuDeThongTin.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-font-style: italic; -fx-text-fill: #000000;");
        khungNgoai.getChildren().add(tieuDeThongTin);

        // BƯỚC 4: Khung xám đậm bên trong (Rectangle 31: #D9D9D9) chứa 5 trường thông tin
        Pane khungNoiDung = new Pane();
        khungNoiDung.setLayoutX(55);
        khungNoiDung.setLayoutY(68);
        khungNoiDung.setPrefSize(820, 445);
        khungNoiDung.setStyle("-fx-background-color: #D9D9D9; -fx-background-radius: 8;");
        khungNgoai.getChildren().add(khungNoiDung);

        // Căn thẳng 4 dòng trên và chia đôi hàng cuối (SĐT + Email) cho gọn gàng, không chồng chữ
        taoNhan("Họ tên:", 50, 35, khungNoiDung);
        oHoTen = taoOHienThi("Nguyễn Phương Thúy", 270, 35, 490, khungNoiDung);

        taoNhan("Ngày tháng sinh:", 50, 110, khungNoiDung);
        oNgaySinh = taoOHienThi("15/08/2006", 270, 110, 490, khungNoiDung);

        taoNhan("CCCD:", 50, 185, khungNoiDung);
        oCccd = taoOHienThi("001306001234", 270, 185, 490, khungNoiDung);

        taoNhan("SĐT:", 50, 260, khungNoiDung);
        oSdt = taoOHienThi("0912345678", 270, 260, 490, khungNoiDung);

        taoNhan("Email:", 50, 335, khungNoiDung);
        oEmail = taoOHienThi("phuongthuy@gmail.com", 270, 335, 490, khungNoiDung);

        // BƯỚC 5: Nút "+ Thêm thông tin KH" màu xanh #1B4ECE bo tròn 16px (Rectangle 33) ở giữa đáy khung
        nutThemThongTinKH = new Button("+ Thêm thông tin KH");
        nutThemThongTinKH.setLayoutX(327);
        nutThemThongTinKH.setLayoutY(535);
        nutThemThongTinKH.setPrefSize(276, 48);
        nutThemThongTinKH.setStyle("-fx-background-color: #1B4ECE; -fx-background-radius: 16; -fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #FFFFFF; -fx-cursor: hand;");
        khungNgoai.getChildren().add(nutThemThongTinKH);
    }

    private void taoNhan(String chu, double x, double y, Pane cha) {
        Label lbl = new Label(chu);
        lbl.setLayoutX(x);
        lbl.setLayoutY(y);
        lbl.setPrefHeight(45);
        lbl.setStyle("-fx-font-size: 21px; -fx-font-weight: bold; -fx-text-fill: #000000;");
        cha.getChildren().add(lbl);
    }

    private TextField taoOHienThi(String giaTri, double x, double y, double rong, Pane cha) {
        TextField tf = new TextField(giaTri);
        tf.setLayoutX(x);
        tf.setLayoutY(y);
        tf.setPrefSize(rong, 45);
        tf.setEditable(false);
        tf.setStyle("-fx-background-color: #F5F5F5; -fx-background-radius: 8; -fx-font-size: 19px; -fx-text-fill: #000000; -fx-padding: 0 15 0 15;");
        cha.getChildren().add(tf);
        return tf;
    }

    // Các hàm truyền dữ liệu và điều hướng để MainView.java gọi vào
    public void setThongTinKhachHang(String hoTen, String ngaySinh, String cccd, String sdt, String email) {
        oHoTen.setText(hoTen);
        oNgaySinh.setText(ngaySinh);
        oCccd.setText(cccd);
        oSdt.setText(sdt);
        oEmail.setText(email);
    }

    public void setOnNavigateTrangChu(Runnable suKien) { this.suKienVeTrangChu = suKien; }
    public void setOnNavigateQuanLyKH(Runnable suKien) { this.suKienVeQuanLyKH = suKien; }
    public Button getBtnQuayLai() { return nutQuayLai; }
    public Button getBtnSuaKH() { return nutSuaKH; }
    public Button getBtnThemThongTinKH() { return nutThemThongTinKH; }
}