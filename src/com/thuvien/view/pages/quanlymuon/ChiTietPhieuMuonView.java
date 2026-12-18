package com.thuvien.view.pages.quanlymuon;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.TextInputDialog;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

import java.util.List;
import java.util.Optional;

public class ChiTietPhieuMuonView extends Pane {

    private TextField oMaPhieuMuon;
    private ComboBox<String> hopChonNhanVien;
    private TextField oNgayMuon;
    private TextField oHanTra;

    private TextField oTenKhachHang;
    private TextField oMaKhachHang;
    private TextField oSoDienThoai;
    private TextField oCccd;

    private VBox khungDanhSachSach;
    private Button nutQuayLai;
    private Button nutDong;
    private Button nutSuaPhieu;

    public ChiTietPhieuMuonView() {
        // BƯỚC 1: Cài đặt kích thước khung chính (Frame 14: 1141 x 816)
        setPrefSize(1141, 816);
        setStyle("-fx-background-color: #FFFFFF;");

        // Tiêu đề "Chi tiết phiếu mượn"
        Label tieuDeChinh = new Label("Chi tiết phiếu mượn");
        tieuDeChinh.setLayoutX(26);
        tieuDeChinh.setLayoutY(18);
        tieuDeChinh.setStyle("-fx-font-size: 32px; -fx-font-weight: bold; -fx-font-style: italic; -fx-text-fill: #2952BA;");
        getChildren().add(tieuDeChinh);

        // Các nút điều hướng trên góc phải
        nutQuayLai = new Button("← Quay lại");
        nutQuayLai.setLayoutX(720);
        nutQuayLai.setLayoutY(22);
        nutQuayLai.setPrefSize(120, 38);
        nutQuayLai.setStyle("-fx-background-color: #EAEAEA; -fx-font-size: 16px; -fx-font-weight: bold; -fx-cursor: hand;");
        getChildren().add(nutQuayLai);

        nutSuaPhieu = new Button("Sửa phiếu");
        nutSuaPhieu.setLayoutX(855);
        nutSuaPhieu.setLayoutY(22);
        nutSuaPhieu.setPrefSize(125, 38);
        nutSuaPhieu.setStyle("-fx-background-color: #2952BA; -fx-text-fill: #FFFFFF; -fx-font-size: 16px; -fx-font-weight: bold; -fx-cursor: hand;");
        getChildren().add(nutSuaPhieu);

        nutDong = new Button("Đóng");
        nutDong.setLayoutX(995);
        nutDong.setLayoutY(22);
        nutDong.setPrefSize(100, 38);
        nutDong.setStyle("-fx-background-color: #D9D9D9; -fx-font-size: 16px; -fx-font-weight: bold; -fx-cursor: hand;");
        getChildren().add(nutDong);

        // BƯỚC 2: Khung nền xám nhạt (#F5F5F5 - Rectangle 16)
        Pane khungForm = new Pane();
        khungForm.setLayoutX(16);
        khungForm.setLayoutY(82);
        khungForm.setPrefSize(1103, 720);
        khungForm.setStyle("-fx-background-color: #F5F5F5;");
        getChildren().add(khungForm);

        Label tieuDeNho = new Label("Thông tin phiếu mượn");
        tieuDeNho.setLayoutX(50);
        tieuDeNho.setLayoutY(20);
        tieuDeNho.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-font-style: italic; -fx-text-fill: #000000;");
        khungForm.getChildren().add(tieuDeNho);
        // BƯỚC 3: CỘT TRÁI
        taoNhan("Mã phiếu mượn", 100, 72, khungForm);
        oMaPhieuMuon = taoONhap("PM01", 100, 105, 350, 38, khungForm);

        taoNhan("Nhân viên lập phiếu", 100, 158, khungForm);
        hopChonNhanVien = new ComboBox<>();
        hopChonNhanVien.getItems().addAll("NV01 - Nguyễn Văn A", "NV02 - Trần Thị B", "NV03 - Lê Văn C");
        hopChonNhanVien.setValue("NV01 - Nguyễn Văn A");
        hopChonNhanVien.setLayoutX(100);
        hopChonNhanVien.setLayoutY(191);
        hopChonNhanVien.setPrefSize(350, 38);
        hopChonNhanVien.setStyle("-fx-background-color: #D9D9D9; -fx-font-size: 18px;");
        khungForm.getChildren().add(hopChonNhanVien);

        taoNhan("Ngày mượn", 100, 245, khungForm);
        oNgayMuon = taoONhap("01/12/2026", 100, 278, 350, 38, khungForm);

        taoNhan("Hạn trả", 100, 332, khungForm);
        oHanTra = taoONhap("15/12/2026", 100, 365, 350, 38, khungForm);

        // BƯỚC 4: CỘT PHẢI
        taoNhan("Tên khách hàng", 640, 72, khungForm);
        oTenKhachHang = taoONhap("Nguyễn Minh Hoàng", 640, 105, 350, 38, khungForm);

        taoNhan("Mã KH", 640, 158, khungForm);
        oMaKhachHang = taoONhap("KH01", 640, 191, 350, 38, khungForm);

        taoNhan("SĐT KH", 640, 245, khungForm);
        oSoDienThoai = taoONhap("0912345678", 640, 278, 350, 38, khungForm);

        taoNhan("CCCD KH", 640, 332, khungForm);
        oCccd = taoONhap("001203004567", 640, 365, 350, 38, khungForm);

        // BƯỚC 5: Danh sách sách mượn
        Label nhanDsSach = new Label("Danh sách sách mượn");
        nhanDsSach.setLayoutX(100);
        nhanDsSach.setLayoutY(435);
        nhanDsSach.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-font-style: italic; -fx-text-fill: #000000;");
        khungForm.getChildren().add(nhanDsSach);

        Button nutThemSach = new Button("+ Thêm sách");
        nutThemSach.setLayoutX(830);
        nutThemSach.setLayoutY(432);
        nutThemSach.setStyle("-fx-background-color: transparent; -fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #2952BA; -fx-cursor: hand;");
        nutThemSach.setOnAction(e -> themSachMoi());
        khungForm.getChildren().add(nutThemSach);

        // Header bảng sách (Mã sách | Tên sách | Số lượng)
        Pane headerBang = new Pane();
        headerBang.setLayoutX(100);
        headerBang.setLayoutY(485);
        headerBang.setPrefSize(890, 48);
        headerBang.setStyle("-fx-border-color: #000000; -fx-border-width: 1 0 1 0;");

        headerBang.getChildren().addAll(
            taoOCotBang("Mã sách", 0, 250, true),
            taoOCotBang("Tên sách", 250, 400, true),
            taoOCotBang("Số lượng", 650, 240, true)
        );
        khungForm.getChildren().add(headerBang);

        khungDanhSachSach = new VBox();
        khungDanhSachSach.setLayoutX(100);
        khungDanhSachSach.setLayoutY(533);
        khungDanhSachSach.setPrefWidth(890);
        khungForm.getChildren().add(khungDanhSachSach);

        // Dữ liệu mặc định
        themDongSachVaoBang("S01", "Tin học đại cương", "3");
        themDongSachVaoBang("S02", "Lập trình C++", "4");
    }

