package com.thuvien.view.pages.quanlymuon;

import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class ThemSuaPhieuMuonView extends Pane {

    private Label tieuDeChinh;
    private TextField oMaKH;
    private TextField oHoTen;
    private TextField oSdt;

    private ComboBox<String> hopChonSach;
    private TextField oTimKiemSach;
    private TextField oSoLuongMuon;
    private TextField oSoLuongCon;

    private TextField oNgayMuon;
    private TextField oNgayHenTra;

    private Button nutQuayLai;
    private Button nutHuy;
    private Button nutTaoPhieu;

    private String[] danhSachMaSach = {"S01", "S02", "S03", "S04", "S05", "S06", "S07"};
    private String[] danhSachTenSach = {
        "Tin học đại cương", "Lập trình C++", "Giải tích 1",
        "Giải tích 2", "Triết học", "Vật lý 1", "Vật lý 2"
    };
    private int[] danhSachSoLuongCon = {10, 20, 10, 15, 10, 30, 15};

    public ThemSuaPhieuMuonView() {
        // BƯỚC 1: Cài đặt kích thước khung nền (Frame 15: 1120 x 817)
        setPrefSize(1120, 817);
        setStyle("-fx-background-color: #FFFFFF;");

        // BƯỚC 2: Tiêu đề và nút trên cùng
        Label chuThuVien = new Label("Thư viện");
        chuThuVien.setLayoutX(48);
        chuThuVien.setLayoutY(18);
        chuThuVien.setStyle("-fx-font-size: 32px; -fx-font-weight: bold; -fx-font-style: italic; -fx-text-fill: #1B4ECE; -fx-underline: true;");
        getChildren().add(chuThuVien);

        Label chuThemMuon = new Label("Thêm mượn sách");
        chuThemMuon.setLayoutX(48);
        chuThemMuon.setLayoutY(72);
        chuThemMuon.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #0E65C8;");
        getChildren().add(chuThemMuon);

        nutQuayLai = new Button("← Quay lại");
        nutQuayLai.setLayoutX(675);
        nutQuayLai.setLayoutY(32);
        nutQuayLai.setPrefSize(130, 62);
        nutQuayLai.setStyle("-fx-background-color: #F5F5F5; -fx-border-color: #CCCCCC; -fx-border-radius: 8; -fx-background-radius: 8; -fx-font-size: 18px; -fx-font-weight: bold; -fx-cursor: hand;");
        getChildren().add(nutQuayLai);

        Button nutMuonSach = new Button("+ Mượn sách");
        nutMuonSach.setLayoutX(825);
        nutMuonSach.setLayoutY(32);
        nutMuonSach.setPrefSize(235, 62);
        nutMuonSach.setStyle("-fx-background-color: #EAEAEA; -fx-border-color: #0E65C8; -fx-border-radius: 8; -fx-background-radius: 8; -fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: #000000;");
        getChildren().add(nutMuonSach);

        tieuDeChinh = new Label("Tạo phiếu mượn sách");
        tieuDeChinh.setLayoutX(48);
        tieuDeChinh.setLayoutY(138);
        tieuDeChinh.setStyle("-fx-font-size: 30px; -fx-font-weight: bold; -fx-text-fill: #000000;");
        getChildren().add(tieuDeChinh);

        // BƯỚC 3: A. Thông tin khách hàng
        Label tieuDeA = new Label("A. Thông tin khách hàng");
        tieuDeA.setLayoutX(85);
        tieuDeA.setLayoutY(200);
        tieuDeA.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #000000;");
        getChildren().add(tieuDeA);

        taoNhan("Mã khách hàng", 85, 260, true);
        oMaKH = taoONhap("KH01", 265, 260, 230, 48);

        taoNhan("Họ tên", 85, 328, false);
        oHoTen = taoONhap("Nguyễn Văn A", 265, 328, 230, 48);

        taoNhan("Sđt", 85, 396, false);
        oSdt = taoONhap("0912345678", 265, 396, 230, 48);

        // BƯỚC 4: C. Thời gian mượn
        Label tieuDeC = new Label("C. Thời gian mượn");
        tieuDeC.setLayoutX(680);
        tieuDeC.setLayoutY(200);
        tieuDeC.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #000000;");
        getChildren().add(tieuDeC);

        taoNhan("Ngày mượn:", 680, 260, true);
        oNgayMuon = taoONhap("DD/MM/YYYY", 855, 260, 180, 44);
        oNgayMuon.setAlignment(Pos.CENTER);

        taoNhan("Ngày hẹn trả:", 680, 328, true);
        oNgayHenTra = taoONhap("DD/MM/YYYY", 855, 328, 180, 44);
        oNgayHenTra.setAlignment(Pos.CENTER);

        // BƯỚC 5: B. Thông tin sách mượn
        Label tieuDeB = new Label("B. Thông tin sách mượn");
        tieuDeB.setLayoutX(85);
        tieuDeB.setLayoutY(485);
        tieuDeB.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #000000;");
        getChildren().add(tieuDeB);

        taoNhan("Chọn sách", 85, 535, true);

        hopChonSach = new ComboBox<>();
        hopChonSach.getItems().addAll(danhSachMaSach);
        hopChonSach.setValue("S01");
        hopChonSach.setLayoutX(265);
        hopChonSach.setLayoutY(535);
        hopChonSach.setPrefSize(160, 45);
        hopChonSach.setStyle("-fx-background-color: #D9D9D9; -fx-font-size: 18px; -fx-font-weight: bold;");
        getChildren().add(hopChonSach);

        oTimKiemSach = new TextField();
        oTimKiemSach.setPromptText("Tìm kiếm mã sách hoặc tên sách");
        oTimKiemSach.setLayoutX(445);
        oTimKiemSach.setLayoutY(535);
        oTimKiemSach.setPrefSize(390, 45);
        oTimKiemSach.setStyle("-fx-background-color: #F5F5F5; -fx-border-color: #CCCCCC; -fx-font-size: 19px; -fx-padding: 0 12 0 12;");
        getChildren().add(oTimKiemSach);

        taoNhan("Số lượng mượn", 85, 602, true);
        oSoLuongMuon = taoONhap("1", 265, 602, 95, 52);
        oSoLuongMuon.setAlignment(Pos.CENTER);

        taoNhan("Số lượng còn", 85, 672, true);
        oSoLuongCon = taoONhap("10", 265, 672, 95, 52);
        oSoLuongCon.setAlignment(Pos.CENTER);
        oSoLuongCon.setEditable(false);

        // BƯỚC 6: Nút Huỷ & Tạo phiếu mượn
        nutHuy = new Button("Huỷ");
        nutHuy.setLayoutX(715);
        nutHuy.setLayoutY(705);
        nutHuy.setPrefSize(110, 60);
        nutHuy.setStyle("-fx-background-color: #D9D9D9; -fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: #000000; -fx-cursor: hand;");
        getChildren().add(nutHuy);

        nutTaoPhieu = new Button("Tạo phiếu mượn");
        nutTaoPhieu.setLayoutX(845);
        nutTaoPhieu.setLayoutY(705);
        nutTaoPhieu.setPrefSize(215, 60);
        nutTaoPhieu.setStyle("-fx-background-color: #2952BA; -fx-background-radius: 8; -fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: #FFFFFF; -fx-cursor: hand;");
        getChildren().add(nutTaoPhieu);

        // BƯỚC 7: Sự kiện tương tác
        hopChonSach.setOnAction(e -> {
            int viTri = hopChonSach.getSelectionModel().getSelectedIndex();
            if (viTri >= 0) {
                oTimKiemSach.setText(danhSachMaSach[viTri] + " - " + danhSachTenSach[viTri]);
                oSoLuongCon.setText(String.valueOf(danhSachSoLuongCon[viTri]));
            }
        });

        oTimKiemSach.textProperty().addListener((obs, cu, moi) -> {
            String tuKhoa = moi.trim().toLowerCase();
            if (tuKhoa.isEmpty()) return;
            for (int i = 0; i < danhSachMaSach.length; i++) {
                if (danhSachMaSach[i].toLowerCase().equals(tuKhoa) || danhSachTenSach[i].toLowerCase().contains(tuKhoa)) {
                    hopChonSach.getSelectionModel().select(i);
                    oSoLuongCon.setText(String.valueOf(danhSachSoLuongCon[i]));
                    break;
                }
            }
        });

        nutTaoPhieu.setOnAction(e -> {
            Alert thongBao = new Alert(Alert.AlertType.INFORMATION);
            thongBao.setHeaderText(null);
            thongBao.setContentText("Lưu phiếu mượn thành công cho khách hàng " + oHoTen.getText() + "!");
            thongBao.showAndWait();
        });
    }

    private void taoNhan(String chu, double x, double y, boolean inDam) {
        Label lbl = new Label(chu);
        lbl.setLayoutX(x);
        lbl.setLayoutY(y);
        lbl.setPrefHeight(45);
        String dam = inDam ? "-fx-font-weight: bold;" : "";
        lbl.setStyle(dam + " -fx-font-size: 20px; -fx-text-fill: #000000;");
        getChildren().add(lbl);
    }

    private TextField taoONhap(String giaTri, double x, double y, double rong, double cao) {
        TextField tf = new TextField(giaTri);
        tf.setLayoutX(x);
        tf.setLayoutY(y);
        tf.setPrefSize(rong, cao);
        tf.setStyle("-fx-background-color: #D9D9D9; -fx-background-radius: 12; -fx-font-size: 18px; -fx-padding: 0 12 0 12;");
        getChildren().add(tf);
        return tf;
    }

    // Các hàm kết nối với MainView.java
    public void setCheDoThemMoi() {
        tieuDeChinh.setText("Tạo phiếu mượn sách");
        nutTaoPhieu.setText("Tạo phiếu mượn");
        oMaKH.clear();
        oHoTen.clear();
        oSdt.clear();
        oNgayMuon.setText("DD/MM/YYYY");
        oNgayHenTra.setText("DD/MM/YYYY");
        oSoLuongMuon.setText("1");
    }

    public void setCheDoChinhSua(String maPhieu, String maKH, LocalDate ngayMuon, LocalDate hanTra,
                                 String tenKH, String sdt, String ghiChu, List<String[]> dsSach) {
        tieuDeChinh.setText("Sửa phiếu mượn (" + maPhieu + ")");
        nutTaoPhieu.setText("Lưu cập nhật");
        oMaKH.setText(maKH);
        if (!tenKH.isEmpty()) oHoTen.setText(tenKH);
        if (!sdt.isEmpty()) oSdt.setText(sdt);

        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        if (ngayMuon != null) oNgayMuon.setText(ngayMuon.format(dtf));
        if (hanTra != null) oNgayHenTra.setText(hanTra.format(dtf));
    }

    public void setDanhSachSach(List<com.thuvien.model.Sach> dsSach) {
        if (dsSach == null || dsSach.isEmpty()) return;
        danhSachMaSach = new String[dsSach.size()];
        danhSachTenSach = new String[dsSach.size()];
        danhSachSoLuongCon = new int[dsSach.size()];
        hopChonSach.getItems().clear();
        for (int i = 0; i < dsSach.size(); i++) {
            com.thuvien.model.Sach s = dsSach.get(i);
            danhSachMaSach[i] = s.getMaSach();
            danhSachTenSach[i] = s.getTenSach();
            danhSachSoLuongCon[i] = s.getSoLuongTon();
            hopChonSach.getItems().add(s.getMaSach());
        }
        hopChonSach.setValue(danhSachMaSach[0]);
        oTimKiemSach.setText(danhSachMaSach[0] + " - " + danhSachTenSach[0]);
        oSoLuongCon.setText(String.valueOf(danhSachSoLuongCon[0]));
    }

    public TextField getOMaKH() { return oMaKH; }
    public TextField getOHoTen() { return oHoTen; }
    public TextField getOSdt() { return oSdt; }
    public ComboBox<String> getHopChonSach() { return hopChonSach; }
    public TextField getOSoLuongMuon() { return oSoLuongMuon; }
    public TextField getOSoLuongCon() { return oSoLuongCon; }
    public TextField getONgayMuon() { return oNgayMuon; }
    public TextField getONgayHenTra() { return oNgayHenTra; }
    public Button getBtnTaoPhieu() { return nutTaoPhieu; }
    public Button getBtnQuayLai() { return nutQuayLai; }
    public Button getBtnHuy() { return nutHuy; }
}