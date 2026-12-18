package com.thuvien.view.pages.trehan;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

import java.util.List;

public class ChiTietTreHanView extends Pane {

    private Button nutQuayLai;

    private TextField oMaPhieuMuon;
    private TextField oNhanVienLap;
    private TextField oNgayMuon;
    private TextField oHanTra;

    private TextField oTenKhachHang;
    private TextField oMaKH;
    private TextField oSdtKH;
    private TextField oCccdKH;

    private VBox khungDanhSachSach;

    public ChiTietTreHanView() {
        // BƯỚC 1: Kích thước chuẩn 1000 x 760 vừa khít contentArea của MainView
        setPrefSize(1000, 760);
        setStyle("-fx-background-color: #FFFFFF;");

        // BƯỚC 2: Tiêu đề "Chi tiết trễ hạn" màu #2952BA và nút "← Quay lại"
        Label tieuDeChinh = new Label("Chi tiết trễ hạn");
        tieuDeChinh.setLayoutX(45);
        tieuDeChinh.setLayoutY(16);
        tieuDeChinh.setStyle(
                "-fx-font-size: 30px; -fx-font-weight: bold; -fx-font-style: italic; -fx-text-fill: #2952BA;");
        getChildren().add(tieuDeChinh);

        nutQuayLai = new Button("← Quay lại");
        nutQuayLai.setLayoutX(825);
        nutQuayLai.setLayoutY(18);
        nutQuayLai.setPrefSize(130, 40);
        nutQuayLai.setStyle(
                "-fx-background-color: #EAEAEA; -fx-background-radius: 8; -fx-font-size: 16px; -fx-font-weight: bold; -fx-cursor: hand;");
        getChildren().add(nutQuayLai);

        // Tiêu đề mục "Thông tin trễ hạn"
        Label tieuDeThongTin = new Label("Thông tin trễ hạn");
        tieuDeThongTin.setLayoutX(45);
        tieuDeThongTin.setLayoutY(68);
        tieuDeThongTin.setStyle(
                "-fx-font-size: 22px; -fx-font-weight: bold; -fx-font-style: italic; -fx-text-fill: #000000;");
        getChildren().add(tieuDeThongTin);

        // BƯỚC 3: CỘT TRÁI (Mã phiếu mượn, Nhân viên lập phiếu, Ngày mượn, Hạn trả)
        taoNhan("Mã phiếu mượn", 45, 108);
        oMaPhieuMuon = taoONhap("PM001", 45, 138, 390, 36);

        taoNhan("Nhân viên lập phiếu", 45, 184);
        oNhanVienLap = taoONhap("Nguyễn Văn A", 45, 214, 390, 36);

        taoNhan("Ngày mượn", 45, 260);
        oNgayMuon = taoONhap("01/12/2026", 45, 290, 390, 36);

        taoNhan("Hạn trả", 45, 336);
        oHanTra = taoONhap("12/12/2026", 45, 366, 390, 36);

        // BƯỚC 4: CỘT PHẢI (Tên khách hàng, Mã KH, SĐT KH, CCCD KH)
        taoNhan("Tên khách hàng", 565, 108);
        oTenKhachHang = taoONhap("Nguyễn Phương Thúy", 565, 138, 390, 36);

        taoNhan("Mã KH", 565, 184);
        oMaKH = taoONhap("KH01", 565, 214, 390, 36);

        taoNhan("SĐT KH", 565, 260);
        oSdtKH = taoONhap("0912345678", 565, 290, 390, 36);

        taoNhan("CCCD KH", 565, 336);
        oCccdKH = taoONhap("001306001234", 565, 366, 390, 36);

        // BƯỚC 5: Mục "Danh sách sách mượn"
        Label tieuDeDsSach = new Label("Danh sách sách mượn");
        tieuDeDsSach.setLayoutX(45);
        tieuDeDsSach.setLayoutY(422);
        tieuDeDsSach.setStyle(
                "-fx-font-size: 22px; -fx-font-weight: bold; -fx-font-style: italic; -fx-text-fill: #000000;");
        getChildren().add(tieuDeDsSach);

        // Bảng 4 cột có viền lưới (tổng rộng 910px từ x = 45 đến x = 955)
        // Mã sách (170) | Tên sách (370) | Số lượng (170) | TT (200)
        Pane headerBang = new Pane();
        headerBang.setLayoutX(45);
        headerBang.setLayoutY(462);
        headerBang.setPrefSize(910, 44);
        headerBang.setStyle("-fx-border-color: transparent transparent #000000 transparent; -fx-border-width: 1.5;");
        getChildren().add(headerBang);

        taoOCotHeader("Mã sách", 0, 170, true, headerBang);
        taoOCotHeader("Tên sách", 170, 370, true, headerBang);
        taoOCotHeader("Số lượng", 540, 170, true, headerBang);
        taoOCotHeader("TT", 710, 200, false, headerBang);

        khungDanhSachSach = new VBox();
        khungDanhSachSach.setLayoutX(45);
        khungDanhSachSach.setLayoutY(506);
        khungDanhSachSach.setPrefWidth(910);
        getChildren().add(khungDanhSachSach);

        // Dữ liệu mẫu 2 dòng
        themDongSach("S01", "Tin học đại cương", "3", "Trễ hạn 3 ngày");
        themDongSach("S02", "Lập trình C++", "4", "Trễ hạn 3 ngày");
    }

