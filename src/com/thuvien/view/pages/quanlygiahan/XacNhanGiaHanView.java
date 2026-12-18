package com.thuvien.view.pages.quanlygiahan;

import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

import java.util.List;

public class XacNhanGiaHanView extends Pane {

    private Button nutGiaHanNav;
    private Button nutHuy;
    private Button nutXacNhan;

    private Label giaTriMaPhieu;
    private Label giaTriMaKH;
    private Label giaTriTenKH;

    private VBox khungDanhSachSach;

    private Label nhanNgayMuon;
    private Label nhanNgayTraThucTe;
    private TextField oNgayTraMoi;
    private TextField oLyDoGiaHan;

    private Runnable suKienVeGiaHan;

    public XacNhanGiaHanView() {
        // BƯỚC 1: Kích thước chuẩn 1000 x 760 vừa khít contentArea của MainView
        setPrefSize(1000, 760);
        setStyle("-fx-background-color: #FFFFFF;");

        // BƯỚC 2: Tiêu đề "Thư viện" và thanh điều hướng "Gia hạn / Gia hạn sách"
        Label chuThuVien = new Label("Thư viện");
        chuThuVien.setLayoutX(45);
        chuThuVien.setLayoutY(14);
        chuThuVien.setStyle("-fx-font-size: 32px; -fx-font-weight: bold; -fx-font-style: italic; -fx-text-fill: #1B4ECE; -fx-underline: true;");
        getChildren().add(chuThuVien);

        nutGiaHanNav = new Button("Gia hạn /");
        nutGiaHanNav.setLayoutX(37);
        nutGiaHanNav.setLayoutY(60);
        nutGiaHanNav.setStyle("-fx-background-color: transparent; -fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #9A9393; -fx-underline: true; -fx-cursor: hand;");
        nutGiaHanNav.setOnAction(e -> {
            if (suKienVeGiaHan != null) suKienVeGiaHan.run();
        });
        getChildren().add(nutGiaHanNav);

        Label chuGiaHanSach = new Label("Gia hạn sách");
        chuGiaHanSach.setLayoutX(142);
        chuGiaHanSach.setLayoutY(66);
        chuGiaHanSach.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #0E65C8;");
        getChildren().add(chuGiaHanSach);

        // Tiêu đề chính "Xác nhận gia hạn"
        Label tieuDeChinh = new Label("Xác nhận gia hạn");
        tieuDeChinh.setLayoutX(45);
        tieuDeChinh.setLayoutY(108);
        tieuDeChinh.setStyle("-fx-font-size: 30px; -fx-font-weight: bold; -fx-text-fill: #000000;");
        getChildren().add(tieuDeChinh);

        // BƯỚC 3: Khối "Thông tin phiếu mượn" (3 cột thẳng hàng ngang)
        Label tieuDeThongTin = new Label("Thông tin phiếu mượn");
        tieuDeThongTin.setLayoutX(45);
        tieuDeThongTin.setLayoutY(165);
        tieuDeThongTin.setStyle("-fx-font-size: 23px; -fx-font-weight: bold; -fx-text-fill: #000000;");
        getChildren().add(tieuDeThongTin);

        taoTieuDeThongTin("Mã phiếu mượn", 45, 210, 220);
        giaTriMaPhieu = taoGiaTriThongTin("PM001", 45, 245, 220);

        taoTieuDeThongTin("Mã khách hàng", 330, 210, 220);
        giaTriMaKH = taoGiaTriThongTin("KH001", 330, 245, 220);

        taoTieuDeThongTin("Tên khách hàng", 615, 210, 300);
        giaTriTenKH = taoGiaTriThongTin("Nguyễn Phương Thuý", 615, 245, 300);

        // BƯỚC 4: Khối "Danh sách sách gia hạn"
        Label tieuDeDsSach = new Label("Danh sách sách gia hạn");
        tieuDeDsSach.setLayoutX(45);
        tieuDeDsSach.setLayoutY(305);
        tieuDeDsSach.setStyle("-fx-font-size: 23px; -fx-font-weight: bold; -fx-text-fill: #000000;");
        getChildren().add(tieuDeDsSach);

        // Header bảng 3 cột (Tên sách | SL mượn | SL trả) rộng 820px
        taoTieuDeCot("Tên sách", 45, 360);
        taoTieuDeCot("SL mượn", 405, 230);
        taoTieuDeCot("SL trả", 635, 230);

        Separator line1 = new Separator();
        line1.setLayoutX(45);
        line1.setLayoutY(386);
        line1.setPrefWidth(820);
        line1.setStyle("-fx-background-color: #000000;");
        getChildren().add(line1);

        khungDanhSachSach = new VBox();
        khungDanhSachSach.setLayoutX(45);
        khungDanhSachSach.setLayoutY(388);
        khungDanhSachSach.setPrefWidth(820);
        getChildren().add(khungDanhSachSach);

        // Dữ liệu mẫu 2 cuốn sách như bản thiết kế Figma
        themDongSach("Lập trình Java", "2", "2");
        themDongSach("Cơ sở dữ liệu", "1", "1");

        // BƯỚC 5: Khối "Thông tin trả sách"
        Label tieuDeTraSach = new Label("Thông tin trả sách");
        tieuDeTraSach.setLayoutX(45);
        tieuDeTraSach.setLayoutY(505);
        tieuDeTraSach.setStyle("-fx-font-size: 23px; -fx-font-weight: bold; -fx-text-fill: #000000;");
        getChildren().add(tieuDeTraSach);

        nhanNgayMuon = new Label("Ngày mượn: 5/12/2026");
        nhanNgayMuon.setLayoutX(45);
        nhanNgayMuon.setLayoutY(548);
        nhanNgayMuon.setStyle("-fx-font-size: 19px; -fx-text-fill: #000000;");
        getChildren().add(nhanNgayMuon);

        nhanNgayTraThucTe = new Label("Ngày trả thực tế: 15/12/2026");
        nhanNgayTraThucTe.setLayoutX(45);
        nhanNgayTraThucTe.setLayoutY(584);
        nhanNgayTraThucTe.setStyle("-fx-font-size: 19px; -fx-text-fill: #000000;");
        getChildren().add(nhanNgayTraThucTe);

        Label nhanNgayTraMoi = new Label("Ngày trả mới:");
        nhanNgayTraMoi.setLayoutX(45);
        nhanNgayTraMoi.setLayoutY(624);
        nhanNgayTraMoi.setStyle("-fx-font-size: 19px; -fx-text-fill: #000000;");
        getChildren().add(nhanNgayTraMoi);

        oNgayTraMoi = new TextField("20/12/2026");
        oNgayTraMoi.setLayoutX(185);
        oNgayTraMoi.setLayoutY(620);
        oNgayTraMoi.setPrefSize(180, 34);
        oNgayTraMoi.setStyle("-fx-background-color: #EFEFEF; -fx-background-radius: 6; -fx-font-size: 18px; -fx-padding: 0 10 0 10;");
        getChildren().add(oNgayTraMoi);

        Label nhanLyDo = new Label("Lý do gia hạn:");
        nhanLyDo.setLayoutX(45);
        nhanLyDo.setLayoutY(668);
        nhanLyDo.setStyle("-fx-font-size: 19px; -fx-text-fill: #000000;");
        getChildren().add(nhanLyDo);

        oLyDoGiaHan = new TextField();
        oLyDoGiaHan.setPromptText("Nhập lý do gia hạn...");
        oLyDoGiaHan.setLayoutX(185);
        oLyDoGiaHan.setLayoutY(664);
        oLyDoGiaHan.setPrefSize(390, 36);
        oLyDoGiaHan.setStyle("-fx-background-color: #EFEFEF; -fx-background-radius: 6; -fx-font-size: 18px; -fx-padding: 0 10 0 10;");
        getChildren().add(oLyDoGiaHan);

        // BƯỚC 6: Nút "Huỷ" (Rectangle 21) và nút "Xác nhận gia hạn" màu xanh lá #5FB844 (Rectangle 24)
        nutHuy = new Button("Huỷ");
        nutHuy.setLayoutX(615);
        nutHuy.setLayoutY(650);
        nutHuy.setPrefSize(95, 62);
        nutHuy.setStyle("-fx-background-color: rgba(217, 217, 217, 0.85); -fx-background-radius: 6; -fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #000000; -fx-cursor: hand;");
        getChildren().add(nutHuy);

        nutXacNhan = new Button("Xác nhận gia hạn");
        nutXacNhan.setLayoutX(725);
        nutXacNhan.setLayoutY(650);
        nutXacNhan.setPrefSize(235, 62);
        nutXacNhan.setStyle("-fx-background-color: #5FB844; -fx-background-radius: 6; -fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: #FFFFFF; -fx-cursor: hand;");
        nutXacNhan.setOnAction(e -> {
            Alert thongBao = new Alert(Alert.AlertType.INFORMATION);
            thongBao.setHeaderText(null);
            thongBao.setContentText("Đã xác nhận gia hạn phiếu " + giaTriMaPhieu.getText() + " đến ngày " + oNgayTraMoi.getText() + "!");
            thongBao.showAndWait();
        });
        getChildren().add(nutXacNhan);
    }

