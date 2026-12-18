package com.thuvien.view.pages.quanlysach;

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

public class IndexSachView extends Pane {

    private Button nutTrangChu;
    private Button nutThemSach;
    private TextField oTimKiem;
    private VBox khungDanhSachDong;

    private List<String[]> danhSachSach = new ArrayList<>();

    // Các sự kiện điều hướng để MainView gắn vào
    private Runnable suKienVeTrangChu;
    private Consumer<String[]> suKienXemChiTiet;
    private Consumer<String[]> suKienSuaSach;
    private Consumer<String[]> suKienXoaSach;

    public IndexSachView() {
        // BƯỚC 1: Cài đặt kích thước 1000 x 760 vừa khít contentArea của MainView
        setPrefSize(1000, 760);
        setStyle("-fx-background-color: #FFFFFF;");

        // BƯỚC 2: Tiêu đề "Thư viện" và Breadcrumb "Trang chủ / Thư viện sách"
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

        Label chuThuVienSach = new Label("Thư viện sách");
        chuThuVienSach.setLayoutX(155);
        chuThuVienSach.setLayoutY(76);
        chuThuVienSach.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #1B4ECE; -fx-underline: true;");
        getChildren().add(chuThuVienSach);

        // Nút "+ Thêm sách" (Rectangle 7) căn thẳng mép phải x = 965
        nutThemSach = new Button("+ Thêm sách");
        nutThemSach.setLayoutX(755);
        nutThemSach.setLayoutY(45);
        nutThemSach.setPrefSize(210, 56);
        nutThemSach.setStyle("-fx-background-color: #EAEAEA; -fx-border-color: #0E65C8; -fx-border-radius: 8; -fx-background-radius: 8; -fx-font-size: 21px; -fx-font-weight: bold; -fx-text-fill: #000000; -fx-cursor: hand;");
        getChildren().add(nutThemSach);

        // BƯỚC 3: Khung nền xám nhạt (Rectangle 8)
        Pane khungNenXam = new Pane();
        khungNenXam.setLayoutX(20);
        khungNenXam.setLayoutY(120);
        khungNenXam.setPrefSize(960, 620);
        khungNenXam.setStyle("-fx-background-color: #F5F5F5; -fx-background-radius: 8;");
        getChildren().add(khungNenXam);

        // Tiêu đề "Danh sách" và ô "Tìm kiếm" (Rectangle 9)
        Label chuDanhSach = new Label("Danh sách");
        chuDanhSach.setLayoutX(25);
        chuDanhSach.setLayoutY(15);
        chuDanhSach.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: #000000;");
        khungNenXam.getChildren().add(chuDanhSach);

        oTimKiem = new TextField();
        oTimKiem.setPromptText("Tìm kiếm");
        oTimKiem.setLayoutX(555);
        oTimKiem.setLayoutY(15);
        oTimKiem.setPrefSize(380, 44);
        oTimKiem.setStyle("-fx-background-color: #D9D9D9; -fx-background-radius: 8; -fx-font-size: 19px; -fx-padding: 0 15 0 15;");
        oTimKiem.textProperty().addListener((obs, cu, moi) -> veCacDongDuLieu(moi.trim().toLowerCase()));
        khungNenXam.getChildren().add(oTimKiem);

        // Đường kẻ ngang phân cách lớn
        Separator duongKeLon = new Separator();
        duongKeLon.setLayoutX(20);
        duongKeLon.setLayoutY(74);
        duongKeLon.setPrefWidth(920);
        khungNenXam.getChildren().add(duongKeLon);

        // BƯỚC 4: Tiêu đề 4 cột thẳng hàng ngang (Mã sách | Tên sách | Số lượng | Thao tác)
        taoTieuDeCot("Mã sách", 30, 160, khungNenXam);
        taoTieuDeCot("Tên sách", 190, 320, khungNenXam);
        taoTieuDeCot("Số lượng", 510, 170, khungNenXam);
        taoTieuDeCot("Thao tác", 680, 250, khungNenXam);

        Separator line1 = new Separator();
        line1.setLayoutX(30);
        line1.setLayoutY(140);
        line1.setPrefWidth(900);
        khungNenXam.getChildren().add(line1);

        khungDanhSachDong = new VBox();
        khungDanhSachDong.setLayoutX(30);
        khungDanhSachDong.setLayoutY(143);
        khungDanhSachDong.setPrefWidth(900);
        khungNenXam.getChildren().add(khungDanhSachDong);

        veCacDongDuLieu("");
    }

    public void setDanhSachSach(List<String[]> danhSach) {
        this.danhSachSach.clear();
        if (danhSach != null) {
            this.danhSachSach.addAll(danhSach);
        }
        String kw = oTimKiem != null && oTimKiem.getText() != null ? oTimKiem.getText().trim().toLowerCase() : "";
        veCacDongDuLieu(kw);
    }

    private void taoTieuDeCot(String tenCot, double x, double rong, Pane cha) {
        Label nhan = new Label(tenCot);
        nhan.setLayoutX(x);
        nhan.setLayoutY(96);
        nhan.setPrefSize(rong, 35);
        nhan.setAlignment(Pos.CENTER);
        nhan.setStyle("-fx-font-size: 23px; -fx-font-weight: bold; -fx-text-fill: #000000;");
        cha.getChildren().add(nhan);
    }

