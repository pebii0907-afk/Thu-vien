package com.thuvien.view.pages.trehan;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class IndexTreHanView extends Pane {

    private Button nutTrangChu;
    private TextField oTimKiem;
    private VBox khungDanhSachDong;

    private List<String[]> danhSachTreHan = new ArrayList<>();
    private Runnable suKienVeTrangChu;
    private Consumer<String[]> suKienXemChiTiet; // <-- Đã thêm sẵn ở đây

    public IndexTreHanView() {
        // BƯỚC 1: Kích thước chuẩn 1000 x 760 vừa khít contentArea của MainView
        setPrefSize(1000, 760);
        setStyle("-fx-background-color: #FFFFFF;");

        // BƯỚC 2: Tiêu đề "Thư viện" và Breadcrumb "Trang chủ / Trễ hạn"
        Label chuThuVien = new Label("Thư viện");
        chuThuVien.setLayoutX(38);
        chuThuVien.setLayoutY(20);
        chuThuVien.setStyle("-fx-font-size: 32px; -fx-font-weight: bold; -fx-font-style: italic; -fx-text-fill: #1B4ECE; -fx-underline: true;");
        getChildren().add(chuThuVien);

        nutTrangChu = new Button("Trang chủ /");
        nutTrangChu.setLayoutX(30);
        nutTrangChu.setLayoutY(68);
        nutTrangChu.setStyle("-fx-background-color: transparent; -fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #9A9393; -fx-underline: true; -fx-cursor: hand;");
        nutTrangChu.setOnAction(e -> {
            if (suKienVeTrangChu != null) suKienVeTrangChu.run();
        });
        getChildren().add(nutTrangChu);

        Label chuTreHanNav = new Label("Trễ hạn");
        chuTreHanNav.setLayoutX(152);
        chuTreHanNav.setLayoutY(74);
        chuTreHanNav.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #1B4ECE;");
        getChildren().add(chuTreHanNav);

        // BƯỚC 3: Tiêu đề "Danh sách" và ô "Tìm kiếm"
        Label chuDanhSach = new Label("Danh sách");
        chuDanhSach.setLayoutX(38);
        chuDanhSach.setLayoutY(135);
        chuDanhSach.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: #000000; -fx-underline: true;");
        getChildren().add(chuDanhSach);

        oTimKiem = new TextField();
        oTimKiem.setPromptText("Tìm kiếm");
        oTimKiem.setLayoutX(540);
        oTimKiem.setLayoutY(138);
        oTimKiem.setPrefSize(420, 44);
        oTimKiem.setStyle("-fx-background-color: #D9D9D9; -fx-background-radius: 8; -fx-font-size: 20px; -fx-padding: 0 16 0 16;");
        oTimKiem.textProperty().addListener((obs, cu, moi) -> veCacDongDuLieu(moi.trim().toLowerCase()));
        getChildren().add(oTimKiem);

        // BƯỚC 4: Tiêu đề 5 cột thẳng hàng ngang
        taoTieuDeCot("Mã khách", 38, 140);
        taoTieuDeCot("Mã sách", 178, 140);
        taoTieuDeCot("Tên sách", 318, 320);
        taoTieuDeCot("Số lượng", 638, 154);
        taoTieuDeCot("Trạng thái", 792, 170);

        Separator line1 = new Separator();
        line1.setLayoutX(38);
        line1.setLayoutY(275);
        line1.setPrefWidth(924);
        getChildren().add(line1);

        khungDanhSachDong = new VBox();
        khungDanhSachDong.setLayoutX(38);
        khungDanhSachDong.setLayoutY(278);
        khungDanhSachDong.setPrefWidth(924);
        getChildren().add(khungDanhSachDong);

        veCacDongDuLieu("");
    }

    public void setDanhSachTreHan(List<String[]> danhSach) {
        this.danhSachTreHan.clear();
        if (danhSach != null) {
            this.danhSachTreHan.addAll(danhSach);
        }
        String kw = oTimKiem != null && oTimKiem.getText() != null ? oTimKiem.getText().trim().toLowerCase() : "";
        veCacDongDuLieu(kw);
    }

    private void taoTieuDeCot(String tenCot, double x, double rong) {
        Label nhan = new Label(tenCot);
        nhan.setLayoutX(x);
        nhan.setLayoutY(232);
        nhan.setPrefSize(rong, 36);
        nhan.setAlignment(Pos.CENTER);
        nhan.setStyle("-fx-font-size: 23px; -fx-font-weight: bold; -fx-text-fill: #000000; -fx-underline: true;");
        getChildren().add(nhan);
    }

    private void khoiTaoDuLieuMau() {
        danhSachTreHan.add(new String[]{"KH01", "S01", "Tin học đại cương", "10", "Trễ hạn"});
        danhSachTreHan.add(new String[]{"KH01", "S02", "Lập trình C++",     "20", "Trễ hạn"});
        danhSachTreHan.add(new String[]{"KH02", "S03", "Giải tích 1",       "10", "Trễ hạn"});
        danhSachTreHan.add(new String[]{"KH02", "S04", "Giải tích 2",       "15", "Trễ hạn"});
    }

    private void veCacDongDuLieu(String tuKhoa) {
        khungDanhSachDong.getChildren().clear();

        for (String[] dong : danhSachTreHan) {
            boolean khop = tuKhoa.isEmpty()
                    || dong[0].toLowerCase().contains(tuKhoa)
                    || dong[1].toLowerCase().contains(tuKhoa)
                    || dong[2].toLowerCase().contains(tuKhoa);
            if (!khop) continue;

            Pane hang = new Pane();
            hang.setPrefSize(924, 62);
            hang.setStyle("-fx-background-color: transparent; -fx-border-color: transparent transparent #D9D9D9 transparent; -fx-border-width: 1; -fx-cursor: hand;");

            hang.setOnMouseEntered(e -> hang.setStyle("-fx-background-color: #FFF5F5; -fx-border-color: transparent transparent #D9D9D9 transparent; -fx-border-width: 1; -fx-cursor: hand;"));
            hang.setOnMouseExited(e -> hang.setStyle("-fx-background-color: transparent; -fx-border-color: transparent transparent #D9D9D9 transparent; -fx-border-width: 1; -fx-cursor: hand;"));

            // Click vào dòng -> mở Chi tiết trễ hạn
            hang.setOnMouseClicked(e -> {
                if (suKienXemChiTiet != null) {
                    suKienXemChiTiet.accept(dong);
                }
            });

            Label lblMaKhach = taoOVanBan(dong[0], 0, 140, false);
            Label lblMaSach = taoOVanBan(dong[1], 140, 140, true);
            Label lblTenSach = taoOVanBan(dong[2], 280, 320, true);
            Label lblSoLuong = taoOVanBan(dong[3], 600, 154, true);

            Label lblTrangThai = new Label(dong[4]);
            lblTrangThai.setLayoutX(754);
            lblTrangThai.setLayoutY(10);
            lblTrangThai.setPrefSize(170, 42);
            lblTrangThai.setAlignment(Pos.CENTER);
            lblTrangThai.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #E60A0A;");

            hang.getChildren().addAll(lblMaKhach, lblMaSach, lblTenSach, lblSoLuong, lblTrangThai);
            khungDanhSachDong.getChildren().add(hang);
        }
    }

    private Label taoOVanBan(String noiDung, double x, double rong, boolean gachChan) {
        Label lbl = new Label(noiDung);
        lbl.setLayoutX(x);
        lbl.setLayoutY(10);
        lbl.setPrefSize(rong, 42);
        lbl.setAlignment(Pos.CENTER);
        lbl.setStyle("-fx-font-size: 21px; -fx-text-fill: #000000;" + (gachChan ? " -fx-underline: true;" : ""));
        return lbl;
    }

    // Các hàm kết nối với MainView.java
    public void setOnNavigateTrangChu(Runnable suKien) { this.suKienVeTrangChu = suKien; }
    public void setOnViewChiTiet(Consumer<String[]> suKien) { this.suKienXemChiTiet = suKien; }
}