    private void taoTieuDeThongTin(String chu, double x, double y, double rong) {
        Label lbl = new Label(chu);
        lbl.setLayoutX(x);
        lbl.setLayoutY(y);
        lbl.setPrefSize(rong, 28);
        lbl.setAlignment(Pos.CENTER);
        lbl.setStyle("-fx-font-size: 19px; -fx-font-weight: bold; -fx-text-fill: #000000;");
        getChildren().add(lbl);
    }

    private Label taoGiaTriThongTin(String chu, double x, double y, double rong) {
        Label lbl = new Label(chu);
        lbl.setLayoutX(x);
        lbl.setLayoutY(y);
        lbl.setPrefSize(rong, 30);
        lbl.setAlignment(Pos.CENTER);
        lbl.setStyle("-fx-font-size: 19px; -fx-text-fill: #000000;");
        getChildren().add(lbl);
        return lbl;
    }

    private void taoTieuDeCot(String tenCot, double x, double rong) {
        Label nhan = new Label(tenCot);
        nhan.setLayoutX(x);
        nhan.setLayoutY(350);
        nhan.setPrefSize(rong, 30);
        nhan.setAlignment(Pos.CENTER);
        nhan.setStyle("-fx-font-size: 19px; -fx-font-weight: bold; -fx-text-fill: #000000;");
        getChildren().add(nhan);
    }

