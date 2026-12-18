package com.thuvien.view.pages.quanlymuon;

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

public class IndexPhieuMuonView extends Pane {

    private Button nutThemPhieu;
    private Button nutTrangChu;
    private TextField oTimKiem;
    private VBox khungDanhSachDong;

    private List<String[]> danhSachDuLieu = new ArrayList<>();

    private Runnable suKienVeTrangChu;
    private Consumer<String[]> suKienXemChiTiet;
    private Consumer<String[]> suKienSuaPhieu;
    private Consumer<String[]> suKienXoaPhieu;

    public IndexPhieuMuonView() {
        // BƯỚC 1: Cài đặt kích thước vừa khít vùng contentArea của MainView (1000 x 760)
        setPrefSize(1000, 760);
        setStyle("-fx-background-color: #FFFFFF;");

        // BƯỚC 2: Tiêu đề & Điều hướng (Mép trái x = 35, mép phải x = 965)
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

        Label chuQuanLyMuon = new Label("Quản lý mượn");
        chuQuanLyMuon.setLayoutX(155);
        chuQuanLyMuon.setLayoutY(76);
        chuQuanLyMuon.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #1B4ECE;");
        getChildren().add(chuQuanLyMuon);

        // Nút "+ Thêm phiếu" căn thẳng mép phải tại x = 965 (755 + 210 = 965)
        nutThemPhieu = new Button("+ Thêm phiếu");
        nutThemPhieu.setLayoutX(755);
        nutThemPhieu.setLayoutY(45);
        nutThemPhieu.setPrefSize(210, 56);
        nutThemPhieu.setStyle("-fx-background-color: #EAEAEA; -fx-border-color: #0E65C8; -fx-border-radius: 8; -fx-background-radius: 8; -fx-font-size: 21px; -fx-font-weight: bold; -fx-text-fill: #000000; -fx-cursor: hand;");
        getChildren().add(nutThemPhieu);

        // BƯỚC 3: Tiêu đề "Danh sách" và ô "Tìm kiếm" (căn thẳng mép phải x = 965)
        Label chuDanhSach = new Label("Danh sách");
        chuDanhSach.setLayoutX(35);
        chuDanhSach.setLayoutY(135);
        chuDanhSach.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: #000000;");
        getChildren().add(chuDanhSach);

        // Ô tìm kiếm nằm gọn từ x = 585 đến x = 965 (rộng 380px)
        oTimKiem = new TextField();
        oTimKiem.setPromptText("Tìm kiếm");
        oTimKiem.setLayoutX(585);
        oTimKiem.setLayoutY(135);
        oTimKiem.setPrefSize(380, 44);
        oTimKiem.setStyle("-fx-background-color: #D9D9D9; -fx-background-radius: 8; -fx-font-size: 19px; -fx-padding: 0 15 0 15;");
        oTimKiem.textProperty().addListener((obs, cu, moi) -> veCacDongDuLieu(moi.trim().toLowerCase()));
        getChildren().add(oTimKiem);

        // Đường kẻ phân cách lớn (từ x = 35 đến x = 965 -> rộng 930px)
        Separator duongKeLon = new Separator();
        duongKeLon.setLayoutX(35);
        duongKeLon.setLayoutY(198);
        duongKeLon.setPrefWidth(930);
        getChildren().add(duongKeLon);

        // BƯỚC 4: Tiêu đề 5 cột của bảng (tổng chiều rộng 930px từ x = 35 đến x = 965)
        taoTieuDeCot("Mã khách", 35, 130);
        taoTieuDeCot("Mã sách", 165, 130);
        taoTieuDeCot("Tên sách", 295, 290);
        taoTieuDeCot("Số lượng", 585, 140);
        taoTieuDeCot("Thao tác", 725, 240);

        Separator line1 = new Separator();
        line1.setLayoutX(35);
        line1.setLayoutY(265);
        line1.setPrefWidth(930);
        getChildren().add(line1);

        khungDanhSachDong = new VBox();
        khungDanhSachDong.setLayoutX(35);
        khungDanhSachDong.setLayoutY(268);
        khungDanhSachDong.setPrefWidth(930);
        getChildren().add(khungDanhSachDong);

        veCacDongDuLieu("");
    }

    public void setDanhSachDuLieu(List<String[]> danhSach) {
        this.danhSachDuLieu.clear();
        if (danhSach != null) {
            this.danhSachDuLieu.addAll(danhSach);
        }
        String kw = oTimKiem != null && oTimKiem.getText() != null ? oTimKiem.getText().trim().toLowerCase() : "";
        veCacDongDuLieu(kw);
    }