    private void taoNhan(String chu, double x, double y) {
        Label lbl = new Label(chu);
        lbl.setLayoutX(x);
        lbl.setLayoutY(y);
        lbl.setStyle("-fx-font-size: 19px; -fx-font-weight: bold; -fx-text-fill: #000000;");
        getChildren().add(lbl);
    }

    private TextField taoONhap(String giaTri, double x, double y, double rong, double cao) {
        TextField tf = new TextField(giaTri);
        tf.setLayoutX(x);
        tf.setLayoutY(y);
        tf.setPrefSize(rong, cao);
        tf.setStyle(
                "-fx-background-color: #D9D9D9; -fx-background-radius: 8; -fx-font-size: 17px; -fx-text-fill: #000000; -fx-padding: 0 12 0 12;");
        getChildren().add(tf);
        return tf;
    }

    private void taoOCotHeader(String tenCot, double x, double rong, boolean coVienPhai, Pane cha) {
        Label lbl = new Label(tenCot);
        lbl.setLayoutX(x);
        lbl.setLayoutY(0);
        lbl.setPrefSize(rong, 44);
        lbl.setAlignment(Pos.CENTER);
        String vien = coVienPhai
                ? "-fx-border-color: transparent #000000 transparent transparent; -fx-border-width: 1.5;"
                : "";
        lbl.setStyle("-fx-font-size: 21px; -fx-font-weight: bold; -fx-text-fill: #000000; " + vien);
        cha.getChildren().add(lbl);
    }

    public void themDongSach(String maSach, String tenSach, String soLuong, String trangThai) {
        Pane dong = new Pane();
        dong.setPrefSize(910, 50);
        dong.setStyle("-fx-border-color: transparent transparent #000000 transparent; -fx-border-width: 1.5;");

        Label lblMa = taoODuLieu(maSach, 0, 170, true, "#000000");
        Label lblTen = taoODuLieu(tenSach, 170, 370, true, "#000000");
        Label lblSL = taoODuLieu(soLuong, 540, 170, true, "#000000");
        Label lblTT = taoODuLieu(trangThai, 710, 200, false, "#E81414");

        dong.getChildren().addAll(lblMa, lblTen, lblSL, lblTT);
        khungDanhSachSach.getChildren().add(dong);
    }

    private Label taoODuLieu(String noiDung, double x, double rong, boolean coVienPhai, String mauChu) {
        Label lbl = new Label(noiDung);
        lbl.setLayoutX(x);
        lbl.setLayoutY(0);
        lbl.setPrefSize(rong, 50);
        lbl.setAlignment(Pos.CENTER);
        String vien = coVienPhai
                ? "-fx-border-color: transparent #000000 transparent transparent; -fx-border-width: 1.5;"
                : "";
        lbl.setStyle("-fx-font-size: 19px; -fx-font-weight: bold; -fx-text-fill: " + mauChu + "; " + vien);
        return lbl;
    }

    // Các hàm truyền dữ liệu và điều hướng để MainView.java gọi vào
    public void setThongTinTreHan(String maPhieu, String nhanVien, String ngayMuon, String hanTra,
            String tenKH, String maKH, String sdtKH, String cccdKH) {
        oMaPhieuMuon.setText(maPhieu);
        oNhanVienLap.setText(nhanVien);
        oNgayMuon.setText(ngayMuon);
        oHanTra.setText(hanTra);
        oTenKhachHang.setText(tenKH);
        oMaKH.setText(maKH);
        oSdtKH.setText(sdtKH);
        oCccdKH.setText(cccdKH);
    }

    public void setDanhSachSach(List<String[]> danhSach) {
        khungDanhSachSach.getChildren().clear();
        for (String[] sach : danhSach) {
            if (sach.length >= 4) {
                themDongSach(sach[0], sach[1], sach[2], sach[3]);
            }
        }
    }

    public Button getBtnQuayLai() {
        return nutQuayLai;
    }

    public void setOnNavigateTreHan(Runnable action) {
        nutQuayLai.setOnAction(e -> {
            if (action != null) {
                action.run();
            }
        });
    }

}