    private void khoiTaoDuLieuMau() {
        danhSachSach.add(new String[]{"S01", "Tin học đại cương", "10"});
        danhSachSach.add(new String[]{"S02", "Lập trình C++",     "20"});
        danhSachSach.add(new String[]{"S03", "Giải tích 1",       "10"});
        danhSachSach.add(new String[]{"S04", "Giải tích 2",       "15"});
        danhSachSach.add(new String[]{"S05", "Triết học",         "10"});
        danhSachSach.add(new String[]{"S06", "Vật lý 1",          "30"});
        danhSachSach.add(new String[]{"S07", "Vật lý 2",          "15"});
    }

    private void veCacDongDuLieu(String tuKhoa) {
        khungDanhSachDong.getChildren().clear();

        for (String[] dong : danhSachSach) {
            String maSach = dong[0];
            String tenSach = dong[1];
            String soLuong = dong[2];

            boolean khop = tuKhoa.isEmpty()
                    || maSach.toLowerCase().contains(tuKhoa)
                    || tenSach.toLowerCase().contains(tuKhoa);
            if (!khop) continue;

            Pane hang = new Pane();
            hang.setPrefSize(900, 56);

            // Dòng S02 có màu nền xám nhạt (Rectangle 10) mặc định như thiết kế Figma
            String mauNenMacDinh = maSach.equals("S02") ? "rgba(217, 217, 217, 0.45)" : "transparent";
            hang.setStyle("-fx-background-color: " + mauNenMacDinh + "; -fx-border-color: transparent transparent #D9D9D9 transparent; -fx-border-width: 1;");

            hang.setOnMouseEntered(e -> hang.setStyle("-fx-background-color: rgba(217, 217, 217, 0.55); -fx-border-color: transparent transparent #D9D9D9 transparent; -fx-border-width: 1;"));
            hang.setOnMouseExited(e -> hang.setStyle("-fx-background-color: " + mauNenMacDinh + "; -fx-border-color: transparent transparent #D9D9D9 transparent; -fx-border-width: 1;"));

            Label lblMaSach = taoOVanBan(maSach, 0, 160);
            Label lblTenSach = taoOVanBan(tenSach, 160, 320);
            Label lblSoLuong = taoOVanBan(soLuong, 480, 170);

            // 3 nút thao tác: Xem, Sửa và Xóa
            Button nutXem = new Button("Xem");
            nutXem.setLayoutX(645);
            nutXem.setLayoutY(11);
            nutXem.setPrefSize(65, 34);
            nutXem.setStyle("-fx-background-color: #E8F5E9; -fx-text-fill: #2E7D32; -fx-font-weight: bold; -fx-cursor: hand;");
            nutXem.setOnAction(e -> {
                if (suKienXemChiTiet != null) suKienXemChiTiet.accept(dong);
            });

            Button nutSua = new Button("Sửa");
            nutSua.setLayoutX(720);
            nutSua.setLayoutY(11);
            nutSua.setPrefSize(65, 34);
            nutSua.setStyle("-fx-background-color: #E3F2FD; -fx-text-fill: #0E65C8; -fx-font-weight: bold; -fx-cursor: hand;");
            nutSua.setOnAction(e -> {
                if (suKienSuaSach != null) suKienSuaSach.accept(dong);
            });

            Button nutXoa = new Button("Xóa");
            nutXoa.setLayoutX(795);
            nutXoa.setLayoutY(11);
            nutXoa.setPrefSize(65, 34);
            nutXoa.setStyle("-fx-background-color: #FFEBEE; -fx-text-fill: #C62828; -fx-font-weight: bold; -fx-cursor: hand;");
            nutXoa.setOnAction(e -> {
                if (suKienXoaSach != null) suKienXoaSach.accept(dong);
            });

            hang.getChildren().addAll(lblMaSach, lblTenSach, lblSoLuong, nutXem, nutSua, nutXoa);
            khungDanhSachDong.getChildren().add(hang);
        }
    }

    private Label taoOVanBan(String noiDung, double x, double rong) {
        Label lbl = new Label(noiDung);
        lbl.setLayoutX(x);
        lbl.setLayoutY(8);
        lbl.setPrefSize(rong, 40);
        lbl.setAlignment(Pos.CENTER);
        lbl.setStyle("-fx-font-size: 21px; -fx-text-fill: #000000;");
        return lbl;
    }

    // Các hàm kết nối với MainView.java
    public void setOnNavigateTrangChu(Runnable suKien) { this.suKienVeTrangChu = suKien; }
    public Button getBtnThemSach() { return nutThemSach; }
    public void setOnViewChiTiet(Consumer<String[]> suKien) { this.suKienXemChiTiet = suKien; }
    public void setOnEditSach(Consumer<String[]> suKien) { this.suKienSuaSach = suKien; }
    public void setOnDeleteSach(Consumer<String[]> suKien) { this.suKienXoaSach = suKien; }
}