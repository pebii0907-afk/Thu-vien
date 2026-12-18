package com.thuvien.view.pages.trasach;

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

public class IndexTraSachView extends Pane {

    private Button nutTrangChu;
    private TextField oTimKiem;
    private Button nutXacNhanTraSach;

    private Label lblSoChoTra;
    private Label lblSoDaTra;
    private Label lblSoQuaHan;

    private VBox khungDanhSachPhieu;
    private List<String[]> danhSachPhieu = new ArrayList<>();
    private String[] phieuDangChon = null;
    private Pane hangDangChon = null;
    private String trangThaiLoc = "";

    private Runnable suKienVeTrangChu;
    private Consumer<String[]> suKienXemChiTiet;

    public IndexTraSachView() {
        // BƯỚC 1: Kích thước chuẩn 1000 x 760 vừa khít contentArea của MainView
        setPrefSize(1000, 760);
        setStyle("-fx-background-color: #FFFFFF;");

        // BƯỚC 2: Tiêu đề "Thư viện" và Breadcrumb "Trang chủ / Trả sách"
        Label chuThuVien = new Label("Thư viện");
        chuThuVien.setLayoutX(45);
        chuThuVien.setLayoutY(15);
        chuThuVien.setStyle("-fx-font-size: 32px; -fx-font-weight: bold; -fx-font-style: italic; -fx-text-fill: #1B4ECE; -fx-underline: true;");
        getChildren().add(chuThuVien);

        nutTrangChu = new Button("Trang chủ /");
        nutTrangChu.setLayoutX(37);
        nutTrangChu.setLayoutY(62);
        nutTrangChu.setStyle("-fx-background-color: transparent; -fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #9A9393; -fx-underline: true; -fx-cursor: hand;");
        nutTrangChu.setOnAction(e -> {
            if (suKienVeTrangChu != null) suKienVeTrangChu.run();
        });
        getChildren().add(nutTrangChu);

        Label chuTraSachNav = new Label("Trả sách");
        chuTraSachNav.setLayoutX(158);
        chuTraSachNav.setLayoutY(68);
        chuTraSachNav.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #0E65C8; -fx-underline: true;");
        getChildren().add(chuTraSachNav);

        // BƯỚC 3: Tiêu đề "Quản lý trả sách" và ô Tìm kiếm bo tròn 16px (Rectangle 6)
        Label chuQuanLyTraSach = new Label("Quản lý trả sách");
        chuQuanLyTraSach.setLayoutX(45);
        chuQuanLyTraSach.setLayoutY(115);
        chuQuanLyTraSach.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #000000;");
        getChildren().add(chuQuanLyTraSach);

        oTimKiem = new TextField();
        oTimKiem.setPromptText("Tìm mã phiếu, tên khách hàng,...");
        oTimKiem.setLayoutX(45);
        oTimKiem.setLayoutY(156);
        oTimKiem.setPrefSize(410, 38);
        oTimKiem.setStyle("-fx-background-color: #D9D9D9; -fx-background-radius: 16; -fx-font-size: 17px; -fx-padding: 0 16 0 16;");
        oTimKiem.textProperty().addListener((obs, cu, moi) -> veDanhSachPhieu(moi.trim().toLowerCase()));
        getChildren().add(oTimKiem);

        // BƯỚC 4: 3 khối thống kê (Chờ trả: 35 | Đã trả: 80 | Quá hạn: 5)
        lblSoChoTra = taoTheThongKe("Chờ trả", "35", 75, 215, "#0E65C8");
        lblSoDaTra  = taoTheThongKe("Đã trả",  "80", 405, 215, "#16A34A");
        lblSoQuaHan = taoTheThongKe("Quá hạn", "5",  735, 215, "#DC2626");

        // BƯỚC 5: Tiêu đề "Danh sách phiếu mượn" và bảng 4 cột
        Label chuDanhSachPhieu = new Label("Danh sách phiếu mượn");
        chuDanhSachPhieu.setLayoutX(45);
        chuDanhSachPhieu.setLayoutY(325);
        chuDanhSachPhieu.setStyle("-fx-font-size: 23px; -fx-font-weight: bold; -fx-text-fill: #000000;");
        getChildren().add(chuDanhSachPhieu);

        // Header 4 cột (tổng rộng 910px từ x = 45 đến x = 955)
        // Mã phiếu (180) | Khách hàng (330) | Hạn trả (200) | Trạng thái (200)
        taoTieuDeCot("Mã phiếu", 45, 180);
        taoTieuDeCot("Khách hàng", 225, 330);
        taoTieuDeCot("Hạn trả", 555, 200);
        taoTieuDeCot("Trạng thái", 755, 200);

        Separator line1 = new Separator();
        line1.setLayoutX(45);
        line1.setLayoutY(412);
        line1.setPrefWidth(910);
        getChildren().add(line1);

        khungDanhSachPhieu = new VBox();
        khungDanhSachPhieu.setLayoutX(45);
        khungDanhSachPhieu.setLayoutY(415);
        khungDanhSachPhieu.setPrefWidth(910);
        getChildren().add(khungDanhSachPhieu);

        // BƯỚC 6: Nút "Xác nhận trả sách" ở góc dưới bên phải
        nutXacNhanTraSach = new Button("Xác nhận trả sách");
        nutXacNhanTraSach.setLayoutX(725);
        nutXacNhanTraSach.setLayoutY(685);
        nutXacNhanTraSach.setPrefSize(230, 46);
        nutXacNhanTraSach.setStyle("-fx-background-color: #0E65C8; -fx-background-radius: 10; -fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #FFFFFF; -fx-cursor: hand;");
        nutXacNhanTraSach.setOnAction(e -> {
            if (suKienXacNhanTra != null) {
                suKienXacNhanTra.accept(phieuDangChon);
            } else {
                xuLyXacNhanTraSach();
            }
        });
        getChildren().add(nutXacNhanTraSach);

        veDanhSachPhieu("");
    }