    private void themDongSach(String tenSach, String slMuon, String slTra) {
        Pane dong = new Pane();
        dong.setPrefSize(820, 46);
        dong.setStyle("-fx-border-color: transparent transparent #000000 transparent; -fx-border-width: 1;");

        Label lblTen = taoOVanBan(tenSach, 0, 360);
        Label lblMuon = taoOVanBan(slMuon, 360, 230);
        Label lblTra = taoOVanBan(slTra, 590, 230);

        dong.getChildren().addAll(lblTen, lblMuon, lblTra);
        khungDanhSachSach.getChildren().add(dong);
    }

    private Label taoOVanBan(String noiDung, double x, double rong) {
        Label lbl = new Label(noiDung);
        lbl.setLayoutX(x);
        lbl.setLayoutY(8);
        lbl.setPrefSize(rong, 30);
        lbl.setAlignment(Pos.CENTER);
        lbl.setStyle("-fx-font-size: 19px; -fx-text-fill: #000000;");
        return lbl;
    }

    // Các hàm truyền dữ liệu từ IndexGiaHanView / MainView vào
    public void setThongTinGiaHan(String maPhieu, String maKH, String tenKH, String ngayMuon, String hanTraCu, String hanTraMoi) {
        giaTriMaPhieu.setText(maPhieu);
        giaTriMaKH.setText(maKH);
        giaTriTenKH.setText(tenKH);
        nhanNgayMuon.setText("Ngày mượn: " + ngayMuon);
        nhanNgayTraThucTe.setText("Ngày trả thực tế: " + hanTraCu);
        oNgayTraMoi.setText(hanTraMoi);
    }

    public void setDanhSachSach(List<String[]> danhSach) {
        khungDanhSachSach.getChildren().clear();
        for (String[] sach : danhSach) {
            if (sach.length >= 3) {
                themDongSach(sach[0], sach[1], sach[2]);
            }
        }
    }

    public void setOnNavigateGiaHan(Runnable suKien) { this.suKienVeGiaHan = suKien; }
    public TextField getONgayTraMoi() { return oNgayTraMoi; }
    public Button getBtnHuy() { return nutHuy; }
    public Button getBtnXacNhan() { return nutXacNhan; }
}