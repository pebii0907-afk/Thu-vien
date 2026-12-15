package com.thuvien.view.pages.trasach;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

import java.util.List;

public class XacNhanTraSachView extends Pane {

    private Button nutTraSachNav;
    private Button nutHuy;
    private Button nutXacNhan;

    private Label lblMaPhieu;
    private Label lblMaKH;
    private Label lblTenKH;

    private Label lblNgayTraThucTe;
    private Label lblTienPhat;

    private VBox khungDanhSachSach;
    private Runnable suKienVeTraSach;

    public XacNhanTraSachView() {
        // BƯỚC 1: Kích thước chuẩn 1000 x 760 vừa khít contentArea của MainView
        setPrefSize(1000, 760);
        setStyle("-fx-background-color: #FFFFFF;");

        // BƯỚC 2: Tiêu đề "Thư viện" và Breadcrumb "Trả sách / Xác nhận trả sách"
        Label chuThuVien = new Label("Thư viện");
        chuThuVien.setLayoutX(45);
        chuThuVien.setLayoutY(12);
        chuThuVien.setStyle("-fx-font-size: 32px; -fx-font-weight: bold; -fx-font-style: italic; -fx-text-fill: #1B4ECE; -fx-underline: true;");
        getChildren().add(chuThuVien);

        nutTraSachNav = new Button("Trả sách /");
        nutTraSachNav.setLayoutX(37);
        nutTraSachNav.setLayoutY(58);
        nutTraSachNav.setStyle("-fx-background-color: transparent; -fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #9A9393; -fx-underline: true; -fx-cursor: hand;");
        nutTraSachNav.setOnAction(e -> {
            if (suKienVeTraSach != null) suKienVeTraSach.run();
        });
        getChildren().add(nutTraSachNav);

        Label chuXacNhanNav = new Label("Xác nhận trả sách");
        chuXacNhanNav.setLayoutX(148);
        chuXacNhanNav.setLayoutY(64);
        chuXacNhanNav.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #0E65C8;");
        getChildren().add(chuXacNhanNav);

        // Tiêu đề chính & mô tả
        Label tieuDeChinh = new Label("Xác nhận trả sách");
        tieuDeChinh.setLayoutX(45);
        tieuDeChinh.setLayoutY(108);
        tieuDeChinh.setStyle("-fx-font-size: 30px; -fx-font-weight: bold; -fx-text-fill: #000000;");
        getChildren().add(tieuDeChinh);

        Label moTa = new Label("Kiểm tra thông tin và xác nhận sách được trả");
        moTa.setLayoutX(45);
        moTa.setLayoutY(152);
        moTa.setStyle("-fx-font-size: 19px; -fx-text-fill: #9A9393;");
        getChildren().add(moTa);

        // BƯỚC 3: Khối "Thông tin phiếu mượn" (3 cột: Mã phiếu mượn | Mã khách hàng | Tên khách hàng)
        Label tieuDePhieu = new Label("Thông tin phiếu mượn");
        tieuDePhieu.setLayoutX(45);
        tieuDePhieu.setLayoutY(198);
        tieuDePhieu.setStyle("-fx-font-size: 23px; -fx-font-weight: bold; -fx-text-fill: #000000;");
        getChildren().add(tieuDePhieu);

        taoNhanThongTin("Mã phiếu mượn", 65, 242);
        lblMaPhieu = taoGiaTriThongTin("PM001", 65, 275);

        taoNhanThongTin("Mã khách hàng", 330, 242);
        lblMaKH = taoGiaTriThongTin("KH001", 330, 275);

        taoNhanThongTin("Tên khách hàng", 610, 242);
        lblTenKH = taoGiaTriThongTin("Nguyễn Phương Thuý", 610, 275);

        // BƯỚC 4: Bảng "Danh sách sách mượn" 3 cột (Tên sách | SL mượn | SL trả)
        Label tieuDeDsSach = new Label("Danh sách sách mượn");
        tieuDeDsSach.setLayoutX(45);
        tieuDeDsSach.setLayoutY(332);
        tieuDeDsSach.setStyle("-fx-font-size: 23px; -fx-font-weight: bold; -fx-text-fill: #000000;");
        getChildren().add(tieuDeDsSach);

        // Header 3 cột (tổng rộng 860px từ x = 45 đến x = 905)
        // Tên sách (420) | SL mượn (220) | SL trả (220)
        taoTieuDeCot("Tên sách", 45, 420, Pos.CENTER_LEFT);
        taoTieuDeCot("SL mượn", 465, 220, Pos.CENTER);
        taoTieuDeCot("SL trả", 685, 220, Pos.CENTER);

        Separator line1 = new Separator();
        line1.setLayoutX(45);
        line1.setLayoutY(412);
        line1.setPrefWidth(860);
        getChildren().add(line1);

        khungDanhSachSach = new VBox();
        khungDanhSachSach.setLayoutX(45);
        khungDanhSachSach.setLayoutY(415);
        khungDanhSachSach.setPrefWidth(860);
        getChildren().add(khungDanhSachSach);

        // Dữ liệu mẫu 2 dòng như bản thiết kế Figma
        themDongSach("Lập trình Java", "2", "2");
        themDongSach("Cơ sở dữ liệu", "1", "1");

        // BƯỚC 5: Mục "Thông tin trả sách" (Ngày trả thực tế & Tiền phạt)
        Label tieuDeTraSach = new Label("Thông tin trả sách");
        tieuDeTraSach.setLayoutX(45);
        tieuDeTraSach.setLayoutY(555);
        tieuDeTraSach.setStyle("-fx-font-size: 23px; -fx-font-weight: bold; -fx-text-fill: #000000;");
        getChildren().add(tieuDeTraSach);

        lblNgayTraThucTe = new Label("Ngày trả thực tế: 15/12/2026");
        lblNgayTraThucTe.setLayoutX(45);
        lblNgayTraThucTe.setLayoutY(600);
        lblNgayTraThucTe.setStyle("-fx-font-size: 20px; -fx-text-fill: #000000;");
        getChildren().add(lblNgayTraThucTe);

        lblTienPhat = new Label("Tiền phạt (nếu có): 0VNĐ");
        lblTienPhat.setLayoutX(45);
        lblTienPhat.setLayoutY(638);
        lblTienPhat.setStyle("-fx-font-size: 20px; -fx-text-fill: #000000;");
        getChildren().add(lblTienPhat);

        // BƯỚC 6: Nút "Huỷ" (Rectangle 21) và nút "Xác nhận trả sách" màu xanh lá #5FB844 (Rectangle 24)
        nutHuy = new Button("Huỷ");
        nutHuy.setLayoutX(585);
        nutHuy.setLayoutY(675);
        nutHuy.setPrefSize(105, 56);
        nutHuy.setStyle("-fx-background-color: rgba(217, 217, 217, 0.8); -fx-background-radius: 8; -fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #000000; -fx-cursor: hand;");
        getChildren().add(nutHuy);

        nutXacNhan = new Button("Xác nhận trả sách");
        nutXacNhan.setLayoutX(710);
        nutXacNhan.setLayoutY(675);
        nutXacNhan.setPrefSize(245, 56);
        nutXacNhan.setStyle("-fx-background-color: #5FB844; -fx-background-radius: 8; -fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: #FFFFFF; -fx-cursor: hand;");
        getChildren().add(nutXacNhan);
    }