    private void taoTieuDeCot(String tenCot, double x, double rong) {
        Label nhan = new Label(tenCot);
        nhan.setLayoutX(x);
        nhan.setLayoutY(222);
        nhan.setPrefSize(rong, 35);
        nhan.setAlignment(Pos.CENTER);
        nhan.setStyle("-fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: #000000;");
        getChildren().add(nhan);
    }

    private void khoiTaoDuLieuMau() {
        danhSachDuLieu.add(new String[]{"KH01", "S01", "Tin học đại cương", "10"});
        danhSachDuLieu.add(new String[]{"",     "S02", "Lập trình C++",     "20"});
        danhSachDuLieu.add(new String[]{"KH02", "S03", "Giải tích 1",       "10"});
        danhSachDuLieu.add(new String[]{"",     "S04", "Giải tích 2",       "15"});
        danhSachDuLieu.add(new String[]{"KH03", "S05", "Triết học",         "10"});
        danhSachDuLieu.add(new String[]{"",     "S06", "Vật lý 1",          "30"});
        danhSachDuLieu.add(new String[]{"",     "S07", "Vật lý 2",          "15"});
    }

    private void veCacDongDuLieu(String tuKhoa) {
        khungDanhSachDong.getChildren().clear();

        for (String[] dong : danhSachDuLieu) {
            boolean khop = tuKhoa.isEmpty()
                    || dong[0].toLowerCase().contains(tuKhoa)
                    || dong[1].toLowerCase().contains(tuKhoa)
                    || dong[2].toLowerCase().contains(tuKhoa);
            if (!khop) continue;

            // Mỗi hàng cao 54px để hiện đủ 7 dòng S01 -> S07 không bị cắt ở đáy
            Pane hang = new Pane();
            hang.setPrefSize(930, 54);
            hang.setStyle("-fx-border-color: transparent transparent #D9D9D9 transparent; -fx-border-width: 1;");

            Label lblMaKhach = taoOVanBan(dong[0], 0, 130);
            Label lblMaSach = taoOVanBan(dong[1], 130, 130);
            Label lblTenSach = taoOVanBan(dong[2], 260, 290);
            Label lblSoLuong = taoOVanBan(dong[3], 550, 140);

            // 3 nút thao tác nằm gọn trong vùng 690 -> 930
            Button nutXem = new Button("Xem");
            nutXem.setLayoutX(705);
            nutXem.setLayoutY(10);
            nutXem.setPrefSize(65, 34);
            nutXem.setStyle("-fx-background-color: #E8F5E9; -fx-text-fill: #2E7D32; -fx-font-weight: bold; -fx-cursor: hand;");
            nutXem.setOnAction(e -> {
                if (suKienXemChiTiet != null) suKienXemChiTiet.accept(dong);
            });

            Button nutSua = new Button("Sửa");
            nutSua.setLayoutX(780);
            nutSua.setLayoutY(10);
            nutSua.setPrefSize(65, 34);
            nutSua.setStyle("-fx-background-color: #E3F2FD; -fx-text-fill: #0E65C8; -fx-font-weight: bold; -fx-cursor: hand;");
            nutSua.setOnAction(e -> {
                if (suKienSuaPhieu != null) suKienSuaPhieu.accept(dong);
            });

            Button nutXoa = new Button("Xóa");
            nutXoa.setLayoutX(855);
            nutXoa.setLayoutY(10);
            nutXoa.setPrefSize(65, 34);
            nutXoa.setStyle("-fx-background-color: #FFEBEE; -fx-text-fill: #C62828; -fx-font-weight: bold; -fx-cursor: hand;");
            nutXoa.setOnAction(e -> {
                if (suKienXoaPhieu != null) suKienXoaPhieu.accept(dong);
            });

            hang.getChildren().addAll(lblMaKhach, lblMaSach, lblTenSach, lblSoLuong, nutXem, nutSua, nutXoa);
            khungDanhSachDong.getChildren().add(hang);
        }
    }

    private Label taoOVanBan(String noiDung, double x, double rong) {
        Label lbl = new Label(noiDung);
        lbl.setLayoutX(x);
        lbl.setLayoutY(7);
        lbl.setPrefSize(rong, 40);
        lbl.setAlignment(Pos.CENTER);
        lbl.setStyle("-fx-font-size: 20px; -fx-text-fill: #000000;");
        return lbl;
    }

    public void setOnNavigateTrangChu(Runnable suKien) { this.suKienVeTrangChu = suKien; }
    public Button getBtnThemPhieu() { return nutThemPhieu; }
    public void setOnViewChiTiet(Consumer<String[]> suKien) { this.suKienXemChiTiet = suKien; }
    public void setOnEditPhieuMuon(Consumer<String[]> suKien) { this.suKienSuaPhieu = suKien; }
    public void setOnDeletePhieuMuon(Consumer<String[]> suKien) { this.suKienXoaPhieu = suKien; }
}