    private void taoNhan(String chu, double x, double y, Pane cha) {
        Label lbl = new Label(chu);
        lbl.setLayoutX(x);
        lbl.setLayoutY(y);
        lbl.setStyle("-fx-font-size: 20px; -fx-text-fill: #000000;");
        cha.getChildren().add(lbl);
    }

    private TextField taoONhap(String giaTri, double x, double y, double rong, double cao, Pane cha) {
        TextField tf = new TextField(giaTri);
        tf.setLayoutX(x);
        tf.setLayoutY(y);
        tf.setPrefSize(rong, cao);
        tf.setStyle("-fx-background-color: #D9D9D9; -fx-background-radius: 8; -fx-font-size: 18px; -fx-padding: 0 12 0 12;");
        cha.getChildren().add(tf);
        return tf;
    }

    private Label taoOCotBang(String chu, double x, double rong, boolean inDam) {
        Label lbl = new Label(chu);
        lbl.setLayoutX(x);
        lbl.setLayoutY(0);
        lbl.setPrefSize(rong, 48);
        lbl.setAlignment(Pos.CENTER);
        String dam = inDam ? "-fx-font-weight: bold; -fx-font-size: 23px;" : "-fx-font-size: 21px;";
        lbl.setStyle(dam + " -fx-text-fill: #000000;");
        return lbl;
    }

    private void themDongSachVaoBang(String maSach, String tenSach, String soLuong) {
        Pane dong = new Pane();
        dong.setPrefSize(890, 52);
        dong.setStyle("-fx-border-color: transparent transparent #000000 transparent; -fx-border-width: 1;");
        dong.getChildren().addAll(
            taoOCotBang(maSach, 0, 250, false),
            taoOCotBang(tenSach, 250, 400, false),
            taoOCotBang(soLuong, 650, 240, false)
        );
        khungDanhSachSach.getChildren().add(dong);
    }

    private void themSachMoi() {
        TextInputDialog hopNhap = new TextInputDialog("S03");
        hopNhap.setHeaderText("Nhập mã sách mới:");
        Optional<String> maSach = hopNhap.showAndWait();
        maSach.ifPresent(ma -> themDongSachVaoBang(ma, "Sách mới thêm", "1"));
    }

    // Các hàm kết nối với MainView.java
    public void setThongTinPhieuMuon(String maPhieu, String maKH, String ngayMuon, String hanTra,
                                     String tenKH, String nhanVien, String trangThai, String sdt) {
        oMaPhieuMuon.setText(maPhieu);
        oMaKhachHang.setText(maKH);
        oNgayMuon.setText(ngayMuon);
        oHanTra.setText(hanTra);
        if (!tenKH.isEmpty()) oTenKhachHang.setText(tenKH);
        if (!sdt.isEmpty()) oSoDienThoai.setText(sdt);
    }

    public void setDanhSachSachMuon(List<String[]> danhSach) {
        khungDanhSachSach.getChildren().clear();
        for (String[] sach : danhSach) {
            if (sach.length >= 3) {
                themDongSachVaoBang(sach[0], sach[1], sach[2]);
            }
        }
    }

    public void setDanhSachNhanVien(List<String> dsNhanVien) {
        if (dsNhanVien == null || dsNhanVien.isEmpty()) return;
        hopChonNhanVien.getItems().setAll(dsNhanVien);
        hopChonNhanVien.setValue(dsNhanVien.get(0));
    }

    public ComboBox<String> getHopChonNhanVien() { return hopChonNhanVien; }
    public Button getBtnQuayLai() { return nutQuayLai; }
    public Button getBtnDong() { return nutDong; }
    public Button getBtnSuaPhieu() { return nutSuaPhieu; }
}