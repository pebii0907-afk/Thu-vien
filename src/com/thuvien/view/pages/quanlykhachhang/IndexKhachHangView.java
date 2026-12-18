package com.thuvien.view.pages.quanlykhachhang;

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

public class IndexKhachHangView extends Pane {

    private Button nutTrangChu;
    private Button nutThemKhachHang;
    private TextField oTimKiem;
    private VBox khungDanhSachDong;

    private List<String[]> danhSachKhachHang = new ArrayList<>();

    // Các sự kiện điều hướng để MainView gắn vào
    private Runnable suKienVeTrangChu;
    private Consumer<String[]> suKienXemChiTiet;
    private Consumer<String[]> suKienSuaKhachHang;
    private Consumer<String[]> suKienXoaKhachHang;

    public IndexKhachHangView() {
        // BƯỚC 1: Cài đặt kích thước 1000 x 760 vừa khít contentArea của MainView
        setPrefSize(1000, 760);
        setStyle("-fx-background-color: #FFFFFF;");

        // BƯỚC 2: Tiêu đề "Khách hàng" và Breadcrumb "Trang chủ / Danh sách khách hàng"
        Label chuKhachHang = new Label("Khách hàng");
        chuKhachHang.setLayoutX(35);
        chuKhachHang.setLayoutY(22);
        chuKhachHang.setStyle("-fx-font-size: 32px; -fx-font-weight: bold; -fx-font-style: italic; -fx-text-fill: #1B4ECE;");
        getChildren().add(chuKhachHang);

        nutTrangChu = new Button("Trang chủ /");
        nutTrangChu.setLayoutX(27);
        nutTrangChu.setLayoutY(70);
        nutTrangChu.setStyle("-fx-background-color: transparent; -fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #9A9393; -fx-cursor: hand;");
        nutTrangChu.setOnAction(e -> {
            if (suKienVeTrangChu != null) suKienVeTrangChu.run();
        });
        getChildren().add(nutTrangChu);

        Label chuDanhSachKH = new Label("Danh sách khách hàng");
        chuDanhSachKH.setLayoutX(155);
        chuDanhSachKH.setLayoutY(76);
        chuDanhSachKH.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #1B4ECE;");
        getChildren().add(chuDanhSachKH);

        // Nút "+ Thêm khách hàng" (Rectangle 7) căn thẳng mép phải x = 965
        nutThemKhachHang = new Button("+ Thêm khách hàng");
        nutThemKhachHang.setLayoutX(715);
        nutThemKhachHang.setLayoutY(45);
        nutThemKhachHang.setPrefSize(250, 56);
        nutThemKhachHang.setStyle("-fx-background-color: #EAEAEA; -fx-border-color: #0E65C8; -fx-border-radius: 8; -fx-background-radius: 8; -fx-font-size: 21px; -fx-font-weight: bold; -fx-text-fill: #000000; -fx-cursor: hand;");
        getChildren().add(nutThemKhachHang);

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

        // BƯỚC 4: Tiêu đề 4 cột thẳng hàng ngang (Mã KH | Tên KH | SĐT | Thao tác)
        taoTieuDeCot("Mã KH", 30, 140, khungNenXam);
        taoTieuDeCot("Tên KH", 170, 310, khungNenXam);
        taoTieuDeCot("SĐT", 480, 200, khungNenXam);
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

    public void setDanhSachKhachHang(List<String[]> danhSach) {
        this.danhSachKhachHang.clear();
        if (danhSach != null) {
            this.danhSachKhachHang.addAll(danhSach);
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
        danhSachKhachHang.add(new String[]{"KH01", "Nguyễn Phương Thúy",  "09********"});
        danhSachKhachHang.add(new String[]{"KH02", "Hồ Thị Cúc",          "08********"});
        danhSachKhachHang.add(new String[]{"KH03", "Lê Hoàng Khánh Linh", "08********"});
        danhSachKhachHang.add(new String[]{"KH04", "Trần Tiến",           "08********"});
        danhSachKhachHang.add(new String[]{"KH05", "Phương Thúy Hà",      "09********"});
        danhSachKhachHang.add(new String[]{"KH06", "Chu Tiến Quân",       "024*******"});
        danhSachKhachHang.add(new String[]{"KH07", "Cao Nguyễn Bảo Sơn",  "024*******"});
    }

    private void veCacDongDuLieu(String tuKhoa) {
        khungDanhSachDong.getChildren().clear();

        for (String[] dong : danhSachKhachHang) {
            String maKH = dong[0];
            String tenKH = dong[1];
            String sdt = dong[2];

            boolean khop = tuKhoa.isEmpty()
                    || maKH.toLowerCase().contains(tuKhoa)
                    || tenKH.toLowerCase().contains(tuKhoa)
                    || sdt.toLowerCase().contains(tuKhoa);
            if (!khop) continue;

            Pane hang = new Pane();
            hang.setPrefSize(900, 56);

            // Dòng KH04 có màu nền tô sáng (Rectangle 14) mặc định như thiết kế Figma
            String mauNenMacDinh = maKH.equals("KH04") ? "rgba(217, 217, 217, 0.67)" : "transparent";
            hang.setStyle("-fx-background-color: " + mauNenMacDinh + "; -fx-border-color: transparent transparent #D9D9D9 transparent; -fx-border-width: 1;");

            hang.setOnMouseEntered(e -> hang.setStyle("-fx-background-color: rgba(217, 217, 217, 0.55); -fx-border-color: transparent transparent #D9D9D9 transparent; -fx-border-width: 1;"));
            hang.setOnMouseExited(e -> hang.setStyle("-fx-background-color: " + mauNenMacDinh + "; -fx-border-color: transparent transparent #D9D9D9 transparent; -fx-border-width: 1;"));

            Label lblMaKH = taoOVanBan(maKH, 0, 140);
            Label lblTenKH = taoOVanBan(tenKH, 140, 310);
            Label lblSdt = taoOVanBan(sdt, 450, 200);

            // 3 nút thao tác: Xem, Sửa, Xóa
            Button nutXem = new Button("Xem");
            nutXem.setLayoutX(665);
            nutXem.setLayoutY(11);
            nutXem.setPrefSize(65, 34);
            nutXem.setStyle("-fx-background-color: #E8F5E9; -fx-text-fill: #2E7D32; -fx-font-weight: bold; -fx-cursor: hand;");
            nutXem.setOnAction(e -> {
                if (suKienXemChiTiet != null) suKienXemChiTiet.accept(dong);
            });

            Button nutSua = new Button("Sửa");
            nutSua.setLayoutX(740);
            nutSua.setLayoutY(11);
            nutSua.setPrefSize(65, 34);
            nutSua.setStyle("-fx-background-color: #E3F2FD; -fx-text-fill: #0E65C8; -fx-font-weight: bold; -fx-cursor: hand;");
            nutSua.setOnAction(e -> {
                if (suKienSuaKhachHang != null) suKienSuaKhachHang.accept(dong);
            });

            Button nutXoa = new Button("Xóa");
            nutXoa.setLayoutX(815);
            nutXoa.setLayoutY(11);
            nutXoa.setPrefSize(65, 34);
            nutXoa.setStyle("-fx-background-color: #FFEBEE; -fx-text-fill: #C62828; -fx-font-weight: bold; -fx-cursor: hand;");
            nutXoa.setOnAction(e -> {
                if (suKienXoaKhachHang != null) suKienXoaKhachHang.accept(dong);
            });

            hang.getChildren().addAll(lblMaKH, lblTenKH, lblSdt, nutXem, nutSua, nutXoa);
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
    public Button getBtnThemKhachHang() { return nutThemKhachHang; }
    public void setOnViewChiTiet(Consumer<String[]> suKien) { this.suKienXemChiTiet = suKien; }
    public void setOnEditKhachHang(Consumer<String[]> suKien) { this.suKienSuaKhachHang = suKien; }
    public void setOnDeleteKhachHang(Consumer<String[]> suKien) { this.suKienXoaKhachHang = suKien; }
}