    private void taoNhanThongTin(String chu, double x, double y) {
        Label lbl = new Label(chu);
        lbl.setLayoutX(x);
        lbl.setLayoutY(y);
        lbl.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #000000;");
        getChildren().add(lbl);
    }

    private Label taoGiaTriThongTin(String giaTri, double x, double y) {
        Label lbl = new Label(giaTri);
        lbl.setLayoutX(x);
        lbl.setLayoutY(y);
        lbl.setStyle("-fx-font-size: 20px; -fx-text-fill: #000000;");
        getChildren().add(lbl);
        return lbl;
    }

    private void taoTieuDeCot(String tenCot, double x, double rong, Pos canLe) {
        Label lbl = new Label(tenCot);
        lbl.setLayoutX(x);
        lbl.setLayoutY(375);
        lbl.setPrefSize(rong, 32);
        lbl.setAlignment(canLe);
        lbl.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #000000;");
        getChildren().add(lbl);
    }

    public void themDongSach(String tenSach, String slMuon, String slTra) {
        Pane dong = new Pane();
        dong.setPrefSize(860, 52);
        dong.setStyle("-fx-border-color: transparent transparent #000000 transparent; -fx-border-width: 1;");

        Label lblTen = new Label(tenSach);
        lblTen.setLayoutX(0);
        lblTen.setLayoutY(10);
        lblTen.setPrefSize(420, 32);
        lblTen.setAlignment(Pos.CENTER_LEFT);
        lblTen.setStyle("-fx-font-size: 20px; -fx-text-fill: #000000;");

        Label lblMuon = new Label(slMuon);
        lblMuon.setLayoutX(420);
        lblMuon.setLayoutY(10);
        lblMuon.setPrefSize(220, 32);
        lblMuon.setAlignment(Pos.CENTER);
        lblMuon.setStyle("-fx-font-size: 20px; -fx-text-fill: #000000;");

        Label lblTra = new Label(slTra);
        lblTra.setLayoutX(640);
        lblTra.setLayoutY(10);
        lblTra.setPrefSize(220, 32);
        lblTra.setAlignment(Pos.CENTER);
        lblTra.setStyle("-fx-font-size: 20px; -fx-text-fill: #000000;");

        dong.getChildren().addAll(lblTen, lblMuon, lblTra);
        khungDanhSachSach.getChildren().add(dong);
    }

    // Các hàm truyền dữ liệu và điều hướng để MainView.java gọi vào
    public void setThongTinPhieu(String maPhieu, String maKH, String tenKH, String ngayTra, String tienPhat) {
        lblMaPhieu.setText(maPhieu);
        lblMaKH.setText(maKH);
        lblTenKH.setText(tenKH);
        lblNgayTraThucTe.setText("Ngày trả thực tế: " + ngayTra);
        lblTienPhat.setText("Tiền phạt (nếu có): " + tienPhat);
    }

    public void setDanhSachSach(List<String[]> danhSach) {
        khungDanhSachSach.getChildren().clear();
        for (String[] sach : danhSach) {
            if (sach.length >= 3) {
                themDongSach(sach[0], sach[1], sach[2]);
            }
        }
    }

    public void setOnNavigateTraSach(Runnable suKien) { this.suKienVeTraSach = suKien; }
    public Button getBtnHuy() { return nutHuy; }
    public Button getBtnXacNhan() { return nutXacNhan; }
}