    private java.util.function.Consumer<String[]> suKienXacNhanTra;

    public void setOnXacNhanTraSach(java.util.function.Consumer<String[]> suKien) {
        this.suKienXacNhanTra = suKien;
    }

    public void setDanhSachPhieu(List<String[]> danhSach, int choTra, int daTra, int quaHan) {
        this.danhSachPhieu.clear();
        if (danhSach != null) {
            this.danhSachPhieu.addAll(danhSach);
        }
        this.phieuDangChon = null;
        lblSoChoTra.setText(String.valueOf(choTra));
        lblSoDaTra.setText(String.valueOf(daTra));
        lblSoQuaHan.setText(String.valueOf(quaHan));
        String kw = oTimKiem != null && oTimKiem.getText() != null ? oTimKiem.getText().trim().toLowerCase() : "";
        veDanhSachPhieu(kw);
    }

    private Label taoTheThongKe(String tieuDe, String soLuong, double x, double y, String mauSo) {
        Pane the = new Pane();
        the.setLayoutX(x);
        the.setLayoutY(y);
        the.setPrefSize(190, 90);
        the.setStyle("-fx-background-color: #F5F5F5; -fx-background-radius: 10; -fx-cursor: hand;");

        Label lblTieuDe = new Label(tieuDe);
        lblTieuDe.setLayoutX(0);
        lblTieuDe.setLayoutY(10);
        lblTieuDe.setPrefSize(190, 32);
        lblTieuDe.setAlignment(Pos.CENTER);
        lblTieuDe.setStyle("-fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: #000000;");

        Label lblSo = new Label(soLuong);
        lblSo.setLayoutX(0);
        lblSo.setLayoutY(45);
        lblSo.setPrefSize(190, 35);
        lblSo.setAlignment(Pos.CENTER);
        lblSo.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: " + mauSo + ";");

        // Bấm vào thẻ để lọc theo trạng thái (bấm lại lần nữa để bỏ lọc)
        the.setOnMouseClicked(e -> {
            trangThaiLoc = trangThaiLoc.equalsIgnoreCase(tieuDe) ? "" : tieuDe;
            veDanhSachPhieu(oTimKiem.getText().trim().toLowerCase());
        });

        the.getChildren().addAll(lblTieuDe, lblSo);
        getChildren().add(the);
        return lblSo;
    }

    private void taoTieuDeCot(String tenCot, double x, double rong) {
        Label lbl = new Label(tenCot);
        lbl.setLayoutX(x);
        lbl.setLayoutY(372);
        lbl.setPrefSize(rong, 34);
        lbl.setAlignment(Pos.CENTER);
        lbl.setStyle("-fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: #000000;");
        getChildren().add(lbl);
    }

    private void khoiTaoDuLieuMau() {
        danhSachPhieu.add(new String[]{"PM001", "Nguyễn Phương Thuý",  "15/12/2026", "Chờ trả"});
        danhSachPhieu.add(new String[]{"PM002", "Phương Thuý Hà",       "15/5/2026",  "Quá hạn"});
        danhSachPhieu.add(new String[]{"PM003", "Lê Nguyễn Khánh Linh", "15/6/2026",  "Đã trả"});
    }

