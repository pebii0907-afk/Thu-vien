package com.thuvien.view.pages.quanlygiahan;

import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class IndexGiaHanView extends Pane {

    private Button nutGiaHanNav;
    private TextField oTimKiem;
    private VBox khungDanhSachDong;
    private Button nutGiaHanSach;
    private Label lblTongYeuCau;
    private Label lblDaGiaHan;
    private Label lblChoXuLy;

    private List<String[]> danhSachPhieu = new ArrayList<>();
    private String[] dongDangChon = null;

    private Runnable suKienVeGiaHan;
    private Consumer<String[]> suKienMoFormGiaHan;

    public IndexGiaHanView() {
        // BƯỚC 1: Kích thước chuẩn 1000 x 760 vừa khít contentArea của MainView
        setPrefSize(1000, 760);
        setStyle("-fx-background-color: #FFFFFF;");

        // BƯỚC 2: Tiêu đề "Thư viện" và Breadcrumb "Gia hạn"
        Label chuThuVien = new Label("Thư viện");
        chuThuVien.setLayoutX(40);
        chuThuVien.setLayoutY(16);
        chuThuVien.setStyle("-fx-font-size: 32px; -fx-font-weight: bold; -fx-font-style: italic; -fx-text-fill: #1B4ECE; -fx-underline: true;");
        getChildren().add(chuThuVien);

        nutGiaHanNav = new Button("Gia hạn");
        nutGiaHanNav.setLayoutX(32);
        nutGiaHanNav.setLayoutY(64);
        nutGiaHanNav.setStyle("-fx-background-color: transparent; -fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #0E65C8; -fx-underline: true; -fx-cursor: hand;");
        nutGiaHanNav.setOnAction(e -> {
            if (suKienVeGiaHan != null) suKienVeGiaHan.run();
        });
        getChildren().add(nutGiaHanNav);

        // BƯỚC 3: Tiêu đề "Quản lý gia hạn sách" và ô tìm kiếm bo tròn (Rectangle 6)
        Label tieuDeChinh = new Label("Quản lý gia hạn sách");
        tieuDeChinh.setLayoutX(40);
        tieuDeChinh.setLayoutY(122);
        tieuDeChinh.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #000000;");
        getChildren().add(tieuDeChinh);

        oTimKiem = new TextField();
        oTimKiem.setPromptText("Tìm mã phiếu, tên khách hàng,...");
        oTimKiem.setLayoutX(40);
        oTimKiem.setLayoutY(164);
        oTimKiem.setPrefSize(410, 38);
        oTimKiem.setStyle("-fx-background-color: #D9D9D9; -fx-background-radius: 16; -fx-font-size: 18px; -fx-padding: 0 16 0 16;");
        oTimKiem.textProperty().addListener((obs, cu, moi) -> veCacDongDuLieu(moi.trim().toLowerCase()));
        getChildren().add(oTimKiem);

        // BƯỚC 4: 3 chỉ số thống kê
        lblTongYeuCau = taoKhoiThongKe("Tổng yêu cầu", "0", 70, 228);
        lblDaGiaHan = taoKhoiThongKe("Đã gia hạn", "0", 415, 228);
        lblChoXuLy = taoKhoiThongKe("Chờ xử lý", "0", 740, 228);

        // BƯỚC 5: Bảng "Danh sách phiếu mượn"
        Label tieuDeBang = new Label("Danh sách phiếu mượn");
        tieuDeBang.setLayoutX(40);
        tieuDeBang.setLayoutY(325);
        tieuDeBang.setStyle("-fx-font-size: 23px; -fx-font-weight: bold; -fx-text-fill: #000000;");
        getChildren().add(tieuDeBang);

        // Header 4 cột (tổng chiều rộng 920px từ x = 40 đến x = 960)
        taoTieuDeCot("Mã phiếu", 40, 170);
        taoTieuDeCot("Khách hàng", 210, 330);
        taoTieuDeCot("Hạn trả", 540, 210);
        taoTieuDeCot("Trạng thái", 750, 210);

        Separator line1 = new Separator();
        line1.setLayoutX(40);
        line1.setLayoutY(412);
        line1.setPrefWidth(920);
        getChildren().add(line1);

        khungDanhSachDong = new VBox();
        khungDanhSachDong.setLayoutX(40);
        khungDanhSachDong.setLayoutY(415);
        khungDanhSachDong.setPrefWidth(920);
        getChildren().add(khungDanhSachDong);

        veCacDongDuLieu("");

        // BƯỚC 6: Nút "Gia hạn sách" màu xanh #2952BA ở góc dưới bên phải (Rectangle 23)
        nutGiaHanSach = new Button("Gia hạn sách");
        nutGiaHanSach.setLayoutX(720);
        nutGiaHanSach.setLayoutY(670);
        nutGiaHanSach.setPrefSize(240, 62);
        nutGiaHanSach.setStyle("-fx-background-color: #2952BA; -fx-background-radius: 6; -fx-font-size: 23px; -fx-font-weight: bold; -fx-text-fill: #FFFFFF; -fx-cursor: hand;");
        nutGiaHanSach.setOnAction(e -> {
            if (dongDangChon == null) {
                Alert canhBao = new Alert(Alert.AlertType.WARNING);
                canhBao.setHeaderText(null);
                canhBao.setContentText("Vui lòng bấm chọn một phiếu mượn trong bảng trước khi gia hạn!");
                canhBao.showAndWait();
                return;
            }
            if (suKienMoFormGiaHan != null) {
                suKienMoFormGiaHan.accept(dongDangChon);
            } else {
                Alert thongBao = new Alert(Alert.AlertType.INFORMATION);
                thongBao.setHeaderText(null);
                thongBao.setContentText("Mở gia hạn cho phiếu " + dongDangChon[0] + " - Khách hàng: " + dongDangChon[1]);
                thongBao.showAndWait();
            }
        });
        getChildren().add(nutGiaHanSach);
    }

    private Label taoKhoiThongKe(String tieuDe, String conSo, double x, double y) {
        Label lblTieuDe = new Label(tieuDe);
        lblTieuDe.setLayoutX(x);
        lblTieuDe.setLayoutY(y);
        lblTieuDe.setPrefSize(180, 32);
        lblTieuDe.setAlignment(Pos.CENTER);
        lblTieuDe.setStyle("-fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: #000000;");
        getChildren().add(lblTieuDe);

        Label lblSo = new Label(conSo);
        lblSo.setLayoutX(x);
        lblSo.setLayoutY(y + 38);
        lblSo.setPrefSize(180, 32);
        lblSo.setAlignment(Pos.CENTER);
        lblSo.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #000000;");
        getChildren().add(lblSo);
        return lblSo;
    }

    public void setDanhSachPhieu(List<String[]> danhSach, int tong, int daGiaHan, int choXuLy) {
        this.danhSachPhieu.clear();
        if (danhSach != null) {
            this.danhSachPhieu.addAll(danhSach);
        }
        this.dongDangChon = null;
        lblTongYeuCau.setText(String.valueOf(tong));
        lblDaGiaHan.setText(String.valueOf(daGiaHan));
        lblChoXuLy.setText(String.valueOf(choXuLy));
        String kw = oTimKiem != null && oTimKiem.getText() != null ? oTimKiem.getText().trim().toLowerCase() : "";
        veCacDongDuLieu(kw);
    }

    private void taoTieuDeCot(String tenCot, double x, double rong) {
        Label nhan = new Label(tenCot);
        nhan.setLayoutX(x);
        nhan.setLayoutY(370);
        nhan.setPrefSize(rong, 34);
        nhan.setAlignment(Pos.CENTER);
        nhan.setStyle("-fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: #000000;");
        getChildren().add(nhan);
    }

    private void khoiTaoDuLieuMau() {
        danhSachPhieu.add(new String[]{"PM001", "Nguyễn Phương Thuý",  "15/12/2026", "Chờ trả"});
        danhSachPhieu.add(new String[]{"PM002", "Phương Thuý Hà",       "15/5/2026",  "Đã gia hạn"});
        danhSachPhieu.add(new String[]{"PM003", "Lê Nguyễn Khánh Linh", "15/6/2026",  "Đã trả"});
    }

    private void veCacDongDuLieu(String tuKhoa) {
        khungDanhSachDong.getChildren().clear();

        for (String[] dong : danhSachPhieu) {
            boolean khop = tuKhoa.isEmpty()
                    || dong[0].toLowerCase().contains(tuKhoa)
                    || dong[1].toLowerCase().contains(tuKhoa)
                    || dong[3].toLowerCase().contains(tuKhoa);
            if (!khop) continue;

            Pane hang = new Pane();
            hang.setPrefSize(920, 72);

            boolean laDongDangChon = (dongDangChon == dong);
            String mauNen = laDongDangChon ? "#E3F2FD" : "transparent";
            hang.setStyle("-fx-background-color: " + mauNen + "; -fx-border-color: transparent transparent rgba(0, 0, 0, 0.45) transparent; -fx-border-width: 1; -fx-cursor: hand;");

            hang.setOnMouseClicked(e -> {
                dongDangChon = dong;
                veCacDongDuLieu(oTimKiem.getText().trim().toLowerCase());
            });

            Label lblMaPhieu = taoOVanBan(dong[0], 0, 170);
            Label lblKhachHang = taoOVanBan(dong[1], 170, 330);
            Label lblHanTra = taoOVanBan(dong[2], 500, 210);
            Label lblTrangThai = taoOVanBan(dong[3], 710, 210);

            hang.getChildren().addAll(lblMaPhieu, lblKhachHang, lblHanTra, lblTrangThai);
            khungDanhSachDong.getChildren().add(hang);
        }
    }

    private Label taoOVanBan(String noiDung, double x, double rong) {
        Label lbl = new Label(noiDung);
        lbl.setLayoutX(x);
        lbl.setLayoutY(16);
        lbl.setPrefSize(rong, 40);
        lbl.setAlignment(Pos.CENTER);
        lbl.setStyle("-fx-font-size: 20px; -fx-text-fill: #000000;");
        return lbl;
    }

    // Các hàm kết nối với MainView.java
    public void setOnNavigateGiaHan(Runnable suKien) { this.suKienVeGiaHan = suKien; }
    public void setOnGiaHanSach(Consumer<String[]> suKien) { this.suKienMoFormGiaHan = suKien; }
    public Button getBtnGiaHanSach() { return nutGiaHanSach; }
    public String[] getDongDangChon() { return dongDangChon; }
}