    private void veDanhSachPhieu(String tuKhoa) {
        khungDanhSachPhieu.getChildren().clear();
        hangDangChon = null;

        for (String[] phieu : danhSachPhieu) {
            boolean khopTuKhoa = tuKhoa.isEmpty()
                    || phieu[0].toLowerCase().contains(tuKhoa)
                    || phieu[1].toLowerCase().contains(tuKhoa);
            boolean khopTrangThai = trangThaiLoc.isEmpty()
                    || phieu[3].equalsIgnoreCase(trangThaiLoc);

            if (!khopTuKhoa || !khopTrangThai) continue;

            Pane hang = new Pane();
            hang.setPrefSize(910, 72);
            boolean laPhieuChon = (phieu == phieuDangChon);
            hang.setStyle(laPhieuChon
                    ? "-fx-background-color: #EFF6FF; -fx-border-color: transparent transparent rgba(0,0,0,0.45) transparent; -fx-border-width: 1; -fx-cursor: hand;"
                    : "-fx-background-color: transparent; -fx-border-color: transparent transparent rgba(0,0,0,0.45) transparent; -fx-border-width: 1; -fx-cursor: hand;");
            if (laPhieuChon) hangDangChon = hang;

            hang.setOnMouseClicked(e -> {
                if (hangDangChon != null) {
                    hangDangChon.setStyle("-fx-background-color: transparent; -fx-border-color: transparent transparent rgba(0,0,0,0.45) transparent; -fx-border-width: 1; -fx-cursor: hand;");
                }
                phieuDangChon = phieu;
                hangDangChon = hang;
                hang.setStyle("-fx-background-color: #EFF6FF; -fx-border-color: transparent transparent rgba(0,0,0,0.45) transparent; -fx-border-width: 1; -fx-cursor: hand;");

                if (e.getClickCount() == 2 && suKienXemChiTiet != null) {
                    suKienXemChiTiet.accept(phieu);
                }
            });

            Label lblMaPhieu = taoOVanBan(phieu[0], 0, 180, "#000000");
            Label lblKhachHang = taoOVanBan(phieu[1], 180, 330, "#000000");
            Label lblHanTra = taoOVanBan(phieu[2], 510, 200, "#000000");

            String mauTrangThai = "#000000";
            if ("Quá hạn".equalsIgnoreCase(phieu[3])) mauTrangThai = "#DC2626";
            else if ("Đã trả".equalsIgnoreCase(phieu[3])) mauTrangThai = "#16A34A";
            else if ("Chờ trả".equalsIgnoreCase(phieu[3])) mauTrangThai = "#0E65C8";

            Label lblTrangThai = taoOVanBan(phieu[3], 710, 200, mauTrangThai);

            hang.getChildren().addAll(lblMaPhieu, lblKhachHang, lblHanTra, lblTrangThai);
            khungDanhSachPhieu.getChildren().add(hang);
        }
    }

    private Label taoOVanBan(String noiDung, double x, double rong, String mauChu) {
        Label lbl = new Label(noiDung);
        lbl.setLayoutX(x);
        lbl.setLayoutY(16);
        lbl.setPrefSize(rong, 40);
        lbl.setAlignment(Pos.CENTER);
        lbl.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: " + mauChu + ";");
        return lbl;
    }

    private void xuLyXacNhanTraSach() {
        if (phieuDangChon == null) {
            Alert canhBao = new Alert(Alert.AlertType.WARNING);
            canhBao.setHeaderText(null);
            canhBao.setContentText("Vui lòng bấm chọn một phiếu mượn trong danh sách trước!");
            canhBao.showAndWait();
            return;
        }
        if ("Đã trả".equalsIgnoreCase(phieuDangChon[3])) {
            Alert thongBao = new Alert(Alert.AlertType.INFORMATION);
            thongBao.setHeaderText(null);
            thongBao.setContentText("Phiếu " + phieuDangChon[0] + " đã được trả trước đó!");
            thongBao.showAndWait();
            return;
        }

        String trangThaiCu = phieuDangChon[3];
        phieuDangChon[3] = "Đã trả";

        // Cập nhật lại số đếm trên 3 thẻ thống kê
        if ("Chờ trả".equalsIgnoreCase(trangThaiCu)) {
            lblSoChoTra.setText(String.valueOf(Integer.parseInt(lblSoChoTra.getText()) - 1));
        } else if ("Quá hạn".equalsIgnoreCase(trangThaiCu)) {
            lblSoQuaHan.setText(String.valueOf(Integer.parseInt(lblSoQuaHan.getText()) - 1));
        }
        lblSoDaTra.setText(String.valueOf(Integer.parseInt(lblSoDaTra.getText()) + 1));

        veDanhSachPhieu(oTimKiem.getText().trim().toLowerCase());

        Alert thanhCong = new Alert(Alert.AlertType.INFORMATION);
        thanhCong.setHeaderText(null);
        thanhCong.setContentText("Đã xác nhận trả sách cho phiếu " + phieuDangChon[0] + "!");
        thanhCong.showAndWait();
    }

    // Các hàm kết nối với MainView.java
    public void setOnNavigateTrangChu(Runnable suKien) { this.suKienVeTrangChu = suKien; }
    public void setOnViewChiTiet(Consumer<String[]> suKien) { this.suKienXemChiTiet = suKien; }
    public Button getBtnXacNhanTraSach() { return nutXacNhanTraSach; }
    public String[] getPhieuDangChon() { return phieuDangChon; }
}